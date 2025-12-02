package com.itzxy.controller;

import com.itzxy.pojo.Result;
import com.itzxy.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;
@RestController
public class UploadController {

    private static final Logger logger = LoggerFactory.getLogger(UploadController.class);
    @PostMapping("/api/manager/upload")
    public Result upload(MultipartFile image) throws IOException {
        logger.info("文件上传：{}",image);
        String originalFilename= image.getOriginalFilename();

        int index = originalFilename.lastIndexOf(".");
        String ext = originalFilename.substring(index);

        String newFileName= UUID.randomUUID().toString()+ext;


        image.transferTo((new File("C:\\Users\\Violet\\IdeaProjects\\simple-library-management-system\\frontend\\public\\images\\"+newFileName)));
        return Result.success("images/"+newFileName);
    }

}
