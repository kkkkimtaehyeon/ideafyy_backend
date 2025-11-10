package com.kth.softlaunchers.service.file.impl;

import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.kth.softlaunchers.service.file.FileUploadService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class FileUploadServiceImpl implements FileUploadService {
    @Value("${cloud.gcp.gcs.bucket-name}")
    private String BUCKET_NAME;
    private final Storage storage;

    @Override
    public List<String> uploadFiles(List<MultipartFile> files) {
        List<String> urls = new ArrayList<>();
        try {
            for (MultipartFile file : files) {
                urls.add(uploadObject(file));
            }
        } catch (IOException e) {
            log.error("fail to upload object");
        }
        return urls;
    }

    @Override
    public String uploadFile(MultipartFile file) {
        try {
            return uploadObject(file);
        } catch (IOException e) {
            log.error("fail to upload object");
        }
        return null;
    }

    @Override
    public void removeFile(String url) {
        BlobId blobId = BlobId.of(BUCKET_NAME, url.substring(url.lastIndexOf("/") + 1));
        try {
            storage.delete(blobId);
        } catch (Exception e) {
            log.error("fail to delete object");
        }
    }

    @Override
    public void removeFile(List<String> urls) {
        for (String url : urls) {
            removeFile(url);
        }
    }

    private String uploadObject(MultipartFile file) throws IOException {
        String objectName = file.getOriginalFilename() + UUID.randomUUID();
        BlobId blobId = BlobId.of(BUCKET_NAME, objectName);
        BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();

        Storage.BlobWriteOption precondition;
        if (storage.get(BUCKET_NAME, objectName) == null) {
            // For a target object that does not yet exist, set the DoesNotExist precondition.
            // This will cause the request to fail if the object is created before the request runs.
            precondition = Storage.BlobWriteOption.doesNotExist();
        } else {
            // If the destination already exists in your bucket, instead set a generation-match
            // precondition. This will cause the request to fail if the existing object's generation
            // changes before the request runs.
            precondition =
                    Storage.BlobWriteOption.generationMatch(
                            storage.get(BUCKET_NAME, objectName).getGeneration());
        }
        storage.createFrom(blobInfo, file.getInputStream(), precondition);
        return "https://storage.googleapis.com/" + BUCKET_NAME + "/" + objectName;
    }

    // 파일 병렬 업로드
//    private List<String> uploadObjects(String bucketName, List<MultipartFile> files) throws IOException {
//        TransferManager transferManager = TransferManagerConfig.newBuilder().build().getService();
//        ParallelUploadConfig parallelUploadConfig =
//                ParallelUploadConfig.newBuilder().setBucketName(bucketName).build();
//        List<UploadResult> results =
//                transferManager.uploadFiles(files, parallelUploadConfig).getUploadResults();
//        for (UploadResult result : results) {
//            System.out.println(
//                    "Upload for "
//                            + result.getInput().getName()
//                            + " completed with status "
//                            + result.getStatus());
//        }
//    }

}
