package com.google.android.gms.internal.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zza implements IInterface {
    public final IBinder A00;
    public final String A01;

    public zza(String str, IBinder iBinder) {
        int iA03 = C0DX.A03(-916451897);
        this.A00 = iBinder;
        this.A01 = str;
        C0DX.A09(-816241654, iA03);
    }

    @NeverInline
    public final Parcel A00() {
        int iA03 = C0DX.A03(-24564629);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.A01);
        C0DX.A09(1470833525, iA03);
        return parcelObtain;
    }

    public final Parcel A01(Parcel parcel, int i) {
        int iA03 = C0DX.A03(1026128298);
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
                parcel.recycle();
                C0DX.A09(-854325858, iA03);
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                C0DX.A09(-784283495, iA03);
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            C0DX.A09(882642655, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(1190100001);
        IBinder iBinder = this.A00;
        C0DX.A09(-170944782, iA03);
        return iBinder;
    }
}
