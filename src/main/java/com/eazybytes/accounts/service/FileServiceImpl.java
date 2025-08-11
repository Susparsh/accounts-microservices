package com.eazybytes.accounts.service;

import com.eazybytes.accounts.entity.FileData;
import com.eazybytes.accounts.repository.FileDataRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

@Service
@AllArgsConstructor
public class FileServiceImpl implements IFileService {

    FileDataRepository fileDataRepository;

    private static final String PROFILE_PICTURE_FOLDER_PATH = "/Desktop/Profile Pictures/";

    @Override
    public void uploadProfilePicture(MultipartFile file, Long id) throws IOException {
        FileData fileData = new FileData();

        String fileName = StringUtils.cleanPath(file.getOriginalFilename() + "_" + id + "profile_picture");
        String fileType = file.getContentType();
        String filePath = PROFILE_PICTURE_FOLDER_PATH + fileName;

        fileData.setFileName(fileName);
        fileData.setFileSize(String.valueOf(file.getSize()));
        fileData.setFileType(fileType);
        fileData.setFilePath(filePath);

        File profilePictureFolder = new File(PROFILE_PICTURE_FOLDER_PATH);
        if(profilePictureFolder.isDirectory()){
            file.transferTo(profilePictureFolder);
        }else{
            boolean isDirectoryCreated = profilePictureFolder.mkdir();
            if(isDirectoryCreated){
                file.transferTo(profilePictureFolder);
            }else{
                throw new IOException("Some problem occurred! Could not upload file!");
            }
        }



    }
}
