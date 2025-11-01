package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.C0DX;

/* loaded from: classes11.dex */
public final class zzbm implements IInterface, zzbo {
    public IBinder A00;

    public final void A00(Parcel parcel, int i) {
        int iA03 = C0DX.A03(1763831065);
        try {
            this.A00.transact(i, parcel, null, 1);
            parcel.recycle();
            C0DX.A09(-124666491, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            C0DX.A09(-929959655, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(210492270);
        IBinder iBinder = this.A00;
        C0DX.A09(25356761, iA03);
        return iBinder;
    }
}
