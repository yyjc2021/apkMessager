package com.meta.wearable.acdc.sdk;

import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.LB8;

/* loaded from: classes8.dex */
public class ACDCUnregistrationResponseSuccess extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(ACDCUnregistrationResponseSuccess.class);

    @SafeParcelable.Field(1)
    public String sdkVersion;

    public ACDCUnregistrationResponseSuccess(String str) {
        this.sdkVersion = str;
    }

    public ACDCUnregistrationResponseSuccess() {
        this.sdkVersion = "";
    }
}
