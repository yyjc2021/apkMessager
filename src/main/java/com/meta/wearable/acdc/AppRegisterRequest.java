package com.meta.wearable.acdc;

import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.LB8;

/* loaded from: classes8.dex */
public class AppRegisterRequest extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(AppRegisterRequest.class);

    @SafeParcelable.Field(1)
    public byte[] appPublicKey;

    @SafeParcelable.Field(2)
    public String sdkVersion;

    public AppRegisterRequest(byte[] bArr, String str) {
        this.appPublicKey = bArr;
        this.sdkVersion = str;
    }

    public AppRegisterRequest(byte[] bArr) {
        this.sdkVersion = "";
    }

    public AppRegisterRequest() {
        this.sdkVersion = "";
    }
}
