package com.fbpay.w3c;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93764aE;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class W3CCardDetail implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(41);
    public CardDetails A00;
    public Boolean A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public W3CCardDetail(CardDetails cardDetails, Boolean bool, String str, String str2, String str3, String str4, boolean z) {
        C2N6.A07(cardDetails, "cardDetails");
        this.A00 = cardDetails;
        this.A06 = z;
        this.A01 = bool;
        C2N6.A07(str, "latestBoundDevice");
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof W3CCardDetail) {
                W3CCardDetail w3CCardDetail = (W3CCardDetail) obj;
                if (!C24750yX.areEqual(this.A00, w3CCardDetail.A00) || this.A06 != w3CCardDetail.A06 || !C24750yX.areEqual(this.A01, w3CCardDetail.A01) || !C24750yX.areEqual(this.A02, w3CCardDetail.A02) || !C24750yX.areEqual(this.A03, w3CCardDetail.A03) || !C24750yX.areEqual(this.A04, w3CCardDetail.A04) || !C24750yX.areEqual(this.A05, w3CCardDetail.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A03(this.A00), this.A06))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A06 ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A01);
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
