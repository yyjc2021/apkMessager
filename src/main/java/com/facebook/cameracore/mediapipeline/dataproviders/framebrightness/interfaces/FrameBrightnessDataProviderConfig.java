package com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces;

import com.facebook.tigon.tigonhuc.HucClient;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes5.dex */
public final class FrameBrightnessDataProviderConfig {
    public final int frameProcessorDelayTolerance;
    public final int frameProcessorTimeToLive;
    public final int frameProcessorWaitTimeout;

    public /* synthetic */ FrameBrightnessDataProviderConfig(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this.frameProcessorDelayTolerance = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
        this.frameProcessorWaitTimeout = 70000;
        this.frameProcessorTimeToLive = 15000;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FrameBrightnessDataProviderConfig() {
        int i = 0;
        this(i, i, i, 7, null);
    }
}
