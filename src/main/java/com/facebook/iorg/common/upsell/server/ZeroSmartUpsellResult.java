package com.facebook.iorg.common.upsell.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC50865Og0;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class ZeroSmartUpsellResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(14);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public ZeroSmartUpsellResult() {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        this.A03 = "";
        this.A01 = "";
        this.A02 = "";
        this.A04 = false;
        this.A00 = immutableListM410of;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeByte(this.A04 ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.A00);
    }
}
