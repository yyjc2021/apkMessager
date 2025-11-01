package com.google.android.gms.internal.mlkit_vision_text_common;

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
        int iA03 = C0DX.A03(-1733163431);
        this.A00 = iBinder;
        this.A01 = str;
        C0DX.A09(1374478656, iA03);
    }

    public final Parcel A00() {
        int iA03 = C0DX.A03(1681264973);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.A01);
        C0DX.A09(-2125490481, iA03);
        return parcelObtain;
    }

    public final Parcel A01(Parcel parcel, int i) {
        int iA03 = C0DX.A03(1177033838);
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
                parcel.recycle();
                C0DX.A09(1969186472, iA03);
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                C0DX.A09(-1191008587, iA03);
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            C0DX.A09(886701148, iA03);
            throw th;
        }
    }

    public final void A02(Parcel parcel, int i) {
        int iA03 = C0DX.A03(-1335711506);
        Parcel parcelObtain = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(1025831553, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(1724044070, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(213297439);
        IBinder iBinder = this.A00;
        C0DX.A09(1402986701, iA03);
        return iBinder;
    }
}
