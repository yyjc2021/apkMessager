package com.facebook.photos.base.analytics.upload.images;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mapbox.mapboxsdk.style.layers.Property;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes10.dex */
public final class ImageData {

    @JsonProperty("bytes")
    public long bytes;

    @JsonProperty("format")
    public String format;

    @JsonProperty(Property.ICON_TEXT_FIT_HEIGHT)
    public int height;

    @JsonProperty("ms_ssim")
    public Double msSsim;

    @JsonProperty("rotation")
    public int rotation;

    @JsonProperty(Property.ICON_TEXT_FIT_WIDTH)
    public int width;
}
