package com.eazybytes.accounts.utils;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;

public class FileUtils {

    public static final String FILE_SEPARATOR = "/";
    public static final String FILE_EXTENSION = ".jpg";



//    public static String uploadFile(String fileName, MultipartFile file) throws IOException {
//        Path path = Path.of(fileName);
//
//    }






    public static String getFilePath(String fileName) {
        return FILE_SEPARATOR + fileName + FILE_EXTENSION;
    }

    public static String getFileName(String filePath) {
        return filePath.substring(filePath.lastIndexOf(FILE_SEPARATOR) + 1, filePath.lastIndexOf(FILE_EXTENSION));
    }

    public static String getFileExtension(String filePath) {
        return filePath.substring(filePath.lastIndexOf(FILE_EXTENSION));
    }

    public static String getFileDirectory(String filePath) {
        return filePath.substring(0, filePath.lastIndexOf(FILE_SEPARATOR));
    }



}
