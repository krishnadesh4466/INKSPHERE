package com.example.demo.controller;

import com.example.demo.model.Article;
import com.example.demo.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ArticleRepository articleRepository;

    @GetMapping("/edit/{id}")
    public String editArticleForm(@PathVariable Long id, Model model) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));
        model.addAttribute("article", article);
        return "edit-article";
    }

    @PostMapping("/edit/{id}")
    public String updateArticle(@PathVariable Long id, @ModelAttribute Article updatedArticle) {
        articleRepository.findById(id).ifPresent(article -> {
            article.setTitle(updatedArticle.getTitle());
            article.setCategory(updatedArticle.getCategory());
            article.setContent(updatedArticle.getContent());
            article.setAuthorName(updatedArticle.getAuthorName());
            article.setSubmissionDate(updatedArticle.getSubmissionDate());
            articleRepository.save(article);
        });
        return "redirect:/admin-dashboard.html";
    }
}
