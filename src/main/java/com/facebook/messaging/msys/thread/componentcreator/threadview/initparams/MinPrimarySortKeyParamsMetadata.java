package com.facebook.messaging.msys.thread.componentcreator.threadview.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MinPrimarySortKeyParamsMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C186178pZ(50);
    public Long A00 = null;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(MinPrimarySortKeyParamsMetadata.class, null);
    }

    public MinPrimarySortKeyParamsMetadata() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MinPrimarySortKeyParamsMetadata) && C24750yX.areEqual(this.A00, ((MinPrimarySortKeyParamsMetadata) obj).A00));
    }

    public int hashCode() {
        Long l = this.A00;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Long l = this.A00;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
