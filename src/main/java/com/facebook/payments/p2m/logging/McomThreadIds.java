package com.facebook.payments.p2m.logging;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36434HSp;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class McomThreadIds implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(29);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public McomThreadIds(String str, String str2, String str3, int i, String str4, String str5, String str6) {
        this.A01 = str;
        this.A00 = i;
        C2N6.A07(str2, AbstractC36434HSp.A00(114));
        this.A02 = str2;
        C2N6.A07(str3, AbstractC36434HSp.A00(344));
        this.A03 = str3;
        C2N6.A07(str4, AbstractC22351AkC.A00(165));
        this.A04 = str4;
        this.A05 = str5;
        C2N6.A07(str6, "sessionId");
        this.A06 = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof McomThreadIds) {
                McomThreadIds mcomThreadIds = (McomThreadIds) obj;
                if (!C24750yX.areEqual(this.A01, mcomThreadIds.A01) || this.A00 != mcomThreadIds.A00 || !C24750yX.areEqual(this.A02, mcomThreadIds.A02) || !C24750yX.areEqual(this.A03, mcomThreadIds.A03) || !C24750yX.areEqual(this.A04, mcomThreadIds.A04) || !C24750yX.areEqual(this.A05, mcomThreadIds.A05) || !C24750yX.areEqual(this.A06, mcomThreadIds.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
    }
}
