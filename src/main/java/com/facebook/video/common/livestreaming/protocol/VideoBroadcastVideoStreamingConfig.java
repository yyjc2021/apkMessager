package com.facebook.video.common.livestreaming.protocol;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mapbox.mapboxsdk.style.layers.Property;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
@JsonDeserialize(using = VideoBroadcastVideoStreamingConfigDeserializer.class)
/* loaded from: classes10.dex */
public abstract class VideoBroadcastVideoStreamingConfig {

    @JsonProperty("bitRate")
    public final int bitRate;

    @JsonProperty("frameRate")
    public final int frameRate;

    @JsonProperty(Property.ICON_TEXT_FIT_HEIGHT)
    public final int height;

    @JsonProperty("iFrameInterval")
    public final float iFrameInterval;

    @JsonProperty("videoProfile")
    public final String videoProfile;

    @JsonProperty(Property.ICON_TEXT_FIT_WIDTH)
    public final int width;
}
