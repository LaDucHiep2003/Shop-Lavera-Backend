package com.example.shop_LAVERA.Service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {
    @Autowired
    private Cloudinary cloudinary;

    /**
     * Upload file lên Cloudinary
     */
    public String uploadFile(MultipartFile file) {
        try {
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
                    ObjectUtils.asMap(
                            "folder", "products",  // Tên folder trên Cloudinary
                            "resource_type", "auto"
                    ));
            return uploadResult.get("secure_url").toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload image to Cloudinary: " + e.getMessage());
        }
    }

    /**
     * Xóa file từ Cloudinary
     */
    public void deleteFile(String publicId) {
        try {
            cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete image from Cloudinary: " + e.getMessage());
        }
    }

    /**
     * Extract public_id từ URL
     */
    public String extractPublicId(String imageUrl) {
        if (imageUrl == null || imageUrl.isEmpty()) {
            return null;
        }
        // URL format: https://res.cloudinary.com/[cloud_name]/image/upload/v[version]/[public_id].[format]
        String[] parts = imageUrl.split("/");
        if (parts.length > 0) {
            String lastPart = parts[parts.length - 1];
            // Remove extension
            return lastPart.substring(0, lastPart.lastIndexOf('.'));
        }
        return null;
    }
}
