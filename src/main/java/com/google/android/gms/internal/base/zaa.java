package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zaa implements IInterface {
    public final IBinder A00;
    public final String A01;

    public zaa(String str, IBinder iBinder) {
        int iA03 = C0DX.A03(-1643773090);
        this.A00 = iBinder;
        this.A01 = str;
        C0DX.A09(-1832426573, iA03);
    }

    public final Parcel A00() {
        int iA03 = C0DX.A03(209746410);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.A01);
        C0DX.A09(1497862639, iA03);
        return parcelObtain;
    }

    public final void A01(Parcel parcel) {
        int iA03 = C0DX.A03(-1122337457);
        try {
            AbstractC44811L6q.A0v(this.A00, parcel);
            parcel.recycle();
            C0DX.A09(1863232442, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            C0DX.A09(-1980423653, iA03);
            throw th;
        }
    }

    public final void A02(Parcel parcel, int i) {
        int iA03 = C0DX.A03(-1691246703);
        Parcel parcelObtain = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1601516113, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-353042594, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(-1832304334);
        IBinder iBinder = this.A00;
        C0DX.A09(-176232273, iA03);
        return iBinder;
    }
}
