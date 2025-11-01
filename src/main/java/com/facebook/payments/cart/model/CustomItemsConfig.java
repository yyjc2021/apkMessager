package com.facebook.payments.cart.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CustomItemsConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(56);
    public int A00;
    public ImmutableMap A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeMap(this.A01);
    }
}
