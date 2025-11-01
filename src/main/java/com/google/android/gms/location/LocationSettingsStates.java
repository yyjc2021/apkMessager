package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(44);
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A08(parcel, 1, this.A00);
        AbstractC48712Cu.A08(parcel, 2, this.A01);
        AbstractC48712Cu.A08(parcel, 3, this.A02);
        AbstractC48712Cu.A08(parcel, 4, this.A03);
        AbstractC48712Cu.A08(parcel, 5, this.A04);
        AbstractC48712Cu.A08(parcel, 6, this.A05);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
