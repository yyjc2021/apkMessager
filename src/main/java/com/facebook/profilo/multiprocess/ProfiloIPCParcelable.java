package com.facebook.profilo.multiprocess;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C271217v;

/* loaded from: classes.dex */
public final class ProfiloIPCParcelable implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C271217v(3);
    public IBinder A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.A00);
    }
}
