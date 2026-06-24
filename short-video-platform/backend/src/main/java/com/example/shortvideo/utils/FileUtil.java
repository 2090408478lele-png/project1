package com.example.shortvideo.utils;

import com.example.shortvideo.exception.BusinessException;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Component
public class FileUtil {

    public String save(MultipartFile file, String rootDir, String subDir, List<String> allowTypes, long maxSize) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException("文件不能为空");
        }
        if (file.getSize() > maxSize) {
            throw new BusinessException("文件大小超出限制");
        }
        String contentType = file.getContentType();
        if (contentType == null || !allowTypes.contains(contentType)) {
            throw new BusinessException("文件类型不支持");
        }
        String originalName = file.getOriginalFilename();
        String suffix = "";
        if (originalName != null && originalName.contains(".")) {
            suffix = originalName.substring(originalName.lastIndexOf("."));
        }
        String fileName = UUID.randomUUID().toString().replace("-", "") + suffix;
        Path dir = Paths.get(rootDir, subDir).toAbsolutePath().normalize();
        Path path = dir.resolve(fileName);
        try {
            Files.createDirectories(dir);
            file.transferTo(path);
        } catch (IOException e) {
            throw new BusinessException("文件保存失败");
        }
        return "/upload/" + subDir + "/" + fileName;
    }
}
