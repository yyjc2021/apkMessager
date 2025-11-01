package com.facebook.base.activity.parcel;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C271017t;

/* loaded from: classes.dex */
public final class OpaqueParcelable implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C271017t(6);
    public final byte[] A00;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        byte[] bArr = this.A00;
        parcel.writeInt(bArr.length);
        parcel.writeByteArray(bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OpaqueParcelable(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        C24750yX.A0C(parcelObtain);
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            this.A00 = parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public OpaqueParcelable(Parcel parcel) {
        byte[] bArr = new byte[parcel.readInt()];
        this.A00 = bArr;
        parcel.readByteArray(bArr);
    }
}
