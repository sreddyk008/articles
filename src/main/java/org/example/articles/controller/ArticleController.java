package org.example.articles.controller;

import org.example.articles.service.ArticleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    private final ArticleService service;


    public ArticleController(ArticleService service) {
        this.service = service;
    }

    @GetMapping("/history")
    public List<String> getAuthorHistory(@RequestParam("author") String author) {
        return service.getAuthorHistory(author);
    }
}
