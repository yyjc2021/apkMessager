package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(27);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 2, this.A01);
        AbstractC48712Cu.A06(parcel, 3, this.A02);
        AbstractC48712Cu.A06(parcel, 4, this.A03);
        AbstractC48712Cu.A06(parcel, 5, this.A04);
        AbstractC48712Cu.A04(parcel, this.A00, 6);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
