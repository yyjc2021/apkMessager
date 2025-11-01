package com.facebook.payments.p2p.service.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class EditPaymentCardParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(66);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("credentialId", this.A03);
        stringHelper.add("month", this.A00);
        stringHelper.add("year", this.A01);
        stringHelper.add("csc", this.A05);
        stringHelper.add(ServerW3CShippingAddressConstants.POSTAL_CODE, this.A02);
        return AbstractC44813L6s.A0e(stringHelper, this.A04, "platformTrustToken");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A05);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
    }
}
