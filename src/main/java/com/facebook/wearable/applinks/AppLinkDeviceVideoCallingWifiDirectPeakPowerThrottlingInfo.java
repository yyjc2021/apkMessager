package com.facebook.wearable.applinks;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public enum AppLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo implements Parcelable {
    UNKNOWN(0),
    NONE(1),
    CRITICAL(2),
    TERMINATION(3);

    public static final Parcelable.Creator CREATOR = C36455HTq.A00(12);
    public final int value;

    AppLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo(int i) {
        this.value = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this);
    }
}
