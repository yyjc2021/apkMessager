package com.facebook.xapp.messaging.aibot.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class OnThreadOpenLoadPreviewParamsMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C186168pY(6);
    public AiComposerPreviewMetadata A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(OnThreadOpenLoadPreviewParamsMetadata.class, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof OnThreadOpenLoadPreviewParamsMetadata) && C24750yX.areEqual(this.A00, ((OnThreadOpenLoadPreviewParamsMetadata) obj).A00));
    }

    public int hashCode() {
        AiComposerPreviewMetadata aiComposerPreviewMetadata = this.A00;
        if (aiComposerPreviewMetadata == null) {
            return 0;
        }
        return aiComposerPreviewMetadata.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        AiComposerPreviewMetadata aiComposerPreviewMetadata = this.A00;
        if (aiComposerPreviewMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            aiComposerPreviewMetadata.writeToParcel(parcel, i);
        }
    }
}
