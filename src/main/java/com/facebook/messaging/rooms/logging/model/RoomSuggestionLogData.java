package com.facebook.messaging.rooms.logging.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0CV;
import p000X.C24750yX;
import p000X.EGL;
import p000X.InterfaceC88884Cl;

/* loaded from: classes7.dex */
public final class RoomSuggestionLogData implements Parcelable, InterfaceC88884Cl {
    public static final Parcelable.Creator CREATOR = EGL.A00(50);
    public int A00;
    public int A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // p000X.InterfaceC88884Cl
    public long Auf() {
        return C0CV.A00(Long.valueOf(this.A02), this.A05);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
    }
}
