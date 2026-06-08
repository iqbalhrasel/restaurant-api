package com.pxc.restaurant_api.product_images;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Iterator;
import java.util.UUID;


@Service
public class ProductImageService {
    private final String UPLOAD_DIR = "uploaded_images/";

    public ProductImageService(){
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public String saveFile(MultipartFile file) throws IOException {
        byte[] webpBytes = processImage(file);

        String fileName = UUID.randomUUID() + ".webp";

        Path path = Paths.get(UPLOAD_DIR + fileName);
        Files.write(path, webpBytes);

        return fileName;
    }

    public void deleteFile(String fileName) {
        if (fileName == null) return;

        Path path = Paths.get(UPLOAD_DIR + fileName);
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            throw new ImageNotProcessedException("Old image couldn't be deleted");
        }
    }

    private byte[] processImage(MultipartFile file) throws IOException {
        if ("image/webp".equals(file.getContentType())) {
            return file.getBytes();
        }

        BufferedImage bufferedImage = ImageIO.read(file.getInputStream());

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        Iterator<ImageWriter> writers = ImageIO.getImageWritersByMIMEType("image/webp");

        if (!writers.hasNext()) {
            throw new RuntimeException("No WebP writer found");
        }

        ImageWriter writer = writers.next();

        ImageOutputStream ios = ImageIO.createImageOutputStream(baos);

        writer.setOutput(ios);

        ImageWriteParam param = writer.getDefaultWriteParam();

        if (param.canWriteCompressed()) {
            param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
            param.setCompressionType(param.getCompressionTypes()[0]);
            param.setCompressionQuality(0.8f);
        }

        writer.write(
                null,
                new IIOImage(bufferedImage, null, null),
                param
        );

        ios.close();
        writer.dispose();

        return baos.toByteArray();
    }
}
