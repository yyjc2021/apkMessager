package com.facebook.payments.p2m.buyershipping.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class ShippingAddress implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(27);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ShippingAddress) {
                ShippingAddress shippingAddress = (ShippingAddress) obj;
                if (!C24750yX.areEqual(this.A00, shippingAddress.A00) || !C24750yX.areEqual(this.A01, shippingAddress.A01) || !C24750yX.areEqual(this.A02, shippingAddress.A02) || !C24750yX.areEqual(this.A03, shippingAddress.A03) || !C24750yX.areEqual(this.A04, shippingAddress.A04) || !C24750yX.areEqual(this.A05, shippingAddress.A05) || !C24750yX.areEqual(this.A06, shippingAddress.A06) || !C24750yX.areEqual(this.A07, shippingAddress.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
    }
}
