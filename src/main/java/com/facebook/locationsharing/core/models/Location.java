package com.facebook.locationsharing.core.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C18O;
import p000X.C2N6;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class Location implements Parcelable {
    public static volatile Integer A07;
    public static final Parcelable.Creator CREATOR = HVy.A00(7);
    public double A00;
    public double A01;
    public int A02;
    public long A04;
    public Set A06;
    public int A03 = Integer.MIN_VALUE;
    public Integer A05 = null;

    public Location(Set set, double d, double d2, int i, long j) {
        this.A02 = i;
        this.A00 = d;
        this.A01 = d2;
        this.A04 = j;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Integer A00() {
        if (this.A06.contains("status")) {
            return this.A05;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C0RG.A00;
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Location) {
                Location location = (Location) obj;
                if (this.A02 != location.A02 || this.A03 != location.A03 || this.A00 != location.A00 || this.A01 != location.A01 || A00() != location.A00() || this.A04 != location.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01((C2N6.A00(this.A01, C2N6.A00(this.A00, ((this.A02 + 31) * 31) + this.A03)) * 31) + AbstractC165647oU.A09(A00()), this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A05));
        parcel.writeLong(this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
