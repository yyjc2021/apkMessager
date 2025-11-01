package com.facebook.abtest.p003qe.protocol.sync;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class QuickExperimentLoggingParams implements Parcelable {
    public static Parcelable.Creator CREATOR = C48760NRu.A00(47);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
    }
}
