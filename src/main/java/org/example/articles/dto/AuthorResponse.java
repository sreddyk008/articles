package org.example.articles.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AuthorResponse(List<Author> data) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Author(String about) {}
}
