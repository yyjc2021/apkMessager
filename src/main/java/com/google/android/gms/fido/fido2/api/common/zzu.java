package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C18N;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(16);

    public final boolean equals(Object obj) {
        return obj instanceof zzu;
    }

    public final int hashCode() {
        return AbstractC44811L6q.A01(C18N.A0g());
    }

    public final String toString() {
        return "DevicePublicKeyExtension{devicePublicKey=false}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A08(parcel, 1, false);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
