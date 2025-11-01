package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC48712Cu;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(98);
    public final int A00;
    public final int A01;
    public final int A02;
    public final boolean A03;
    public final boolean A04;

    public RootTelemetryConfiguration(int i, int i2, int i3, boolean z, boolean z2) {
        this.A00 = i;
        this.A03 = z;
        this.A04 = z2;
        this.A01 = i2;
        this.A02 = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA01 = AbstractC48712Cu.A01(parcel, 20293);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        AbstractC48712Cu.A08(parcel, 2, this.A03);
        AbstractC48712Cu.A08(parcel, 3, this.A04);
        AbstractC48712Cu.A06(parcel, 4, this.A01);
        AbstractC48712Cu.A06(parcel, 5, this.A02);
        AbstractC48712Cu.A05(parcel, iA01);
    }
}
