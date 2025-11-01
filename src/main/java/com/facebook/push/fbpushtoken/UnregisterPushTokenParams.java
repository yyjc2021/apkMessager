package com.facebook.push.fbpushtoken;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C06D;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class UnregisterPushTokenParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(22);
    public String A00;

    public UnregisterPushTokenParams(Parcel parcel) {
        String string = parcel.readString();
        C06D.A02(string);
        this.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
