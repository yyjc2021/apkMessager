package com.facebook.messaging.msys.thread.componentcreator.threadview.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class ThreadViewDisableComposerParamsMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C186178pZ(53);
    public boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(ThreadViewDisableComposerParamsMetadata.class, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ThreadViewDisableComposerParamsMetadata) && this.A00 == ((ThreadViewDisableComposerParamsMetadata) obj).A00);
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
