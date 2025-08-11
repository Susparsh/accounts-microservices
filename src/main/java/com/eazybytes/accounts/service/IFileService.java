package com.eazybytes.accounts.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


public interface IFileService {

    public void uploadProfilePicture(MultipartFile file, Long id) throws IOException;
}
