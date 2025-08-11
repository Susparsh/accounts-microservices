package com.eazybytes.accounts.controller;

import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.IFileService;
import com.eazybytes.accounts.utils.FileUtils;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/files")
@Data
@AllArgsConstructor(onConstructor = @__(@Autowired))
@NoArgsConstructor
public class FileAPIsController {


    IFileService fileService;

    @GetMapping("/downloadProfilePicture/{id}/")
    public void downloadFile(@PathVariable Long id) {
    }


    @PostMapping("/uploadProfilePicture/{id}/")
    public ResponseEntity<ResponseDto> uploadProfilePicture(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {

        if(file == null || file.isEmpty()){
            return ResponseEntity.badRequest().build();
        }

        String rawFileName = file.getOriginalFilename();
        if(rawFileName==null || rawFileName.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        String fileName = StringUtils.cleanPath(file.getOriginalFilename());

//        String fileCode = FileUtils.uploadFile(fileName, file);
        return ResponseEntity.ok(new ResponseDto("200", "File uploaded successfully"));
    }
}
