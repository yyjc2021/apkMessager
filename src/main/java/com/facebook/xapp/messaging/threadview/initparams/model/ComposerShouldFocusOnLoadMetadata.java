package com.facebook.xapp.messaging.threadview.initparams.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class ComposerShouldFocusOnLoadMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C186168pY(24);
    public final ComposerFocusOnLoad A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(ComposerShouldFocusOnLoadMetadata.class, null);
    }

    @NeverInline
    public ComposerShouldFocusOnLoadMetadata(ComposerFocusOnLoad composerFocusOnLoad) {
        C24750yX.A0G(composerFocusOnLoad, 1);
        this.A00 = composerFocusOnLoad;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ComposerShouldFocusOnLoadMetadata) && this.A00 == ((ComposerShouldFocusOnLoadMetadata) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerShouldFocusOnLoadMetadata(composerFocusOnLoad=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
    }
}
