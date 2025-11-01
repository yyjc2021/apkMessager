package com.facebook.payments.paymentmethods.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4GG;
import p000X.ECK;

/* loaded from: classes9.dex */
public final class AltPayPricepoint implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(8);
    public CurrencyAmount A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AltPayPricepoint) {
                AltPayPricepoint altPayPricepoint = (AltPayPricepoint) obj;
                if (!C24750yX.areEqual(this.A03, altPayPricepoint.A03) || !C24750yX.areEqual(this.A04, altPayPricepoint.A04) || !C24750yX.areEqual(this.A00, altPayPricepoint.A00) || !C24750yX.areEqual(this.A05, altPayPricepoint.A05) || !C24750yX.areEqual(this.A01, altPayPricepoint.A01) || !C24750yX.areEqual(this.A06, altPayPricepoint.A06) || !C24750yX.areEqual(this.A07, altPayPricepoint.A07) || this.A09 != altPayPricepoint.A09 || !C24750yX.areEqual(this.A02, altPayPricepoint.A02) || !C24750yX.areEqual(this.A08, altPayPricepoint.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A03(this.A03))))))), this.A09)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A00, i);
        ECK.A1N(parcel, this.A05);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A09 ? 1 : 0);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        parcel.writeString(this.A08);
    }
}
