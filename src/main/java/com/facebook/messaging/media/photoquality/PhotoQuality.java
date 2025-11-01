package com.facebook.messaging.media.photoquality;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PhotoQuality implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(96);
    public int A00;
    public int A01;

    public PhotoQuality(int i) {
        this.A01 = i;
        this.A00 = Math.min(Math.max((int) (((i - 960) * (-0.015625f)) + 85.0f), 55), 95);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
