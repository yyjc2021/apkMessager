package com.fbpay.hub.paymentmethods.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.fbpay.hub.contactinfo.address.api.FBPayAddress;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;
import p000X.C4GG;
import p000X.ECK;
import p000X.MIC;

/* loaded from: classes9.dex */
public final class FbPayCreditCard implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(29);
    public FBPayAddress A00;
    public FbPayPaymentDefaultInfo A01;
    public MIC A02;
    public ImmutableList A03;
    public Boolean A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FbPayCreditCard) {
                FbPayCreditCard fbPayCreditCard = (FbPayCreditCard) obj;
                if (!C24750yX.areEqual(this.A00, fbPayCreditCard.A00) || !C24750yX.areEqual(this.A03, fbPayCreditCard.A03) || !C24750yX.areEqual(this.A05, fbPayCreditCard.A05) || this.A02 != fbPayCreditCard.A02 || !C24750yX.areEqual(this.A06, fbPayCreditCard.A06) || !C24750yX.areEqual(this.A07, fbPayCreditCard.A07) || !C24750yX.areEqual(this.A08, fbPayCreditCard.A08) || !C24750yX.areEqual(this.A09, fbPayCreditCard.A09) || !C24750yX.areEqual(this.A0A, fbPayCreditCard.A0A) || !C24750yX.areEqual(this.A0B, fbPayCreditCard.A0B) || !C24750yX.areEqual(this.A04, fbPayCreditCard.A04) || this.A0I != fbPayCreditCard.A0I || this.A0J != fbPayCreditCard.A0J || this.A0K != fbPayCreditCard.A0K || !C24750yX.areEqual(this.A0C, fbPayCreditCard.A0C) || !C24750yX.areEqual(this.A0D, fbPayCreditCard.A0D) || !C24750yX.areEqual(this.A0E, fbPayCreditCard.A0E) || !C24750yX.areEqual(this.A0F, fbPayCreditCard.A0F) || !C24750yX.areEqual(this.A0G, fbPayCreditCard.A0G) || !C24750yX.areEqual(this.A01, fbPayCreditCard.A01) || !C24750yX.areEqual(this.A0H, fbPayCreditCard.A0H)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0H, C2N6.A04(this.A01, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A03, C2N6.A03(this.A00))) * 31) + AbstractC165647oU.A08(this.A02)))))))), this.A0I), this.A0J), this.A0K))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        FBPayAddress fBPayAddress = this.A00;
        if (fBPayAddress == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            fBPayAddress.writeToParcel(parcel, i);
        }
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A05);
        AbstractC93734aB.A1J(parcel, this.A02);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        AbstractC93764aE.A0o(parcel, this.A04);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeString(this.A0C);
        C18P.A10(parcel, this.A0D);
        C18P.A10(parcel, this.A0E);
        C18P.A10(parcel, this.A0F);
        C18P.A10(parcel, this.A0G);
        C18P.A0w(parcel, this.A01, i);
        String str = this.A0H;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
