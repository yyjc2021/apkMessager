package com.facebook.messaging.media.photoquality;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = PhotoQualityCacheItemDeserializer.class)
@JsonSerialize(using = PhotoQualityCacheItemSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public final class PhotoQualityCacheItem {

    @JsonProperty("resolution")
    public int resolution = 0;

    @JsonProperty("thumbnailResolution")
    public int thumbnailResolution = 0;

    @JsonProperty("expirationTimeMs")
    public long expirationTimeMs = 0;

    @JsonProperty("threadKey")
    public String threadKey = "";
    public PhotoQuality A00 = new PhotoQuality(0);

    public PhotoQualityCacheItem() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
