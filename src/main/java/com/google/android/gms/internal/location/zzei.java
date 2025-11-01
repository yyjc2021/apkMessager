package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.zzw;
import com.google.android.gms.location.zzx;
import com.google.android.gms.location.zzz;
import p000X.AbstractC44813L6s;
import p000X.AbstractC48712Cu;
import p000X.C0DX;
import p000X.NRw;

@Deprecated
/* loaded from: classes9.dex */
public final class zzei extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(23);
    public final int A00;
    public final PendingIntent A01;
    public final zzeg A02;
    public final zzr A03;
    public final zzw A04;
    public final zzz A05;
    public final String A06;

    public zzei(PendingIntent pendingIntent, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, zzeg zzegVar, String str, int i) {
        zzz zzxVar;
        zzw zzuVar;
        this.A00 = i;
        this.A02 = zzegVar;
        zzr zzpVar = null;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            if (iInterfaceQueryLocalInterface instanceof zzz) {
                zzxVar = (zzz) iInterfaceQueryLocalInterface;
            } else {
                zzxVar = new zzx("com.google.android.gms.location.ILocationListener", iBinder);
                C0DX.A09(-1571845460, C0DX.A03(-238852163));
            }
        } else {
            zzxVar = null;
        }
        this.A05 = zzxVar;
        this.A01 = pendingIntent;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            if (iInterfaceQueryLocalInterface2 instanceof zzw) {
                zzuVar = (zzw) iInterfaceQueryLocalInterface2;
            } else {
                zzuVar = new com.google.android.gms.location.zzu("com.google.android.gms.location.ILocationCallback", iBinder2);
                C0DX.A09(-2022098924, C0DX.A03(1860178415));
            }
        } else {
            zzuVar = null;
        }
        this.A04 = zzuVar;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            if (iInterfaceQueryLocalInterface3 instanceof zzr) {
                zzpVar = (zzr) iInterfaceQueryLocalInterface3;
            } else {
                zzpVar = new zzp("com.google.android.gms.location.internal.IFusedLocationProviderCallback", iBinder3);
                C0DX.A09(-1444146335, C0DX.A03(1022992331));
            }
        }
        this.A03 = zzpVar;
        this.A06 = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA02 = AbstractC44813L6s.A02(parcel, this.A00);
        AbstractC48712Cu.A09(parcel, this.A02, 2, i);
        zzz zzzVar = this.A05;
        AbstractC48712Cu.A03(zzzVar == null ? null : zzzVar.asBinder(), parcel, 3);
        AbstractC48712Cu.A09(parcel, this.A01, 4, i);
        zzw zzwVar = this.A04;
        AbstractC48712Cu.A03(zzwVar == null ? null : zzwVar.asBinder(), parcel, 5);
        zzr zzrVar = this.A03;
        AbstractC48712Cu.A03(zzrVar != null ? zzrVar.asBinder() : null, parcel, 6);
        AbstractC48712Cu.A0A(parcel, this.A06, 8);
        AbstractC48712Cu.A05(parcel, iA02);
    }
}
