package com.google.android.gms.internal.p137authapiphone;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.C0DX;
import p000X.LGJ;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(-688269044, C0DX.A03(-926332573));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA03 = C0DX.A03(-1007757403);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(2087296780, iA03);
            return true;
        }
        zzai zzaiVar = (zzai) this;
        int iA032 = C0DX.A03(-1362440069);
        boolean z = true;
        if (i == 1) {
            Status status = (Status) AbstractC44813L6s.A07(parcel, Status.CREATOR);
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw AbstractC44812L6r.A0E(iDataAvail);
            }
            int iA033 = C0DX.A03(98007863);
            LGJ.A00(status, zzaiVar.A00, null);
            C0DX.A09(-1694698140, iA033);
            C0DX.A09(-756906730, iA032);
        } else {
            C0DX.A09(1826493912, iA032);
            z = false;
        }
        C0DX.A09(-1137030019, iA03);
        return z;
    }
}
