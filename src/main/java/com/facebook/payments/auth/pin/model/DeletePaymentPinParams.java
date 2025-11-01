package com.facebook.payments.auth.pin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class DeletePaymentPinParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(47);
    public long A00;
    public String A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("pinOrPassword", this.A01);
        stringHelper.add("pinId", this.A00);
        stringHelper.add("isPin", this.A02);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
