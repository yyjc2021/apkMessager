package com.facebook.openidconnect.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass066;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class OpenIDCredential implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(22);
    public String A01 = null;
    public Integer A00 = null;
    public String A02 = null;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        AnonymousClass066.A00(this.A00);
        parcel.writeString("GOOGLE");
        parcel.writeString(this.A02);
    }
}
