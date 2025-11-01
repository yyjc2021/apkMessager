package com.google.android.gms.safetynet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class HarmfulAppsData extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(46);
    public int A00;
    public String A01;
    public byte[] A02;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A01, 2);
        AbstractC48712Cu.A0D(parcel, this.A02, 3);
        AbstractC48712Cu.A06(parcel, 4, this.A00);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
