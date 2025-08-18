package com.example.demo.controller;

import com.example.demo.model.Article;
import com.example.demo.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000", "http://localhost:5454"})
public class AdminRestController {

    @Autowired
    private ArticleRepository articleRepository;

    // List all or filter by category
    @GetMapping("/articles")
    public List<Article> getArticles(@RequestParam(required = false) String category) {
        if (category != null && !category.isEmpty()) {
            return articleRepository.findByCategory(category);
        }
        return articleRepository.findAll();
    }

    // Approve article
    @PostMapping("/approve/{id}")
    public void approve(@PathVariable Long id) {
        articleRepository.findById(id).ifPresent(article -> {
            article.setApproved(true);
            article.setStatus("APPROVED");
            articleRepository.save(article);
        });
    }

    // Reject article
    @PostMapping("/reject/{id}")
    public void reject(@PathVariable Long id) {
        articleRepository.findById(id).ifPresent(article -> {
            article.setStatus("REJECTED");
            articleRepository.save(article);
        });
    }

    // Delete article
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        articleRepository.deleteById(id);
    }

    // Post to home
    @PostMapping("/post/{id}")
    public void postToHome(@PathVariable Long id) {
        articleRepository.findById(id).ifPresent(article -> {
            article.setStatus("POSTED");
            articleRepository.save(article);
        });
    }

    // Update article
    @PutMapping("/update/{id}")
    public Article updateArticle(@PathVariable Long id, @RequestBody Article updatedArticle) {
        return articleRepository.findById(id).map(article -> {
            article.setTitle(updatedArticle.getTitle());
            article.setCategory(updatedArticle.getCategory());
            article.setContent(updatedArticle.getContent());
            article.setAuthorName(updatedArticle.getAuthorName());
            article.setImage(updatedArticle.getImage());
            article.setImageName(updatedArticle.getImageName());
            article.setPdf(updatedArticle.getPdf());
            article.setPdfName(updatedArticle.getPdfName());
            article.setSubmissionDate(updatedArticle.getSubmissionDate());
            return articleRepository.save(article);
        }).orElseThrow(() -> new RuntimeException("Article not found"));
    }

    // Get single article
    @GetMapping("/article/{id}")
    public Article getArticle(@PathVariable Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));
    }

    // Serve PDF directly
    @GetMapping("/view-pdf/{id}")
    public ResponseEntity<byte[]> viewPdf(@PathVariable Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));

        if (article.getPdf() == null) {
            throw new RuntimeException("PDF not found for this article");
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + article.getPdfName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(article.getPdf());
    }
}
