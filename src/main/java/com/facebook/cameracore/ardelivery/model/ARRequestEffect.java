package com.facebook.cameracore.ardelivery.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.L85;

/* loaded from: classes9.dex */
public final class ARRequestEffect implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(81);
    public ARRequestAsset A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeTypedList(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        AbstractC44814L6t.A16(parcel, this.A01);
    }
}
