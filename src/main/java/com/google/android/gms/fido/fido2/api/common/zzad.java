package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class zzad extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(82);
    public boolean A00;

    public final boolean equals(Object obj) {
        return (obj instanceof zzad) && this.A00 == ((zzad) obj).A00;
    }

    public final int hashCode() {
        return AbstractC44811L6q.A01(Boolean.valueOf(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        boolean z = this.A00;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A08(parcel, 1, z);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
