package ru.vinpin.bitrixadapterservice.service;

import io.minio.*;
import io.minio.errors.MinioException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Service
public class MinioService {

    private final MinioClient minioClient;
    private final String bucketName;

    public MinioService(MinioClient minioClient, @Value("${minio.bucket}") String bucketName) {
        this.minioClient = minioClient;
        this.bucketName = bucketName;
    }

    // Загрузка файла
    public String uploadFile(MultipartFile file) {
        try {
            String fileName = file.getOriginalFilename();
            boolean isExist = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (isExist) {
                System.out.println("Бакет с таким названием уже существует.");
            } else {
                // Создание нового бакета
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
                System.out.println("Бакет с названием " + bucketName + " был успешно создан.");
            }
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(fileName)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .contentType(file.getContentType())
                            .build()
            );
            return "Файл " + fileName + " загружен успешно!";
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки файла в MinIO", e);
        }
    }

    // Получение файла
    public InputStream getFile(String fileName) {
        try {
            return minioClient.getObject(GetObjectArgs.builder().bucket(bucketName).object(fileName).build());
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки файла из MinIO", e);
        }
    }

    // Удаление файла
    public String deleteFile(String fileName) {
        try {
            minioClient.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(fileName).build());
            return "Файл " + fileName + " удалён успешно!";
        } catch (Exception e) {
            throw new RuntimeException("Ошибка удаления файла из MinIO", e);
        }
    }

    // Проверка наличия файла
    public boolean fileExists(String fileName) {
        try {
            minioClient.statObject(StatObjectArgs.builder().bucket(bucketName).object(fileName).build());
            return true;
        } catch (MinioException e) {
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Ошибка проверки файла в MinIO", e);
        }
    }
}
