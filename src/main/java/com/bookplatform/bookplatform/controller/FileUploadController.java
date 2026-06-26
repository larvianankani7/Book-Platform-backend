package com.bookplatform.bookplatform.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
public class FileUploadController {

    @PostMapping("/upload/cover")
    public String uploadCover(
            @RequestParam("file")
            MultipartFile file
    ) throws IOException {
        System.out.println("PDF ENDPOINT HIT");

        String fileName =
                System.currentTimeMillis()
                + "_"
                + file.getOriginalFilename();

        String uploadPath =
        System.getProperty("user.dir")
        + "/uploads/covers/";

        file.transferTo(
                new File(
                        uploadPath + fileName
                )
        );

        return "/uploads/covers/"
                + fileName;
    }

   @PostMapping("/upload/pdf")
        public String uploadPdf(
                @RequestParam("file")
                MultipartFile file
        ) throws IOException {

        String fileName =
                System.currentTimeMillis()
                + "_"
                + file.getOriginalFilename();

        String uploadPath =
                System.getProperty("user.dir")
                + "/uploads/pdfs/";

        file.transferTo(
                new File(
                        uploadPath + fileName
                )
        );

        String result =
                "/uploads/pdfs/"
                + fileName;

        System.out.println(result);

        return result;
        }
        @PostMapping("/upload/profile-picture")
public String uploadProfilePicture(
        @RequestParam("file")
        MultipartFile file
) throws IOException {

    String fileName =
            System.currentTimeMillis()
            + "_"
            + file.getOriginalFilename();

    String uploadPath =
            System.getProperty("user.dir")
            + "/uploads/profiles/";

    File directory =
            new File(uploadPath);

    if (!directory.exists()) {

        directory.mkdirs();
    }

    file.transferTo(
            new File(uploadPath + fileName)
    );

    return "/uploads/profiles/"
            + fileName;
}
}