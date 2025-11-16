package com.kth.softlaunchers.utils;

import com.google.cloud.aiplatform.v1.*;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Slf4j
public class TextEmbeddingUtil {
    private static final String endpoint = "us-central1-aiplatform.googleapis.com:443";
    private static final String project = "ideafyy";
    private static final String model = "gemini-embedding-001";

    public float[] embedText(String text) {
        try {
            List<float[]> embeddingResults = predictTextEmbeddings(
                    endpoint,
                    project,
                    model,
                    List.of(text),
                    "QUESTION_ANSWERING",
                    OptionalInt.of(3072));
            return embeddingResults.get(0);
        } catch (IOException e) {
            log.error("text embedding has failed", e);
        }
        return null;
    }

    //    public List<List<Float>> predictTextEmbeddings(
//            String endpoint,
//            String project,
//            String model,
//            List<String> texts,
//            String task,
//            OptionalInt outputDimensionality)
//            throws IOException {
//        PredictionServiceSettings settings =
//                PredictionServiceSettings.newBuilder().setEndpoint(endpoint).build();
//        Matcher matcher = Pattern.compile("^(?<Location>\\w+-\\w+)").matcher(endpoint);
//        String location = matcher.matches() ? matcher.group("Location") : "us-central1";
//        EndpointName endpointName =
//                EndpointName.ofProjectLocationPublisherModelName(project, location, "google", model);
//
//        List<List<Float>> floats = new ArrayList<>();
//        // You can use this prediction service client for multiple requests.
//        try (PredictionServiceClient client = PredictionServiceClient.create(settings)) {
//            // gemini-embedding-001 takes one input at a time.
//            for (int i = 0; i < texts.size(); i++) {
//                PredictRequest.Builder request =
//                        PredictRequest.newBuilder().setEndpoint(endpointName.toString());
//                if (outputDimensionality.isPresent()) {
//                    request.setParameters(
//                            Value.newBuilder()
//                                    .setStructValue(
//                                            Struct.newBuilder()
//                                                    .putFields(
//                                                            "outputDimensionality", valueOf(outputDimensionality.getAsInt()))
//                                                    .build()));
//                }
//                request.addInstances(
//                        Value.newBuilder()
//                                .setStructValue(
//                                        Struct.newBuilder()
//                                                .putFields("content", valueOf(texts.get(i)))
//                                                .putFields("task_type", valueOf(task))
//                                                .build()));
//                PredictResponse response = client.predict(request.build());
//
//                for (Value prediction : response.getPredictionsList()) {
//                    Value embeddings = prediction.getStructValue().getFieldsOrThrow("embeddings");
//                    Value values = embeddings.getStructValue().getFieldsOrThrow("values");
//                    floats.add(
//                            values.getListValue().getValuesList().stream()
//                                    .map(Value::getNumberValue)
//                                    .map(Double::floatValue)
////                                    .toArray(Float[]::new); // 이 코드 자세히 알아보기
//                                    .collect(toList()));
//
//                }
//            }
//            return floats;
//        }
//    }
    public List<float[]> predictTextEmbeddings(
            String endpoint,
            String project,
            String model,
            List<String> texts,
            String task,
            OptionalInt outputDimensionality)
            throws IOException {
        PredictionServiceSettings settings =
                PredictionServiceSettings.newBuilder().setEndpoint(endpoint).build();
        Matcher matcher = Pattern.compile("^(?<Location>\\w+-\\w+)").matcher(endpoint);
        String location = matcher.matches() ? matcher.group("Location") : "us-central1";
        EndpointName endpointName =
                EndpointName.ofProjectLocationPublisherModelName(project, location, "google", model);

        List<float[]> floats = new ArrayList<>();
        // You can use this prediction service client for multiple requests.
        try (PredictionServiceClient client = PredictionServiceClient.create(settings)) {
            // gemini-embedding-001 takes one input at a time.
            for (int i = 0; i < texts.size(); i++) {
                PredictRequest.Builder request =
                        PredictRequest.newBuilder().setEndpoint(endpointName.toString());
                if (outputDimensionality.isPresent()) {
                    request.setParameters(
                            Value.newBuilder()
                                    .setStructValue(
                                            Struct.newBuilder()
                                                    .putFields(
                                                            "outputDimensionality", valueOf(outputDimensionality.getAsInt()))
                                                    .build()));
                }
                request.addInstances(
                        Value.newBuilder()
                                .setStructValue(
                                        Struct.newBuilder()
                                                .putFields("content", valueOf(texts.get(i)))
                                                .putFields("task_type", valueOf(task))
                                                .build()));
                PredictResponse response = client.predict(request.build());

                for (Value prediction : response.getPredictionsList()) {
                    Value embeddings = prediction.getStructValue().getFieldsOrThrow("embeddings");
                    Value values = embeddings.getStructValue().getFieldsOrThrow("values");

                    // [수정된 부분] Stream 대신 반복문으로 원시 타입 float[] 배열 생성
                    List<Value> vectorList = values.getListValue().getValuesList();
                    float[] vector = new float[vectorList.size()];

                    for (int k = 0; k < vectorList.size(); k++) {
                        vector[k] = (float) vectorList.get(k).getNumberValue();
                    }

                    floats.add(vector);
                }
            }
            return floats;
        }
    }

    private static Value valueOf(String s) {
        return Value.newBuilder().setStringValue(s).build();
    }

    private static Value valueOf(int n) {
        return Value.newBuilder().setNumberValue(n).build();
    }
}