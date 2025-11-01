package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class zzaw extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(96);
    public String A00;

    public final boolean equals(Object obj) {
        if (obj instanceof zzaw) {
            return AbstractC94814cG.A01(this.A00, ((zzaw) obj).A00);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC44811L6q.A01(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.A00;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, str, 1);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
