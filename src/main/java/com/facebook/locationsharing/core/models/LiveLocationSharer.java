package com.facebook.locationsharing.core.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECE;
import p000X.ECK;
import p000X.HVy;
import p000X.TDX;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class LiveLocationSharer implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(6);
    public long A00;
    public Location A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public LiveLocationSharer(TDX tdx) {
        this.A00 = tdx.A00;
        String str = tdx.A02;
        C2N6.A07(str, ECE.A00(68));
        this.A02 = str;
        Location location = tdx.A01;
        C2N6.A07(location, "location");
        this.A01 = location;
        this.A03 = tdx.A03;
        String str2 = tdx.A04;
        C2N6.A07(str2, "userId");
        this.A04 = str2;
        String str3 = tdx.A05;
        C2N6.A07(str3, "userName");
        this.A05 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LiveLocationSharer) {
                LiveLocationSharer liveLocationSharer = (LiveLocationSharer) obj;
                if (this.A00 != liveLocationSharer.A00 || !C24750yX.areEqual(this.A02, liveLocationSharer.A02) || !C24750yX.areEqual(this.A01, liveLocationSharer.A01) || !C24750yX.areEqual(this.A03, liveLocationSharer.A03) || !C24750yX.areEqual(this.A04, liveLocationSharer.A04) || !C24750yX.areEqual(this.A05, liveLocationSharer.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A02, C18O.A00(this.A00) + 31)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A01, i);
        ECK.A1N(parcel, this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
    }
}
