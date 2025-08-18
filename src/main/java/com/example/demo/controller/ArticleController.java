package com.example.demo.controller;

import com.example.demo.model.Article;
import com.example.demo.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/articles")
@CrossOrigin(origins = {
        "http://localhost:3000",
        "http://127.0.0.1:3000",
        "http://localhost:5454"
})
public class ArticleController {

    @Autowired
    private ArticleRepository repo;

    // ✅ Upload new article
    @PostMapping
    public Article uploadArticle(
            @RequestParam String title,
            @RequestParam String category,
            @RequestParam String content,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String authorName,
            @RequestParam(required = false) MultipartFile image,
            @RequestParam(required = false) MultipartFile pdf
    ) throws IOException {

        System.out.println("📩 Received article upload request");

        Article article = new Article();
        article.setTitle(title);
        article.setCategory(category);
        article.setContent(content);
        article.setStatus(status);
        article.setAuthorName(authorName);
        article.setSubmissionDate(LocalDate.now());
        article.setApproved(false);

        if (image != null && !image.isEmpty()) {
            System.out.println("🖼 Image uploaded: " + image.getOriginalFilename());
            article.setImage(image.getBytes());
            article.setImageName(image.getOriginalFilename());
        }

        if (pdf != null && !pdf.isEmpty()) {
            System.out.println("📄 PDF uploaded: " + pdf.getOriginalFilename());
            article.setPdf(pdf.getBytes());
            article.setPdfName(pdf.getOriginalFilename());
        }

        return repo.save(article);
    }

    // ✅ Get by category
    @GetMapping("/{category}")
    public List<Article> getArticlesByCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    // ✅ Get single article
    @GetMapping("/view/{id}")
    public Article getArticleById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // ✅ Serve image from DB
    @GetMapping("/image/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        Article article = repo.findById(id).orElse(null);
        if (article == null || article.getImage() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG) // change if PNG
                .body(article.getImage());
    }

    // ✅ Serve PDF from DB
    @GetMapping("/pdf/{id}")
    public ResponseEntity<byte[]> getPdf(@PathVariable Long id) {
        Article article = repo.findById(id).orElse(null);
        if (article == null || article.getPdf() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + article.getPdfName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(article.getPdf());
    }
}
