package com.kth.softlaunchers.service.file;


import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileUploadService {


    List<String> uploadFiles(List<MultipartFile> files);
    String uploadFile(MultipartFile file);

    void removeFile(String url);
    void removeFile(List<String> url);
}
