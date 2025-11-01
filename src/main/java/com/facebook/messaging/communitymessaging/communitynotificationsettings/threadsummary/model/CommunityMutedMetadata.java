package com.facebook.messaging.communitymessaging.communitynotificationsettings.threadsummary.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.InterfaceC876546f;

/* loaded from: classes2.dex */
public final class CommunityMutedMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C61592qo(16);
    public final long A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(CommunityMutedMetadata.class, null);
    }

    public CommunityMutedMetadata(long j) {
        this.A00 = j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CommunityMutedMetadata) && this.A00 == ((CommunityMutedMetadata) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
    }
}
