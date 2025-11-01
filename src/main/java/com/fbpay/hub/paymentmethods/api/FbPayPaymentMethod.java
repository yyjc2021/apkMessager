package com.fbpay.hub.paymentmethods.api;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class FbPayPaymentMethod implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(34);
    public int A00;
    public Uri A01;
    public FbPayBankAccount A02;
    public FbPayCreditCard A03;
    public FbPayNewCreditCardOption A04;
    public FbPayNewPayPalOption A05;
    public FbPayPayPal A06;
    public FbPayShopPay A07;
    public String A08;
    public String A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FbPayPaymentMethod) {
                FbPayPaymentMethod fbPayPaymentMethod = (FbPayPaymentMethod) obj;
                if (!C24750yX.areEqual(this.A02, fbPayPaymentMethod.A02) || !C24750yX.areEqual(this.A03, fbPayPaymentMethod.A03) || !C24750yX.areEqual(this.A06, fbPayPaymentMethod.A06) || !C24750yX.areEqual(this.A07, fbPayPaymentMethod.A07) || !C24750yX.areEqual(this.A01, fbPayPaymentMethod.A01) || !C24750yX.areEqual(this.A04, fbPayPaymentMethod.A04) || !C24750yX.areEqual(this.A05, fbPayPaymentMethod.A05) || !C24750yX.areEqual(this.A08, fbPayPaymentMethod.A08) || !C24750yX.areEqual(this.A09, fbPayPaymentMethod.A09) || this.A00 != fbPayPaymentMethod.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A03, C2N6.A03(this.A02))))))))) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A02, i);
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A06, i);
        C18P.A0w(parcel, this.A07, i);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A04, i);
        C18P.A0w(parcel, this.A05, i);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        parcel.writeInt(this.A00);
    }
}
