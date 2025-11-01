package com.facebook.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class UserEmailAddress implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(74);
    public final int A00;
    public final String A01;

    @NeverInline
    public UserEmailAddress(Parcel parcel) {
        this.A01 = parcel.readString();
        this.A00 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
    }

    public UserEmailAddress(String str) {
        this.A01 = str.toLowerCase();
        this.A00 = 0;
    }
}
