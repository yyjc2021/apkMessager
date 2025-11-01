package com.fbpay.w3c;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;
import p000X.NDv;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Address implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(36);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public Address(NDv nDv) {
        this.A00 = nDv.A00;
        this.A01 = nDv.A01;
        this.A02 = nDv.A02;
        this.A03 = nDv.A03;
        this.A04 = nDv.A04;
        this.A05 = nDv.A05;
        this.A06 = nDv.A06;
        this.A07 = nDv.A07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Address(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
        this.A05 = str6;
        this.A06 = str7;
        this.A07 = str8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Address) {
                Address address = (Address) obj;
                if (!C24750yX.areEqual(this.A00, address.A00) || !C24750yX.areEqual(this.A01, address.A01) || !C24750yX.areEqual(this.A02, address.A02) || !C24750yX.areEqual(this.A03, address.A03) || !C24750yX.areEqual(this.A04, address.A04) || !C24750yX.areEqual(this.A05, address.A05) || !C24750yX.areEqual(this.A06, address.A06) || !C24750yX.areEqual(this.A07, address.A07)) {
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
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
