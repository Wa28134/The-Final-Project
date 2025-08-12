package com.example.booksapp; 
public class Book {
    private String title;
    private String[] authors;
    private String description;
    private String publishedDate;
    private String thumbnailUrl;

    public Book(String title, String[] authors, String description, String publishedDate, String thumbnailUrl) {
        this.title = title;
        this.authors = authors;
        this.description = description;
        this.publishedDate = publishedDate;
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthorsString() {
        return authors == null || authors.length == 0 ? "Unknown Author" : String.join(", ", authors);
    }

    public String getDescription() {
        return description == null ? "No description available." : description;
    }

    public String getPublishedDate() {
        return publishedDate == null ? "Unknown" : publishedDate;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }
}