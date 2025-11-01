package com.facebook.traffic.constants;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes4.dex */
public enum BweAnnotationRequestType {
    UNKNOWN(XplatRemoteAsset.UNKNOWN),
    ANDROID_PREFETCH_VIDEO("android-prefetch-video"),
    ANDROID_PLAYING_VIDEO("android-playing-video");

    public final String value;

    BweAnnotationRequestType(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
