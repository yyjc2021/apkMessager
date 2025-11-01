package com.facebook.xapp.messaging.threadview.model.imagine;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.CKZ;
import p000X.InterfaceC118405he;

/* loaded from: classes4.dex */
public final class ImagineMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C36455HTq(70);
    public final CKZ A00;

    @NeverInline
    public ImagineMetadata(CKZ ckz) {
        C24750yX.A0G(ckz, 1);
        this.A00 = ckz;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ImagineMetadata) && this.A00 == ((ImagineMetadata) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A00);
    }
}
