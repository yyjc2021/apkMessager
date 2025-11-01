package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zza implements IInterface {
    public final IBinder A00;
    public final String A01;

    public zza(String str, IBinder iBinder) {
        int iA03 = C0DX.A03(843359090);
        this.A00 = iBinder;
        this.A01 = str;
        C0DX.A09(-215572543, iA03);
    }

    public final Parcel A00() {
        int iA03 = C0DX.A03(-817965754);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.A01);
        C0DX.A09(-2014512701, iA03);
        return parcelObtain;
    }

    public final Parcel A01(Parcel parcel, int i) {
        int iA03 = C0DX.A03(1888362964);
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
                parcel.recycle();
                C0DX.A09(665393575, iA03);
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                C0DX.A09(-1502654559, iA03);
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            C0DX.A09(503531119, iA03);
            throw th;
        }
    }

    public final void A02(Parcel parcel, int i) {
        int iA03 = C0DX.A03(986014495);
        Parcel parcelObtain = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1763914463, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(693487009, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(749514481);
        IBinder iBinder = this.A00;
        C0DX.A09(-497050468, iA03);
        return iBinder;
    }
}
