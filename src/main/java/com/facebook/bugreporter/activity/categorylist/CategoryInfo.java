package com.facebook.bugreporter.activity.categorylist;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L85;

/* loaded from: classes9.dex */
public final class CategoryInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(69);
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A00);
        parcel.writeBooleanArray(new boolean[]{this.A05});
        parcel.writeString(this.A02);
        parcel.writeBooleanArray(new boolean[]{this.A04});
    }
}
