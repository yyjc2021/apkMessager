package com.facebook.payments.cart.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import java.math.BigDecimal;
import p000X.C51T;
import p000X.L8J;
import p000X.MHQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class SimpleCartItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(59);
    public int A00;
    public int A01;
    public MHQ A02;
    public CurrencyAmount A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public SimpleCartItem(MHQ mhq, CurrencyAmount currencyAmount, String str, String str2, String str3, String str4, String str5, int i, int i2) {
        this.A04 = str;
        this.A02 = mhq;
        this.A08 = str5;
        this.A07 = str4;
        this.A06 = str3;
        this.A03 = currencyAmount;
        this.A00 = i;
        this.A01 = i2;
        this.A05 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public CurrencyAmount A00() {
        CurrencyAmount currencyAmount = this.A03;
        return new CurrencyAmount(currencyAmount.A00, currencyAmount.A01.multiply(new BigDecimal(this.A00)));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        C51T.A0F(parcel, this.A02);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A05);
    }
}
