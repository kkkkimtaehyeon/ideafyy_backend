package com.kth.softlaunchers.common.config;

import com.google.cloud.storage.Storage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GoogleCloudStorageConfigTest {

    private GoogleCloudStorageConfig config;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        config = new GoogleCloudStorageConfig();
    }

    @Disabled
    @Test
    void storage_생성_성공() throws IOException {
        // given
        String projectId = "test-project-id";
        String credentialJson = createTestCredentialFile();

        ReflectionTestUtils.setField(config, "PROJECT_ID", projectId);
        ReflectionTestUtils.setField(config, "CREDENTIAL_LOCATION", credentialJson);

        // when
        Storage storage = config.storage();

        // then
        assertThat(storage).isNotNull();
        assertThat(storage.getOptions().getProjectId()).isEqualTo(projectId);
    }

    @Test
    void 잘못된_credential_파일_경로_예외_발생() {
        // given
        String projectId = "test-project-id";
        String invalidPath = "/invalid/path/credentials.json";

        ReflectionTestUtils.setField(config, "PROJECT_ID", projectId);
        ReflectionTestUtils.setField(config, "CREDENTIAL_LOCATION", invalidPath);

        // when & then
        assertThatThrownBy(() -> config.storage())
                .isInstanceOf(IOException.class);
    }

    @Test
    void 잘못된_credential_파일_형식_예외_발생() throws IOException {
        // given
        String projectId = "test-project-id";
        Path invalidCredentialFile = tempDir.resolve("invalid-credentials.json");

        // 잘못된 형식의 JSON 파일 생성
        try (FileOutputStream fos = new FileOutputStream(invalidCredentialFile.toFile())) {
            fos.write("invalid json content".getBytes());
        }

        ReflectionTestUtils.setField(config, "PROJECT_ID", projectId);
        ReflectionTestUtils.setField(config, "CREDENTIAL_LOCATION", invalidCredentialFile.toString());

        // when & then
        assertThatThrownBy(() -> config.storage())
                .isInstanceOf(IOException.class);
    }

    /**
     * 테스트용 GCP 서비스 계정 credential JSON 파일 생성
     * 실제 환경에서는 Mock을 사용하거나 테스트용 서비스 계정을 사용하는 것이 좋습니다.
     */
    private String createTestCredentialFile() throws IOException {
        Path credentialFile = tempDir.resolve("test-credentials.json");

        String credentialJson = """
                {
                  "type": "service_account",
                  "project_id": "test-project-id",
                  "private_key_id": "key-id",
                  "private_key": "-----BEGIN PRIVATE KEY-----\\nMIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQC7W8jPx5aSKSUz\\nNyTRsN8K8mxK8xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5\\nxJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKv\\nTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3Vv\\nFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKx\\nN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5x\\nJxKxN3VvAgMBAAECggEABCdxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3Vv\\nFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKx\\nN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5x\\nJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvT\\nqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvF\\nbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN\\n3VvFbQKBgQDqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK\\n5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbK\\nvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3V\\nvFbKvTqK5wKBgQDMW8jPx5aSKSUzNyTRsN8K8mxK8xJxKxN3VvFbKvTqK5xJxKxN\\n3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJ\\nxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTq\\nK5xJxKxN3QKBgQCW8jPx5aSKSUzNyTRsN8K8mxK8xJxKxN3VvFbKvTqK5xJxKxN3\\nVvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJx\\nKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK\\n5xJxKxN3VwKBgBW8jPx5aSKSUzNyTRsN8K8mxK8xJxKxN3VvFbKvTqK5xJxKxN3V\\nvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxK\\nxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5\\nxJxKxN3VBAoGBAKW8jPx5aSKSUzNyTRsN8K8mxK8xJxKxN3VvFbKvTqK5xJxKxN3\\nVvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJx\\nKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK5xJxKxN3VvFbKvTqK\\n5xJxKxN3Vv==\\n-----END PRIVATE KEY-----\\n",
                  "client_email": "test@test-project-id.iam.gserviceaccount.com",
                  "client_id": "123456789",
                  "auth_uri": "https://accounts.google.com/o/oauth2/auth",
                  "token_uri": "https://oauth2.googleapis.com/token",
                  "auth_provider_x509_cert_url": "https://www.googleapis.com/oauth2/v1/certs",
                  "client_x509_cert_url": "https://www.googleapis.com/robot/v1/metadata/x509/test%40test-project-id.iam.gserviceaccount.com"
                }
                """;

        try (FileOutputStream fos = new FileOutputStream(credentialFile.toFile())) {
            fos.write(credentialJson.getBytes());
        }

        return credentialFile.toString();
    }
}