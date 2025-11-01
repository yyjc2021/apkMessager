package com.facebook.payments.p2p.service.model.moneypenny;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class MoneyPennyPlaceOrderParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(71);
    public long A00;
    public long A01;
    public CurrencyAmount A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("amount", this.A02.A01.toString());
        stringHelper.add("userCredential", this.A05);
        stringHelper.add("pin", this.A04);
        stringHelper.add("fingerprintNonce", this.A03);
        stringHelper.add("requestId", this.A01);
        stringHelper.add("itemId", this.A00);
        return AbstractC44813L6s.A0e(stringHelper, this.A06, "userId");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A06);
    }
}
