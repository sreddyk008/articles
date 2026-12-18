package org.example.articles.service;

import org.example.articles.client.ArticleClient;
import org.example.articles.dto.ArticleResponse;
import org.example.articles.dto.AuthorResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ArticleService {

    private final ArticleClient client;

    public ArticleService(ArticleClient client) {
        this.client = client;
    }

    public List<String> getAuthorHistory(String author) {
        List<String> history = new ArrayList<>();
        addAuthorHistory(author, history);
        addArticles(author, history);
        return history;
    }

    private void addAuthorHistory(String author, List<String> history) {
        List<AuthorResponse.Author> authors = client.getAuthor(author).data();
        if(authors.isEmpty()) {
            return;
        }
        AuthorResponse.Author writer = authors.getFirst();
        if(writer != null && isNonEmpty(writer.about())) {
            history.add(writer.about());
        }
    }

    private void addArticles(String author, List<String> history) {
        ArticleResponse firstPage = client.getArticles(author, 1);
        int totalPages = firstPage.totalPages() == null ? 1 : firstPage.totalPages();
        addTitles(firstPage, history);
        for(int page = 2; page <= totalPages; page++) {
            addTitles(client.getArticles(author, page), history);
        }

    }

    private void addTitles(ArticleResponse response, List<String> history) {
        for(ArticleResponse.Article article : response.data()) {
            if(article == null) {
                continue;
            }
            String title = isNonEmpty(article.title()) ? article.title() : article.storyTitle();
            if(isNonEmpty(title)) {
                history.add(title);
            }
        }
    }

    private static boolean isNonEmpty(String value) {
        return value != null && !value.isEmpty();
    }
}
