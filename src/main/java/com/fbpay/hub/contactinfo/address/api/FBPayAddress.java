package com.fbpay.hub.contactinfo.address.api;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class FBPayAddress implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(26);
    public String A00;
    public String A01;
    public String A02;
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
            if (obj instanceof FBPayAddress) {
                FBPayAddress fBPayAddress = (FBPayAddress) obj;
                if (!C24750yX.areEqual(this.A00, fBPayAddress.A00) || !C24750yX.areEqual(this.A01, fBPayAddress.A01) || !C24750yX.areEqual(this.A02, fBPayAddress.A02) || !C24750yX.areEqual(this.A03, fBPayAddress.A03) || this.A09 != fBPayAddress.A09 || !C24750yX.areEqual(this.A04, fBPayAddress.A04) || !C24750yX.areEqual(this.A05, fBPayAddress.A05) || !C24750yX.areEqual(this.A06, fBPayAddress.A06) || !C24750yX.areEqual(this.A07, fBPayAddress.A07) || !C24750yX.areEqual(this.A08, fBPayAddress.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))), this.A09))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        String str = this.A08;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
