package com.google.android.gms.internal.flags;

import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.flags.impl.FlagProviderImpl;
import p000X.AbstractC44810L6p;
import p000X.C0DX;
import p000X.C18P;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-752924833, C0DX.A03(829104579));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws PackageManager.NameNotFoundException {
        boolean z;
        int booleanFlagValue;
        int iA03 = C0DX.A03(2082162106);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(-2144055115, iA03);
            return true;
        }
        FlagProviderImpl flagProviderImpl = (FlagProviderImpl) this;
        int iA032 = C0DX.A03(-1546929479);
        if (i != 1) {
            if (i == 2) {
                booleanFlagValue = flagProviderImpl.getBooleanFlagValue(parcel.readString(), C18P.A1S(parcel), parcel.readInt());
            } else if (i == 3) {
                booleanFlagValue = flagProviderImpl.getIntFlagValue(parcel.readString(), parcel.readInt(), parcel.readInt());
            } else if (i == 4) {
                long longFlagValue = flagProviderImpl.getLongFlagValue(parcel.readString(), parcel.readLong(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeLong(longFlagValue);
            } else {
                if (i != 5) {
                    C0DX.A09(-1291390846, iA032);
                    z = false;
                    C0DX.A09(-1923412358, iA03);
                    return z;
                }
                String stringFlagValue = flagProviderImpl.getStringFlagValue(parcel.readString(), parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeString(stringFlagValue);
            }
            parcel2.writeNoException();
            parcel2.writeInt(booleanFlagValue);
        } else {
            flagProviderImpl.init(IObjectWrapper.Stub.A01(parcel.readStrongBinder()));
            parcel2.writeNoException();
        }
        C0DX.A09(-1492930898, iA032);
        z = true;
        C0DX.A09(-1923412358, iA03);
        return z;
    }
}
