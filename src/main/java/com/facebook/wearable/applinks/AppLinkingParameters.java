package com.facebook.wearable.applinks;

import android.os.ParcelUuid;
import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.LB8;

/* loaded from: classes8.dex */
public class AppLinkingParameters extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(AppLinkingParameters.class);

    @SafeParcelable.Field(3)
    public byte[] devicePublicKey;

    @SafeParcelable.Field(2)
    public byte[] linkedAppPrivateKey;

    @SafeParcelable.Field(1)
    public ParcelUuid serviceUUID;

    public AppLinkingParameters(ParcelUuid parcelUuid, byte[] bArr, byte[] bArr2) {
        this.serviceUUID = parcelUuid;
        this.linkedAppPrivateKey = bArr;
        this.devicePublicKey = bArr2;
    }

    public AppLinkingParameters() {
    }
}
