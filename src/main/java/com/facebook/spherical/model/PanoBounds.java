package com.facebook.spherical.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36440HSv;
import p000X.AbstractC50865Og0;
import p000X.C44839L7x;

/* loaded from: classes10.dex */
public final class PanoBounds implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(98);
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public PanoBounds(Parcel parcel) {
        AbstractC22353AkE.A1T(this);
        this.A00 = parcel.readFloat();
        this.A01 = parcel.readFloat();
        this.A02 = parcel.readFloat();
        this.A03 = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PanoBounds) {
                PanoBounds panoBounds = (PanoBounds) obj;
                if (this.A00 != panoBounds.A00 || this.A01 != panoBounds.A01 || this.A02 != panoBounds.A02 || this.A03 != panoBounds.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A00), this.A01), this.A02), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
    }
}
