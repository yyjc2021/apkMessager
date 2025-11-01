package com.facebook.payments.p2m.nux.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.EnumC34131dQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class P2mNuxValuePropModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48759NRt(31);
    public int A00;
    public EnumC34131dQ A01;
    public String A02;
    public String A03;

    public P2mNuxValuePropModel(EnumC34131dQ enumC34131dQ, String str, String str2, int i) {
        this.A00 = i;
        this.A01 = enumC34131dQ;
        C2N6.A07(str, "subTitle");
        this.A02 = str;
        C2N6.A07(str2, "title");
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2mNuxValuePropModel) {
                P2mNuxValuePropModel p2mNuxValuePropModel = (P2mNuxValuePropModel) obj;
                if (this.A00 != p2mNuxValuePropModel.A00 || this.A01 != p2mNuxValuePropModel.A01 || !C24750yX.areEqual(this.A02, p2mNuxValuePropModel.A02) || !C24750yX.areEqual(this.A03, p2mNuxValuePropModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, ((this.A00 + 31) * 31) + AbstractC165647oU.A08(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01.ordinal());
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
