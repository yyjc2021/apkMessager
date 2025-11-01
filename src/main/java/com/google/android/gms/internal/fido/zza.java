package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zza implements IInterface {
    public IBinder A00;
    public String A01;

    public final void A00(Parcel parcel, int i) {
        int iA03 = C0DX.A03(-691077886);
        Parcel parcelObtain = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-526081574, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(1844929344, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(9426838);
        IBinder iBinder = this.A00;
        C0DX.A09(-950449876, iA03);
        return iBinder;
    }
}
