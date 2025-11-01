package com.facebook.messaging.communitymessaging.takedown.threadsummary.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.EnumC50842Md;
import p000X.InterfaceC876546f;

/* loaded from: classes2.dex */
public final class CommunityTakeDownMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A03;
    public static final Parcelable.Creator CREATOR = new C61592qo(20);
    public final boolean A00;
    public final boolean A01;
    public final EnumC50842Md A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(CommunityTakeDownMetadata.class, null);
    }

    @NeverInline
    public CommunityTakeDownMetadata(EnumC50842Md enumC50842Md) {
        C24750yX.A0G(enumC50842Md, 1);
        this.A02 = enumC50842Md;
        this.A01 = C18O.A1W(enumC50842Md, EnumC50842Md.A05);
        this.A00 = C18O.A1W(enumC50842Md, EnumC50842Md.A03);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CommunityTakeDownMetadata) && this.A02 == ((CommunityTakeDownMetadata) obj).A02);
    }

    public int hashCode() {
        return this.A02.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A02);
    }
}
