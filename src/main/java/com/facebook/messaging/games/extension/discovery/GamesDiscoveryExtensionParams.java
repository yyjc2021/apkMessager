package com.facebook.messaging.games.extension.discovery;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public final class GamesDiscoveryExtensionParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(27);
    public final ThreadKey A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    @NeverInline
    public GamesDiscoveryExtensionParams(ThreadKey threadKey, boolean z, boolean z2, boolean z3) {
        this.A00 = threadKey;
        this.A01 = z;
        this.A03 = z2;
        this.A02 = z3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
