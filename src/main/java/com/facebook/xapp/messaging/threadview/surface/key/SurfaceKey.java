package com.facebook.xapp.messaging.threadview.surface.key;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class SurfaceKey extends C0JW implements Parcelable {
    public final int A00;
    public static final Parcelable.Creator CREATOR = new C186168pY(34);
    public static final AtomicInteger A01 = new AtomicInteger(0);

    public SurfaceKey(int i) {
        this.A00 = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof SurfaceKey) && this.A00 == ((SurfaceKey) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
    }
}
