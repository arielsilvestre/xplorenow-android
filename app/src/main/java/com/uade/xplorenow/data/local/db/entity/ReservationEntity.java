package com.uade.xplorenow.data.local.db.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "reservations")
public class ReservationEntity {

    @PrimaryKey
    public long id;

    public long activityId;
    public String activityName;
    public String date;
    public int people;
    public String status;
    public long savedAt;
}
