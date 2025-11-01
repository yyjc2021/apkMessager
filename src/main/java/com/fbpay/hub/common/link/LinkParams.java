package com.fbpay.hub.common.link;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class LinkParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(25);
    public int A00;
    public int A01;
    public int A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LinkParams) {
                LinkParams linkParams = (LinkParams) obj;
                if (this.A00 != linkParams.A00 || this.A01 != linkParams.A01 || this.A02 != linkParams.A02 || !C24750yX.areEqual(this.A03, linkParams.A03) || !C24750yX.areEqual(this.A04, linkParams.A04) || this.A05 != linkParams.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A03, ((((this.A00 + 31) * 31) + this.A01) * 31) + this.A02)), this.A05);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
