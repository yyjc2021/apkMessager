package com.facebook.payments.shipping.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class ShippingAddressFormInput implements Parcelable {
    public static volatile Country A0B;
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(43);
    public Country A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;
    public boolean A0A;

    public Country A00() {
        if (this.A09.contains("country")) {
            return this.A00;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = Country.A01;
                }
            }
        }
        return A0B;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ShippingAddressFormInput) {
                ShippingAddressFormInput shippingAddressFormInput = (ShippingAddressFormInput) obj;
                if (!C24750yX.areEqual(this.A01, shippingAddressFormInput.A01) || !C24750yX.areEqual(this.A02, shippingAddressFormInput.A02) || !C24750yX.areEqual(this.A03, shippingAddressFormInput.A03) || !C24750yX.areEqual(this.A04, shippingAddressFormInput.A04) || !C24750yX.areEqual(A00(), shippingAddressFormInput.A00()) || this.A0A != shippingAddressFormInput.A0A || !C24750yX.areEqual(this.A05, shippingAddressFormInput.A05) || !C24750yX.areEqual(this.A06, shippingAddressFormInput.A06) || !C24750yX.areEqual(this.A07, shippingAddressFormInput.A07) || !C24750yX.areEqual(this.A08, shippingAddressFormInput.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A02(C2N6.A04(A00(), C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))))), this.A0A)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        C18P.A0w(parcel, this.A00, i);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
