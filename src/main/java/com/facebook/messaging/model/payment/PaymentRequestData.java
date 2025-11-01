package com.facebook.messaging.model.payment;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class PaymentRequestData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(29);
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
    }
}
