package com.facebook.spherical.video.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC50865Og0;
import p000X.C2N6;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class KeyframeParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(3);
    public float A00;
    public int A01;
    public int A02;
    public long A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KeyframeParams) {
                KeyframeParams keyframeParams = (KeyframeParams) obj;
                if (this.A00 != keyframeParams.A00 || this.A01 != keyframeParams.A01 || this.A03 != keyframeParams.A03 || this.A02 != keyframeParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A01((AbstractC50865Og0.A01(this.A00) * 31) + this.A01, this.A03) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A02);
    }
}
