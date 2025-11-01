package com.facebook.xapp.messaging.composer.activation.otms.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.activation.otms.model.OTMSContextualEntrypoint;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class OTMSInitMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C186168pY(11);
    public OTMSContextualEntrypoint A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(OTMSInitMetadata.class, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof OTMSInitMetadata) && C24750yX.areEqual(this.A00, ((OTMSInitMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
