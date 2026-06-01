package com.lzp.controller;

import com.lzp.pojo.Result;
import com.lzp.utils.AliyunOSSOperator;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@Slf4j
public class UploadController {

//    @PostMapping("/upload")
//    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
//        log.info("接受参数:{},{},{}",name,age,file);
//        //获取文件名
//        String originalFilename = file.getOriginalFilename();
//
//        String extension=originalFilename.substring(originalFilename.lastIndexOf("."));
//        String newFileName = UUID.randomUUID()+ extension;
//
//        //保存文件
//        file.transferTo(new File("D:/image2/"+newFileName));
//
//        return Result.success();
//    }
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {

        log.info("文件上传:{}",file.getOriginalFilename());

        //交给OSS管理
        String url= aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename() );

        return Result.success(url);

    }
}
