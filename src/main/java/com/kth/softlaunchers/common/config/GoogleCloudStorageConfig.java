package com.kth.softlaunchers.common.config;

import com.google.auth.Credentials;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.io.IOException;

@Configuration
public class GoogleCloudStorageConfig {

    @Value("${cloud.gcp.gcs.project-id}")
    private String PROJECT_ID;

//    @Value("${cloud.gcp.gcs.credential-location}")
//    private String CREDENTIAL_LOCATION;

    @Bean
    public Storage storage() throws IOException {
//        Credentials credentials = GoogleCredentials.fromStream(new FileInputStream(CREDENTIAL_LOCATION));
        return StorageOptions.newBuilder()
                .setProjectId(PROJECT_ID)
//                .setCredentials(credentials)
                .build().getService();
//        return StorageOptions.getDefaultInstance().getService();
    }
}


