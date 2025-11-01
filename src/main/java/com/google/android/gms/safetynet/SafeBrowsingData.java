package com.google.android.gms.safetynet;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class SafeBrowsingData extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(50);
    public String A03 = null;
    public DataHolder A02 = null;
    public ParcelFileDescriptor A01 = null;
    public long A00 = 0;
    public byte[] A04 = null;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A03, 2);
        AbstractC48712Cu.A09(parcel, this.A02, 3, i);
        AbstractC48712Cu.A09(parcel, this.A01, 4, i);
        AbstractC48712Cu.A07(parcel, 5, this.A00);
        AbstractC48712Cu.A0D(parcel, this.A04, 6);
        AbstractC48712Cu.A05(parcel, iA00);
        this.A01 = null;
    }
}
