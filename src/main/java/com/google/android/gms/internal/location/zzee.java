package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44813L6s;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzee extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(21);
    public final int A00;
    public final PendingIntent A01;
    public final IBinder A02;
    public final IBinder A03;
    public final String A04;

    public zzee(PendingIntent pendingIntent, IBinder iBinder, IBinder iBinder2, String str, int i) {
        this.A00 = i;
        this.A02 = iBinder;
        this.A03 = iBinder2;
        this.A01 = pendingIntent;
        this.A04 = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA02 = AbstractC44813L6s.A02(parcel, this.A00);
        AbstractC48712Cu.A03(this.A02, parcel, 2);
        AbstractC48712Cu.A03(this.A03, parcel, 3);
        AbstractC48712Cu.A09(parcel, this.A01, 4, i);
        AbstractC48712Cu.A0A(parcel, this.A04, 6);
        AbstractC48712Cu.A05(parcel, iA02);
    }
}
