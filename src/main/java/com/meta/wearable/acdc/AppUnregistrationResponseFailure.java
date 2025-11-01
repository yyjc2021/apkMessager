package com.meta.wearable.acdc;

import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.LB8;

/* loaded from: classes8.dex */
public class AppUnregistrationResponseFailure extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(AppUnregistrationResponseFailure.class);

    @SafeParcelable.Field(1)
    public int error;

    @SafeParcelable.Field(2)
    public String message;

    public AppUnregistrationResponseFailure(int i, String str) {
        this.error = i;
        this.message = str;
    }

    public AppUnregistrationResponseFailure() {
        this.message = "";
    }
}
