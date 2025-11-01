package com.google.android.gms.auth.blockstore;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class StoreBytesData extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(65);
    public String A00;
    public boolean A01;
    public byte[] A02;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0D(parcel, this.A02, 1);
        AbstractC48712Cu.A08(parcel, 2, this.A01);
        AbstractC48712Cu.A0A(parcel, this.A00, 3);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
