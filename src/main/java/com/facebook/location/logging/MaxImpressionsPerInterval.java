package com.facebook.location.logging;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.HVy;

/* loaded from: classes8.dex */
public final class MaxImpressionsPerInterval implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(3);
    public int A00;
    public long A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MaxImpressionsPerInterval) {
                MaxImpressionsPerInterval maxImpressionsPerInterval = (MaxImpressionsPerInterval) obj;
                if (this.A01 != maxImpressionsPerInterval.A01 || this.A00 != maxImpressionsPerInterval.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18O.A00(this.A01) + 31) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A00);
    }
}
