package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(28);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public zzf A04;
    public zzf A05;
    public zzf A06;
    public String A07;
    public String A08;
    public boolean A09;
    public zzr[] A0A;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0E(parcel, this.A0A, 2, i);
        AbstractC48712Cu.A09(parcel, this.A04, 3, i);
        AbstractC48712Cu.A09(parcel, this.A05, 4, i);
        AbstractC48712Cu.A09(parcel, this.A06, 5, i);
        AbstractC48712Cu.A0A(parcel, this.A07, 6);
        AbstractC48712Cu.A04(parcel, this.A00, 7);
        AbstractC48712Cu.A0A(parcel, this.A08, 8);
        AbstractC48712Cu.A06(parcel, 9, this.A01);
        AbstractC48712Cu.A08(parcel, 10, this.A09);
        AbstractC48712Cu.A06(parcel, 11, this.A02);
        AbstractC48712Cu.A06(parcel, 12, this.A03);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
