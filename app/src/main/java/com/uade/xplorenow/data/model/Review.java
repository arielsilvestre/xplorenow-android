package com.uade.xplorenow.data.model;

import com.google.gson.annotations.SerializedName;

public class Review {

    @SerializedName("id")
    private long id;

    @SerializedName("activityId")
    private long activityId;

    @SerializedName("userId")
    private long userId;

    @SerializedName("stars")
    private int stars;

    @SerializedName("comment")
    private String comment;

    public long getId() { return id; }
    public long getActivityId() { return activityId; }
    public long getUserId() { return userId; }
    public int getStars() { return stars; }
    public String getComment() { return comment; }
}
