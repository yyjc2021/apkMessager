package com.facebook.iorg.common.upsell.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC50865Og0;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class ZeroRecommendedPromoResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(12);
    public ZeroSmartUpsellResult A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;

    public ZeroRecommendedPromoResult() {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        this.A09 = null;
        this.A0A = null;
        this.A03 = "";
        this.A07 = null;
        this.A01 = immutableListM410of;
        this.A02 = null;
        this.A04 = null;
        this.A08 = null;
        this.A06 = null;
        this.A0C = false;
        this.A05 = null;
        this.A00 = null;
        this.A0B = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A03);
        parcel.writeString(this.A07);
        parcel.writeTypedList(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
        parcel.writeString(this.A06);
        parcel.writeByte(this.A0C ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A00, 1);
        parcel.writeString(this.A0B);
    }
}
