package com.facebook.pages.bizapp.config.model.additional;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93764aE;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class BizAppAdditionalConfigNode implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(37);
    public long A00;
    public long A01;
    public Boolean A02;
    public String A03;
    public String A04;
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
    public boolean A0F;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BizAppAdditionalConfigNode) {
                BizAppAdditionalConfigNode bizAppAdditionalConfigNode = (BizAppAdditionalConfigNode) obj;
                if (!C24750yX.areEqual(this.A03, bizAppAdditionalConfigNode.A03) || !C24750yX.areEqual(this.A04, bizAppAdditionalConfigNode.A04) || !C24750yX.areEqual(this.A05, bizAppAdditionalConfigNode.A05) || !C24750yX.areEqual(this.A02, bizAppAdditionalConfigNode.A02) || !C24750yX.areEqual(this.A06, bizAppAdditionalConfigNode.A06) || !C24750yX.areEqual(this.A07, bizAppAdditionalConfigNode.A07) || !C24750yX.areEqual(this.A08, bizAppAdditionalConfigNode.A08) || this.A00 != bizAppAdditionalConfigNode.A00 || !C24750yX.areEqual(this.A09, bizAppAdditionalConfigNode.A09) || !C24750yX.areEqual(this.A0A, bizAppAdditionalConfigNode.A0A) || !C24750yX.areEqual(this.A0B, bizAppAdditionalConfigNode.A0B) || !C24750yX.areEqual(this.A0C, bizAppAdditionalConfigNode.A0C) || !C24750yX.areEqual(this.A0D, bizAppAdditionalConfigNode.A0D) || this.A01 != bizAppAdditionalConfigNode.A01 || !C24750yX.areEqual(this.A0E, bizAppAdditionalConfigNode.A0E) || this.A0F != bizAppAdditionalConfigNode.A0F) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A0E, C2N6.A01(C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A01(C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A02, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A03(this.A03))))))), this.A00)))))), this.A01)), this.A0F);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        AbstractC93764aE.A0o(parcel, this.A02);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        parcel.writeLong(this.A00);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        parcel.writeLong(this.A01);
        C18P.A10(parcel, this.A0E);
        parcel.writeInt(this.A0F ? 1 : 0);
    }
}
