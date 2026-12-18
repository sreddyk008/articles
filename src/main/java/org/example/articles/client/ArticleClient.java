package org.example.articles.client;

import org.example.articles.dto.ArticleResponse;
import org.example.articles.dto.AuthorResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class ArticleClient {

    private final RestClient httpClient;

    public ArticleClient(RestClient.Builder builder, @Value("${hackerrank.base-url}") String baseUrl) {
        this.httpClient = builder.baseUrl(baseUrl).build();
    }

    public AuthorResponse getAuthor(String author) {
        AuthorResponse response = httpClient.get().uri("/article_users?username={author}", author).retrieve()
                .body(AuthorResponse.class);
        if(response == null || response.data() == null) {
            return new AuthorResponse(List.of());
        }

        return response;
    }

    public ArticleResponse getArticles(String author, int page) {
        ArticleResponse response = httpClient.get().uri("/articles?author={author}&page={page}", author, page).retrieve()
                .body(ArticleResponse.class);
        if(response == null) {
            return new ArticleResponse(null, List.of());
        }
        if(response.data() == null) {
            return new ArticleResponse((response.totalPages()), List.of());
        }

        return response;
    }
}
