package com.google.android.gms.internal.vision;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zzb implements IInterface {
    public IBinder A00;
    public String A01;

    public final Parcel A00() {
        int iA03 = C0DX.A03(-2046101151);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.A01);
        C0DX.A09(-2105106140, iA03);
        return parcelObtain;
    }

    public final Parcel A01(Parcel parcel) {
        int iA03 = C0DX.A03(1649271168);
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, 1);
                parcel.recycle();
                C0DX.A09(1353686002, iA03);
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                C0DX.A09(2091642152, iA03);
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            C0DX.A09(1060249796, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(1029853520);
        IBinder iBinder = this.A00;
        C0DX.A09(1436259827, iA03);
        return iBinder;
    }
}
