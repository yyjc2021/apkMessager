package com.facebook.xapp.messaging.aibot.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass289;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class SkipInlineNuxMetadata implements ThreadInitParamsMetadata {
    public static final SkipInlineNuxMetadata A00 = new SkipInlineNuxMetadata();
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(SkipInlineNuxMetadata.class, null);
        CREATOR = new C36455HTq(31);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }
}
