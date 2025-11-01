package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MarketplaceThreadUserData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(42);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    public MarketplaceThreadUserData(String str, String str2, String str3, String str4, float f, int i, int i2, int i3, long j, boolean z, boolean z2) {
        this.A09 = z;
        this.A0A = z2;
        this.A01 = i;
        this.A05 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A00 = f;
        this.A02 = i2;
        this.A03 = i3;
        this.A08 = str4;
        this.A04 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MarketplaceThreadUserData) {
                MarketplaceThreadUserData marketplaceThreadUserData = (MarketplaceThreadUserData) obj;
                if (this.A09 != marketplaceThreadUserData.A09 || this.A0A != marketplaceThreadUserData.A0A || this.A01 != marketplaceThreadUserData.A01 || !C24750yX.areEqual(this.A05, marketplaceThreadUserData.A05) || !C24750yX.areEqual(this.A06, marketplaceThreadUserData.A06) || !C24750yX.areEqual(this.A07, marketplaceThreadUserData.A07) || this.A00 != marketplaceThreadUserData.A00 || this.A02 != marketplaceThreadUserData.A02 || this.A03 != marketplaceThreadUserData.A03 || !C24750yX.areEqual(this.A08, marketplaceThreadUserData.A08) || this.A04 != marketplaceThreadUserData.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A08, (((((C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, (C2N6.A02(C2N6.A05(this.A09), this.A0A) * 31) + this.A01))) * 31) + Float.floatToIntBits(this.A00)) * 31) + this.A02) * 31) + this.A03), this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        C18P.A10(parcel, this.A08);
        parcel.writeLong(this.A04);
    }
}
