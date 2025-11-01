package com.facebook.messaging.msys.thread.componentcreator.threadview.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes6.dex */
public final class ThreadViewDisableProfileImgParamsMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new EIV(25);
    public boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(ThreadViewDisableProfileImgParamsMetadata.class, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ThreadViewDisableProfileImgParamsMetadata) && this.A00 == ((ThreadViewDisableProfileImgParamsMetadata) obj).A00);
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
