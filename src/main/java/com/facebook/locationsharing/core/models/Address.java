package com.facebook.locationsharing.core.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECE;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class Address implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(4);
    public Location A00;
    public String A01;
    public boolean A02;

    public Address(Location location, String str, boolean z) {
        this.A02 = z;
        C2N6.A07(str, ECE.A00(71));
        this.A01 = str;
        C2N6.A07(location, "location");
        this.A00 = location;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Address) {
                Address address = (Address) obj;
                if (this.A02 != address.A02 || !C24750yX.areEqual(this.A01, address.A01) || !C24750yX.areEqual(this.A00, address.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A01, C2N6.A05(this.A02)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
