package com.facebook.bitmaps;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L85;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Dimension implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L85(54);
    public int A00;
    public int A01;

    public Dimension(int i, int i2) {
        this.A00 = i2;
        this.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof Dimension)) {
                Dimension dimension = (Dimension) obj;
                if (this.A01 != dimension.A01 || this.A00 != dimension.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
