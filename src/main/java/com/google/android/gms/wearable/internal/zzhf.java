package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzhf extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(78);
    public DataHolder A00;
    public String A01;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A01, 1);
        AbstractC48712Cu.A09(parcel, this.A00, 2, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
