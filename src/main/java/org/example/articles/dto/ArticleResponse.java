package org.example.articles.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ArticleResponse(@JsonProperty("total_pages")Integer totalPages, List<Article> data) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Article(String title, @JsonProperty("story_title") String storyTitle) {}
}
