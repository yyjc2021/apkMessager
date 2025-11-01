package com.fbpay.w3c;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC93764aE;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;
import p000X.C4GG;
import p000X.ECK;
import p000X.NE6;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class CardDetails implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(37);
    public Address A00;
    public ImmutableList A01;
    public Boolean A02;
    public Boolean A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;

    public CardDetails(NE6 ne6) {
        this.A06 = ne6.A06;
        this.A00 = ne6.A00;
        this.A01 = ne6.A01;
        this.A07 = ne6.A07;
        this.A08 = ne6.A08;
        this.A09 = ne6.A09;
        this.A0A = ne6.A0A;
        this.A0B = ne6.A0B;
        this.A0C = ne6.A0C;
        this.A04 = ne6.A04;
        this.A05 = ne6.A05;
        this.A02 = ne6.A02;
        this.A03 = ne6.A03;
        this.A0D = ne6.A0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CardDetails) {
                CardDetails cardDetails = (CardDetails) obj;
                if (!C24750yX.areEqual(this.A06, cardDetails.A06) || !C24750yX.areEqual(this.A00, cardDetails.A00) || !C24750yX.areEqual(this.A01, cardDetails.A01) || !C24750yX.areEqual(this.A07, cardDetails.A07) || !C24750yX.areEqual(this.A08, cardDetails.A08) || !C24750yX.areEqual(this.A09, cardDetails.A09) || !C24750yX.areEqual(this.A0A, cardDetails.A0A) || !C24750yX.areEqual(this.A0B, cardDetails.A0B) || !C24750yX.areEqual(this.A0C, cardDetails.A0C) || !C24750yX.areEqual(this.A04, cardDetails.A04) || !C24750yX.areEqual(this.A05, cardDetails.A05) || !C24750yX.areEqual(this.A02, cardDetails.A02) || !C24750yX.areEqual(this.A03, cardDetails.A03) || !C24750yX.areEqual(this.A0D, cardDetails.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0D, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A06))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A06);
        C18P.A0w(parcel, this.A00, i);
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A0y(parcel, this.A04);
        C18P.A0y(parcel, this.A05);
        AbstractC93764aE.A0o(parcel, this.A02);
        AbstractC93764aE.A0o(parcel, this.A03);
        String str = this.A0D;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
