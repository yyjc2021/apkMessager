package com.facebook.ipc.freddie.messenger.logging;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C54143QqF;

/* loaded from: classes10.dex */
public final class MibAttributionLoggerParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(55);
    public long A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MibAttributionLoggerParams) {
                MibAttributionLoggerParams mibAttributionLoggerParams = (MibAttributionLoggerParams) obj;
                if (this.A00 != mibAttributionLoggerParams.A00 || !C24750yX.areEqual(this.A02, mibAttributionLoggerParams.A02) || this.A08 != mibAttributionLoggerParams.A08 || !C24750yX.areEqual(this.A03, mibAttributionLoggerParams.A03) || !C24750yX.areEqual(this.A04, mibAttributionLoggerParams.A04) || this.A01 != mibAttributionLoggerParams.A01 || !C24750yX.areEqual(this.A05, mibAttributionLoggerParams.A05) || !C24750yX.areEqual(this.A06, mibAttributionLoggerParams.A06) || !C24750yX.areEqual(this.A07, mibAttributionLoggerParams.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A01(C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C18O.A00(this.A00) + 31), this.A08))), this.A01))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A05);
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
