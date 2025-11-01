package com.fbpay.hub.paymentmethods.api;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class FbPayPayPal implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(32);
    public FbPayPaymentDefaultInfo A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FbPayPayPal) {
                FbPayPayPal fbPayPayPal = (FbPayPayPal) obj;
                if (!C24750yX.areEqual(this.A01, fbPayPayPal.A01) || !C24750yX.areEqual(this.A02, fbPayPayPal.A02) || this.A08 != fbPayPayPal.A08 || !C24750yX.areEqual(this.A03, fbPayPayPal.A03) || !C24750yX.areEqual(this.A04, fbPayPayPal.A04) || !C24750yX.areEqual(this.A05, fbPayPayPal.A05) || !C24750yX.areEqual(this.A06, fbPayPayPal.A06) || !C24750yX.areEqual(this.A07, fbPayPayPal.A07) || this.A09 != fbPayPayPal.A09 || !C24750yX.areEqual(this.A00, fbPayPayPal.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C2N6.A03(this.A01)), this.A08)))))), this.A09));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A09 ? 1 : 0);
        FbPayPaymentDefaultInfo fbPayPaymentDefaultInfo = this.A00;
        if (fbPayPaymentDefaultInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(fbPayPaymentDefaultInfo, i);
        }
    }
}
