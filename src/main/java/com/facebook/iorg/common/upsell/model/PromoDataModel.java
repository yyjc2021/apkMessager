package com.facebook.iorg.common.upsell.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC50865Og0;
import p000X.AbstractC57475So8;
import p000X.C0RG;
import p000X.EnumC52191Pew;

/* loaded from: classes10.dex */
public final class PromoDataModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(6);
    public EnumC52191Pew A00 = null;
    public String A05 = null;
    public String A08 = null;
    public String A09 = null;
    public String A03 = null;
    public String A07 = null;
    public String A06 = null;
    public String A02 = null;
    public String A04 = null;
    public Integer A01 = C0RG.A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A03);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(AbstractC57475So8.A00(this.A01));
    }
}
