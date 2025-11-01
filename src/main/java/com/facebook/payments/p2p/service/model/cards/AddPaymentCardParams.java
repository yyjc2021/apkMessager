package com.facebook.payments.p2p.service.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class AddPaymentCardParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(63);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;

    public static void A00(String str, String str2) {
        Preconditions.checkNotNull(str, AbstractC10760Rg.A0k("null ", str2, " when attempting to add a card"));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("creditCardNumber", this.A04);
        stringHelper.add("month", this.A00);
        stringHelper.add("year", this.A01);
        stringHelper.add("csc", this.A0A);
        stringHelper.add(ServerW3CShippingAddressConstants.POSTAL_CODE, this.A03);
        stringHelper.add("country", this.A02);
        stringHelper.add("userid", this.A0B);
        stringHelper.add("productType", this.A09);
        stringHelper.add("productId", this.A08);
        stringHelper.add("platformTrustToken", this.A07);
        stringHelper.add("creditCardNumberFirst6", this.A05);
        return AbstractC44813L6s.A0e(stringHelper, this.A06, "creditCardNumberLast4");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
    }
}
