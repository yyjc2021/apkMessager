package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(36);
    public float A00;
    public zzf A01;
    public zzf A02;
    public String A03;
    public String A04;
    public boolean A05;
    public zzn[] A06;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0E(parcel, this.A06, 2, i);
        AbstractC48712Cu.A09(parcel, this.A01, 3, i);
        AbstractC48712Cu.A09(parcel, this.A02, 4, i);
        AbstractC48712Cu.A0A(parcel, this.A03, 5);
        AbstractC48712Cu.A04(parcel, this.A00, 6);
        AbstractC48712Cu.A0A(parcel, this.A04, 7);
        AbstractC48712Cu.A08(parcel, 8, this.A05);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
