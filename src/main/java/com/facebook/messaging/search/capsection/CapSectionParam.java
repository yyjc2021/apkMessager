package com.facebook.messaging.search.capsection;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class CapSectionParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(69);
    public int A00;
    public int A01;
    public int A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CapSectionParam) {
                CapSectionParam capSectionParam = (CapSectionParam) obj;
                if (this.A00 != capSectionParam.A00 || this.A01 != capSectionParam.A01 || !C24750yX.areEqual(this.A03, capSectionParam.A03) || !C24750yX.areEqual(this.A04, capSectionParam.A04) || !C24750yX.areEqual(this.A05, capSectionParam.A05) || this.A07 != capSectionParam.A07 || this.A08 != capSectionParam.A08 || this.A09 != capSectionParam.A09 || this.A0A != capSectionParam.A0A || this.A02 != capSectionParam.A02 || !C24750yX.areEqual(this.A06, capSectionParam.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, ((this.A00 + 31) * 31) + this.A01))), this.A07), this.A08), this.A09), this.A0A) * 31) + this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A06);
    }
}
