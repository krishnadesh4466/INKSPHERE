
package com.example.demo.controller;

import com.example.demo.model.Article;
import com.example.demo.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    private ArticleRepository articleRepository;

    @GetMapping("")
    public String redirectToDashboard() {
        return "redirect:/author-dashboard.html";
    }

    @PostMapping("/submit")
    public String handleArticleSubmission(
            @RequestParam String title,
            @RequestParam String category,
            @RequestParam String content,
            @RequestParam(required = false) MultipartFile image
    ) throws IOException {

        Article article = new Article();
        article.setTitle(title);
        article.setCategory(category);
        article.setContent(content);
        article.setSubmissionDate(LocalDate.now());
        article.setStatus("PENDING");

        if (image != null && !image.isEmpty()) {
            article.setImage(image.getBytes());
            article.setImageName(image.getOriginalFilename());
        }

        articleRepository.save(article);

        return "redirect:/author";
    }
    
    @RestController
    @RequestMapping("/api/author")
    public class AuthorRestController {

        @Autowired
        private ArticleRepository articleRepository;

        @GetMapping("/articles")
        public List<Article> getAllArticles() {
            return articleRepository.findAll(); // Later you can filter by author
        }
    }

}
