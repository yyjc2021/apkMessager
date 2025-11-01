package com.facebook.messaging.search.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class MessageSearchMatchRangesModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(72);
    public int A00;
    public int A01;

    @NeverInline
    public MessageSearchMatchRangesModel(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
