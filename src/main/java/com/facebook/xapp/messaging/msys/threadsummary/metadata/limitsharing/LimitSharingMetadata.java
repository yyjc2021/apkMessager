package com.facebook.xapp.messaging.msys.threadsummary.metadata.limitsharing;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.InterfaceC876546f;

/* loaded from: classes2.dex */
public final class LimitSharingMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C61592qo(87);
    public final boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(LimitSharingMetadata.class, null);
    }

    public LimitSharingMetadata(boolean z) {
        this.A00 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof LimitSharingMetadata) && this.A00 == ((LimitSharingMetadata) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
