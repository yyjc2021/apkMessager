package com.facebook.videocodec.policy;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes10.dex */
public final class VideoTranscodeProfileLevelParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(6);
    public int A00;
    public int A01;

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
