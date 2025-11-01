package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C1ZW;
import p000X.NRw;
import p000X.PMQ;
import p000X.RKU;

/* loaded from: classes9.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(14);
    public final long A00;
    public final RKU A01;
    public final RKU A02;
    public final RKU A03;

    public zzq(byte[] bArr, byte[] bArr2, byte[] bArr3, long j) {
        PMQ pmqA0f = AbstractC44814L6t.A0f(bArr);
        PMQ pmqA0f2 = AbstractC44814L6t.A0f(bArr2);
        PMQ pmqA0f3 = AbstractC44814L6t.A0f(bArr3);
        this.A00 = j;
        C1ZW.A02(pmqA0f);
        this.A01 = pmqA0f;
        C1ZW.A02(pmqA0f2);
        this.A02 = pmqA0f2;
        C1ZW.A02(pmqA0f3);
        this.A03 = pmqA0f3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.A00 == zzqVar.A00 && AbstractC94814cG.A01(this.A01, zzqVar.A01) && AbstractC94814cG.A01(this.A02, zzqVar.A02) && AbstractC94814cG.A01(this.A03, zzqVar.A03);
    }

    public final int hashCode() {
        return AbstractC44814L6t.A03(Long.valueOf(this.A00), this.A01, this.A02, this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        long j = this.A00;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A07(parcel, 1, j);
        AbstractC48712Cu.A0D(parcel, this.A01.A05(), 2);
        AbstractC48712Cu.A0D(parcel, this.A02.A05(), 3);
        AbstractC48712Cu.A0D(parcel, this.A03.A05(), 4);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
