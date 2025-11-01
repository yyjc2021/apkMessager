package com.github.mikephil.charting.data;

import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class Entry implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(42);
    public float A00;
    public float A01;
    public Object A02;

    public Entry(int i) {
        this.A01 = 0.0f;
        this.A02 = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Entry, x: ");
        sbA0k.append(this.A00);
        sbA0k.append(" y: ");
        sbA0k.append(this.A01);
        return sbA0k.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        Object obj = this.A02;
        if (obj == null) {
            parcel.writeInt(0);
        } else {
            if (!(obj instanceof Parcelable)) {
                throw new ParcelFormatException("Cannot parcel an Entry with non-parcelable data");
            }
            parcel.writeInt(1);
            parcel.writeParcelable((Parcelable) this.A02, i);
        }
    }

    public Entry() {
        this(0);
        this.A00 = 0.0f;
    }
}
