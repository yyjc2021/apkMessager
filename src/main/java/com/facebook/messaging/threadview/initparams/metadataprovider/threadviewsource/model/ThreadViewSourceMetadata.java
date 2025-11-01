package com.facebook.messaging.threadview.initparams.metadataprovider.threadviewsource.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.EnumC28021Bz;

/* loaded from: classes5.dex */
public final class ThreadViewSourceMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C186178pZ(68);
    public final EnumC28021Bz A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(ThreadViewSourceMetadata.class, null);
    }

    public ThreadViewSourceMetadata(EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(enumC28021Bz, 1);
        this.A00 = enumC28021Bz;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ThreadViewSourceMetadata) && this.A00 == ((ThreadViewSourceMetadata) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00.name());
    }
}
