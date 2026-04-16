package com.cxcy.util;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

import jakarta.servlet.http.Part;

public class FileUtil {
    private static final String UPLOAD_DIR = "uploads";

    public static String uploadFile(Part part, String savePath) throws IOException {
        String fileName = part.getSubmittedFileName();
        if (fileName == null || fileName.isEmpty()) {
            return null;
        }

        // 生成唯一文件名
        String extension = fileName.substring(fileName.lastIndexOf("."));
        String uniqueFileName = UUID.randomUUID().toString() + extension;

        // 创建保存目录
        File uploadDir = new File(savePath + File.separator + UPLOAD_DIR);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        // 保存文件
        File file = new File(uploadDir, uniqueFileName);
        try (InputStream inputStream = part.getInputStream();
                OutputStream outputStream = new java.io.FileOutputStream(file)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }

        return UPLOAD_DIR + File.separator + uniqueFileName;
    }

    public static String getUploadPath(String contextPath) {
        return contextPath + File.separator + UPLOAD_DIR;
    }
}
