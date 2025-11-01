package com.google.android.gms.internal.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.zzz;
import com.google.android.gms.common.zzj;
import com.google.android.gms.dynamic.ObjectWrapper;
import p000X.C0DX;

/* loaded from: classes3.dex */
public abstract class zzb extends Binder implements IInterface {
    public zzb(String str) {
        int iA03 = C0DX.A03(2129696633);
        attachInterface(this, str);
        C0DX.A09(871699425, iA03);
    }

    public boolean A02(Parcel parcel, Parcel parcel2, int i) {
        int iA03;
        int i2;
        if (this instanceof zzz) {
            zzz zzzVar = (zzz) this;
            iA03 = C0DX.A03(131688968);
            if (i == 1) {
                int iA032 = C0DX.A03(-1049053617);
                ObjectWrapper objectWrapper = new ObjectWrapper(((zzj) zzzVar).A03());
                C0DX.A09(694498148, iA032);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(objectWrapper.asBinder());
            } else if (i != 2) {
                i2 = 896591828;
            } else {
                int iA033 = C0DX.A03(-1059546480);
                int i3 = ((zzj) zzzVar).A00;
                C0DX.A09(-959291342, iA033);
                parcel2.writeNoException();
                parcel2.writeInt(i3);
            }
            C0DX.A09(232051545, iA03);
            return true;
        }
        iA03 = C0DX.A03(-589545027);
        i2 = 1990838751;
        C0DX.A09(i2, iA03);
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(-1755128171, C0DX.A03(-877249015));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA03 = C0DX.A03(-190635185);
        if (i <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(1174896707, iA03);
            return true;
        }
        boolean zA02 = A02(parcel, parcel2, i);
        C0DX.A09(484715494, iA03);
        return zA02;
    }
}
