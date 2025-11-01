package com.google.android.gms.internal.auth_blockstore;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zza implements IInterface {
    public final String A00;
    public final IBinder A01;

    public zza(IBinder iBinder) {
        int iA03 = C0DX.A03(-665896670);
        this.A01 = iBinder;
        this.A00 = "com.google.android.gms.auth.blockstore.internal.IBlockstoreService";
        C0DX.A09(1822895881, iA03);
    }

    public static Parcel A00() {
        int iA03 = C0DX.A03(1767862452);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        C0DX.A09(-99697092, iA03);
        return parcelObtain;
    }

    public void A01(Parcel parcel, int i) {
        int iA03 = C0DX.A03(18142375);
        Parcel parcelObtain = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(this.A01, parcel, parcelObtain, i);
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-2000266949, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(1742693937, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-354355501);
        IBinder iBinder = this.A01;
        C0DX.A09(1941155577, iA03);
        return iBinder;
    }
}
