package com.facebook.messaging.sharing.broadcastflow.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class BroadcastFlowConfigModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(61);
    public ImmutableList A00;
    public String A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        parcel.writeTypedArray((ThreadKey[]) immutableList.toArray(new ThreadKey[immutableList.size()]), i);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
