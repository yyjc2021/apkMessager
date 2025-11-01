package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44813L6s;
import p000X.AbstractC48712Cu;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(71);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public String A07;
    public String A08;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA02 = AbstractC44813L6s.A02(parcel, this.A00);
        AbstractC48712Cu.A06(parcel, 2, this.A01);
        AbstractC48712Cu.A06(parcel, 3, this.A02);
        AbstractC48712Cu.A07(parcel, 4, this.A05);
        AbstractC48712Cu.A07(parcel, 5, this.A06);
        AbstractC48712Cu.A0A(parcel, this.A07, 6);
        AbstractC48712Cu.A0A(parcel, this.A08, 7);
        AbstractC48712Cu.A06(parcel, 8, this.A03);
        AbstractC48712Cu.A06(parcel, 9, this.A04);
        AbstractC48712Cu.A05(parcel, iA02);
    }
}
