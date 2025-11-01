package com.meta.wearable.acdc;

import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.LB8;

/* loaded from: classes8.dex */
public class WiFiLeaseDisposeResponseFailure extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(WiFiLeaseDisposeResponseFailure.class);

    @SafeParcelable.Field(1)
    public int error;

    @SafeParcelable.Field(2)
    public String message;

    public WiFiLeaseDisposeResponseFailure(int i, String str) {
        this.error = i;
        this.message = str;
    }

    public WiFiLeaseDisposeResponseFailure() {
        this.message = "";
    }
}
