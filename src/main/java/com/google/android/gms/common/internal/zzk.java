package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC48712Cu;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(99);
    public int A00;
    public Bundle A01;
    public ConnectionTelemetryConfiguration A02;
    public Feature[] A03;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA01 = AbstractC48712Cu.A01(parcel, 20293);
        AbstractC48712Cu.A02(this.A01, parcel, 1);
        AbstractC48712Cu.A0E(parcel, this.A03, 2, i);
        AbstractC48712Cu.A06(parcel, 3, this.A00);
        AbstractC48712Cu.A09(parcel, this.A02, 4, i);
        AbstractC48712Cu.A05(parcel, iA01);
    }
}
