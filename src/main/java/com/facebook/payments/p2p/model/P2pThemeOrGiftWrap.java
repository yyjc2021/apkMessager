package com.facebook.payments.p2p.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48759NRt;
import p000X.C51T;
import p000X.MFR;

/* loaded from: classes9.dex */
public final class P2pThemeOrGiftWrap implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(49);
    public int A00;
    public Uri A01;
    public Uri A02;
    public Uri A03;
    public Uri A04;
    public MFR A05;
    public String A06;
    public String A07;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C51T.A0F(parcel, this.A05);
        parcel.writeParcelable(this.A04, i);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A06);
    }
}
