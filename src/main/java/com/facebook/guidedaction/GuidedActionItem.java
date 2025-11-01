package com.facebook.guidedaction;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93734aB;
import p000X.C54144QqG;
import p000X.SXZ;

/* loaded from: classes10.dex */
public final class GuidedActionItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(1);
    public SXZ A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A08);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
        AbstractC93734aB.A1J(parcel, this.A00);
        parcel.writeValue(Boolean.valueOf(this.A0B));
        parcel.writeValue(Boolean.valueOf(this.A0C));
        AbstractC44814L6t.A16(parcel, this.A01);
        parcel.writeValue(Boolean.valueOf(this.A0E));
        parcel.writeValue(Boolean.valueOf(this.A0D));
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
    }
}
