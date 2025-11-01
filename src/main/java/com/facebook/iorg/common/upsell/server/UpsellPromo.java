package com.facebook.iorg.common.upsell.server;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC50865Og0;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class UpsellPromo implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(9);
    public String A05 = null;
    public String A08 = null;
    public String A03 = null;
    public String A01 = null;
    public String A06 = null;
    public boolean A0A = false;
    public boolean A09 = false;

    @Deprecated
    public String A00 = null;
    public String A07 = null;

    @Deprecated
    public String A04 = null;
    public String A02 = null;

    public UpsellPromo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A06);
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A09 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A07);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
    }
}
