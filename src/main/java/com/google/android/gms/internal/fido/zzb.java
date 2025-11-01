package com.google.android.gms.internal.fido;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(670219340, C0DX.A03(1617277324));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA03 = C0DX.A03(319829779);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(2061915392, iA03);
            return true;
        }
        zzq zzqVar = (zzq) this;
        int iA032 = C0DX.A03(-381567941);
        boolean z = true;
        if (i == 1) {
            Status status = (Status) AbstractC44813L6s.A07(parcel, Status.CREATOR);
            PendingIntent pendingIntent = (PendingIntent) AbstractC44813L6s.A07(parcel, PendingIntent.CREATOR);
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw AbstractC44812L6r.A0E(iDataAvail);
            }
            zzqVar.DNr(pendingIntent, status);
            C0DX.A09(-1407774653, iA032);
        } else {
            C0DX.A09(1429328687, iA032);
            z = false;
        }
        C0DX.A09(2060134006, iA03);
        return z;
    }
}
