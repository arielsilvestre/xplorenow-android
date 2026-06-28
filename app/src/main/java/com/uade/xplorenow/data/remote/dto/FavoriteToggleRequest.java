package com.uade.xplorenow.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class FavoriteToggleRequest {

    @SerializedName("activityId")
    private final long activityId;

    public FavoriteToggleRequest(long activityId) {
        this.activityId = activityId;
    }
}
