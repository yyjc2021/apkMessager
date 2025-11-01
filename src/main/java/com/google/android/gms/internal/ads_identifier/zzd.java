package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes4.dex */
public final class zzd implements IInterface, zzf {
    public final IBinder A00;

    public zzd(IBinder iBinder) {
        int iA03 = C0DX.A03(-1565293878);
        this.A00 = iBinder;
        C0DX.A09(-1848817682, iA03);
        C0DX.A09(-1449184011, C0DX.A03(-1544488696));
    }

    public final Parcel A00(Parcel parcel, int i) {
        int iA03 = C0DX.A03(2102033031);
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.A00.transact(i, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                C0DX.A09(-906958912, iA03);
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                C0DX.A09(-306282863, iA03);
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            C0DX.A09(1317996416, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(-1432473586);
        IBinder iBinder = this.A00;
        C0DX.A09(-1748524563, iA03);
        return iBinder;
    }
}
