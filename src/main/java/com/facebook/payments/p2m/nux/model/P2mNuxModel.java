package com.facebook.payments.p2m.nux.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class P2mNuxModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48759NRt(30);
    public int A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public P2mNuxModel(ImmutableList immutableList, String str, String str2, String str3, String str4, int i) {
        C2N6.A07(str, "nuxSubtitle");
        this.A02 = str;
        C2N6.A07(str2, "nuxTitle");
        this.A03 = str2;
        this.A00 = i;
        C2N6.A07(str3, "primaryCtaTitle");
        this.A04 = str3;
        C2N6.A07(str4, "secondaryCtaTitle");
        this.A05 = str4;
        C2N6.A07(immutableList, "valueProps");
        this.A01 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2mNuxModel) {
                P2mNuxModel p2mNuxModel = (P2mNuxModel) obj;
                if (!C24750yX.areEqual(this.A02, p2mNuxModel.A02) || !C24750yX.areEqual(this.A03, p2mNuxModel.A03) || this.A00 != p2mNuxModel.A00 || !C24750yX.areEqual(this.A04, p2mNuxModel.A04) || !C24750yX.areEqual(this.A05, p2mNuxModel.A05) || !C24750yX.areEqual(this.A01, p2mNuxModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A04, (C2N6.A04(this.A03, C2N6.A03(this.A02)) * 31) + this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((P2mNuxValuePropModel) c4ggA0a.next(), i);
        }
    }
}
