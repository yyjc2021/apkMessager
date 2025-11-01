package com.meta.foa.cds;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes9.dex */
public final class CdsOpenScreenConfig$BottomSheetMargins implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C42123Jvq(18);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public CdsOpenScreenConfig$BottomSheetMargins(int i, int i2, int i3, int i4) {
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
    }
}
