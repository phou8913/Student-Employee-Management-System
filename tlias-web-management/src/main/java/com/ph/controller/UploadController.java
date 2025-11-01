package com.ph.controller;

import com.ph.pojo.Result;
import com.ph.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    //This is for file upload

    /*
    Local disk storage method
     */
//    @PostMapping("/upload")
//    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
//        log.info("Received Parameters: {},{},{}",name,age,file);
//        //Get original file name
//        String originalFilename = file.getOriginalFilename();
//        //New file name
//        String extension=originalFilename.substring(originalFilename.lastIndexOf("."));
//        String newFileName= UUID.randomUUID().toString()+extension;
//        //Save the file
//        file.transferTo(new File("D:/images/"+newFileName));
//        return Result.success();
//    }
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("Upload File: {}",file.getOriginalFilename());
        //Submit file to OSS
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("Upload File to OSS, url: {}",url);
        return Result.success(url);
    }
}
