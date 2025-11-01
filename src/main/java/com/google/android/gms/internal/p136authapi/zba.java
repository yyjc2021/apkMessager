package com.google.android.gms.internal.p136authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zba implements IInterface {
    public final IBinder A00;
    public final String A01;

    public zba(String str, IBinder iBinder) {
        int iA03 = C0DX.A03(203213487);
        this.A00 = iBinder;
        this.A01 = str;
        C0DX.A09(496381104, iA03);
    }

    public final Parcel A00() {
        int iA03 = C0DX.A03(1625149835);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.A01);
        C0DX.A09(-135530439, iA03);
        return parcelObtain;
    }

    public final void A01(Parcel parcel, int i) {
        int iA03 = C0DX.A03(-1096005477);
        Parcel parcelObtain = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-864740470, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(849984768, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(250671105);
        IBinder iBinder = this.A00;
        C0DX.A09(1592559146, iA03);
        return iBinder;
    }
}
