package com.meta.wearable.acdc;

import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.LB8;

/* loaded from: classes8.dex */
public class AppUnregisterRequest extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(AppUnregisterRequest.class);

    @SafeParcelable.Field(1)
    public String sdkVersion;

    public AppUnregisterRequest(String str) {
        this.sdkVersion = str;
    }

    public AppUnregisterRequest() {
        this.sdkVersion = "";
    }
}
