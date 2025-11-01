package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC93744aC;
import p000X.AbstractC94814cG;
import p000X.NRw;
import p000X.RKU;

/* loaded from: classes9.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(7);
    public RKU A00;
    public RKU A01;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return AbstractC94814cG.A01(this.A00, zzfVar.A00) && AbstractC94814cG.A01(this.A01, zzfVar.A01);
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        RKU rku = this.A00;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0D(parcel, rku == null ? null : rku.A05(), 1);
        RKU rku2 = this.A01;
        AbstractC48712Cu.A0D(parcel, rku2 != null ? rku2.A05() : null, 2);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
