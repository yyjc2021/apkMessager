package com.facebookpay.expresscheckout.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C48761NRv;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AuthScreenStyle implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(5);
    public int A00 = 0;

    public AuthScreenStyle() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
    }
}
