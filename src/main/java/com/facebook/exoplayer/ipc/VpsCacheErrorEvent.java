package com.facebook.exoplayer.ipc;

import android.os.Parcel;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class VpsCacheErrorEvent extends VideoPlayerServiceEvent {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // com.facebook.exoplayer.ipc.VideoPlayerServiceEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
