package com.facebook.iorg.common.upsell.server;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC50865Og0;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class UpsellDialogScreenContent implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(8);
    public String A04 = "";
    public String A00 = "";
    public String A01 = "";
    public String A02 = "";
    public String A03 = "";

    public UpsellDialogScreenContent() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
