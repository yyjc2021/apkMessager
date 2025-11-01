package com.google.android.gms.internal.location;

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
        int iA03 = C0DX.A03(-1922308296);
        this.A00 = iBinder;
        this.A01 = str;
        C0DX.A09(2054450109, iA03);
    }

    public final Parcel A00() {
        int iA03 = C0DX.A03(1773472962);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.A01);
        C0DX.A09(390280152, iA03);
        return parcelObtain;
    }

    public final void A01(Parcel parcel, int i) {
        int iA03 = C0DX.A03(1960783331);
        Parcel parcelObtain = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(631457851, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1814970110, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(1813310896);
        IBinder iBinder = this.A00;
        C0DX.A09(-65678159, iA03);
        return iBinder;
    }
}
