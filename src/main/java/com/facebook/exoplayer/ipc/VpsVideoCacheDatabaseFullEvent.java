package com.facebook.exoplayer.ipc;

import android.os.Parcel;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class VpsVideoCacheDatabaseFullEvent extends VideoPlayerServiceEvent {
    public String A00;

    @Override // com.facebook.exoplayer.ipc.VideoPlayerServiceEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
    }
}
