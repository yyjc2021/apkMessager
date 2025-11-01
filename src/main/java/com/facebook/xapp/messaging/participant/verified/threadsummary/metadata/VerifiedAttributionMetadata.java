package com.facebook.xapp.messaging.participant.verified.threadsummary.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AnonymousClass289;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.InterfaceC876546f;

/* loaded from: classes2.dex */
public final class VerifiedAttributionMetadata implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A00;
    public static final VerifiedAttributionMetadata A01 = new VerifiedAttributionMetadata();
    public static final Parcelable.Creator CREATOR;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A00 = new AnonymousClass289(VerifiedAttributionMetadata.class, null);
        CREATOR = new C61592qo(92);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(1);
    }
}
