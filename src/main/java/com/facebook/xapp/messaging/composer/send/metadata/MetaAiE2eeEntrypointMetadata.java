package com.facebook.xapp.messaging.composer.send.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC118405he;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MetaAiE2eeEntrypointMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(39);
    public String A00;

    @NeverInline
    public MetaAiE2eeEntrypointMetadata(String str) {
        this.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MetaAiE2eeEntrypointMetadata) && C24750yX.areEqual(this.A00, ((MetaAiE2eeEntrypointMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
