package com.examly.springapp.model;




public class Rating {
    private Long ratingId;
    private int score;
    private Long userId;
    private Long productId;
    public Long getRatingId() {
        return ratingId;
    }
    public Rating() {
    }
    public void setRatingId(Long ratingId) {
        this.ratingId = ratingId;
    }
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

}
