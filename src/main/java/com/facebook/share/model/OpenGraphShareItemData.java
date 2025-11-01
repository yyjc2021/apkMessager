package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class OpenGraphShareItemData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(69);
    public String A00;
    public String A01;
    public String A02;

    public OpenGraphShareItemData(Parcel parcel) {
        this.A02 = parcel.readString();
        this.A00 = parcel.readString();
        this.A01 = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
