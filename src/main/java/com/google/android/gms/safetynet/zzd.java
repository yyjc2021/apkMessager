package com.google.android.gms.safetynet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(47);
    public int A00;
    public long A01;
    public boolean A02;
    public HarmfulAppsData[] A03;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A07(parcel, 2, this.A01);
        AbstractC48712Cu.A0E(parcel, this.A03, 3, i);
        AbstractC48712Cu.A06(parcel, 4, this.A00);
        AbstractC48712Cu.A08(parcel, 5, this.A02);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
