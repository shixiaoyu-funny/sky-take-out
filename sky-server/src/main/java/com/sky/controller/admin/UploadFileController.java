package com.sky.controller.admin;

import com.aliyuncs.exceptions.ClientException;
import com.sky.result.Result;
import com.sky.utils.AliOssUtil;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/admin/common/upload")
@Api("文件上传接口")
@Slf4j
public class UploadFileController {
    //该oss依赖早已经在配置文件中进行了控制反转（交给了spring容器管理），在这里直接使用即可
    @Autowired
    private AliOssUtil aliOssUtil;
    @PostMapping
    public Result upload(MultipartFile file){
        log.info("文件上传：{}", file.getOriginalFilename());
        String src;
        try {
            byte[] bytes = file.getBytes();
            String name=file.getOriginalFilename();
            src = aliOssUtil.upload(bytes, name);
        } catch (IOException | ClientException e) {
            throw new RuntimeException(e);
        }
        return Result.success(src);
    }
}
