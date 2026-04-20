package com.ra.hn_k24_cntt2_leducanh_005.model;

import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;


public class Attraction {
    private Long id;

    @NotBlank(message = "Tên địa danh không được để trống")
    @Size(min = 10, max = 200, message = "Độ dài từ 10 đến 200 ký tự")
    private String name;
    @NotBlank(message = "Tỉnh/Thành phố không được để trống hoặc chỉ có khoảng trắng")
    private String location;
    private String description;
    @NotNull(message = "Đánh giá không được để trống")
    @Min(value = 1, message = "Điểm đánh giá thấp nhất là 1.0")
    @Max(value = 5, message = "Điểm đánh giá cao nhất là 5.0")
    private Double rating;

    private String coverImage;
    private MultipartFile imageFile;

    public Attraction() {
    }

    public Attraction(Long id, String name, String location, String description, Double rating, String coverImage, MultipartFile imageFile) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.rating = rating;
        this.coverImage = coverImage;
        this.imageFile = imageFile;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public MultipartFile getImageFile() {
        return imageFile;
    }

    public void setImageFile(MultipartFile imageFile) {
        this.imageFile = imageFile;
    }
}