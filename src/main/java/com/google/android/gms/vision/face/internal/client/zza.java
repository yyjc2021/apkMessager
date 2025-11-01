package com.google.android.gms.vision.face.internal.client;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(68);
    public int A00;
    public PointF[] A01;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0E(parcel, this.A01, 2, i);
        AbstractC48712Cu.A06(parcel, 3, this.A00);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
