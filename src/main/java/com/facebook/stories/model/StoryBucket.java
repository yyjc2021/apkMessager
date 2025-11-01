package com.facebook.stories.model;

import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import p000X.AbstractC52335Pks;
import p000X.C0RU;

@AutoGenJsonSerializer
/* loaded from: classes10.dex */
public abstract class StoryBucket extends AbstractC52335Pks {
    public StoryBucket() {
        throw C0RU.createAndThrow();
    }

    @JsonProperty("bucket_type")
    public abstract int getBucketType();

    @JsonProperty("id")
    public abstract String getId();

    @JsonProperty("owner")
    public abstract AudienceControlData getOwner();

    @SerializedName("trackingString")
    @JsonProperty("tracking_string")
    public abstract String getTrackingString();
}
