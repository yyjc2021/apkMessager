package com.facebook.wearable.applinks;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p000X.AnonymousClass002;
import p000X.C0DX;

/* loaded from: classes10.dex */
public interface IAppLinkLinkInfoResponseCallback extends IInterface {

    public abstract class Stub extends Binder implements IAppLinkLinkInfoResponseCallback {
        public Stub() {
            int iA03 = C0DX.A03(1638577685);
            attachInterface(this, "com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback");
            C0DX.A09(-819373753, iA03);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(137368293, C0DX.A03(1419547968));
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            int i3;
            int iA03 = C0DX.A03(-951201954);
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback");
                    if (i == 2) {
                        CQM((AppLinkLinkInfoResponse) AnonymousClass002.A07(parcel, AppLinkLinkInfoResponse.CREATOR));
                    } else if (i == 3) {
                        C3C(parcel.readInt(), parcel.readString());
                    }
                    i3 = -404517387;
                    C0DX.A09(i3, iA03);
                    return true;
                }
                if (i == 1598968902) {
                    parcel2.writeString("com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback");
                    i3 = -1759827056;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(-2010843487, iA03);
            return zOnTransact;
        }
    }

    void C3C(int i, String str);

    void CQM(AppLinkLinkInfoResponse appLinkLinkInfoResponse);
}
