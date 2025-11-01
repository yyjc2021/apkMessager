package com.facebook.messaging.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C22441Alg;
import p000X.FKF;
import p000X.G5D;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ConfirmActionParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C22441Alg(84);
    public FKF A00;
    public FKF A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public ConfirmActionParams(G5D g5d) {
        this.A06 = g5d.A07;
        this.A03 = g5d.A03;
        this.A05 = g5d.A06;
        this.A01 = g5d.A01;
        this.A04 = g5d.A04;
        this.A00 = g5d.A00;
        this.A02 = g5d.A02;
        this.A07 = g5d.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeSerializable(this.A01);
        parcel.writeString(this.A04);
        parcel.writeSerializable(this.A00);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A07 ? 1 : 0);
    }
}
