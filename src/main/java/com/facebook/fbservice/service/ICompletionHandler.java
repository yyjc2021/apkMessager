package com.facebook.fbservice.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p000X.C0DX;

/* loaded from: classes3.dex */
public interface ICompletionHandler extends IInterface {

    public abstract class Stub extends Binder implements ICompletionHandler {

        public final class Proxy implements ICompletionHandler {
            public IBinder A00;

            @Override // com.facebook.fbservice.service.ICompletionHandler
            public void CIW(OperationResult operationResult) {
                int iA03 = C0DX.A03(-1150804591);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.fbservice.service.ICompletionHandler");
                    if (operationResult != null) {
                        parcelObtain.writeInt(1);
                        operationResult.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.A00.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1182857541, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1369832899, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.fbservice.service.ICompletionHandler
            public void CIY(OperationResult operationResult) {
                int iA03 = C0DX.A03(1969291029);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.fbservice.service.ICompletionHandler");
                    if (operationResult != null) {
                        parcelObtain.writeInt(1);
                        operationResult.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.A00.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1653227013, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-197486710, iA03);
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                int iA03 = C0DX.A03(942509027);
                IBinder iBinder = this.A00;
                C0DX.A09(1525615751, iA03);
                return iBinder;
            }
        }

        public Stub() {
            int iA03 = C0DX.A03(1275859781);
            attachInterface(this, "com.facebook.fbservice.service.ICompletionHandler");
            C0DX.A09(83655131, iA03);
        }

        public static ICompletionHandler A00(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.fbservice.service.ICompletionHandler");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICompletionHandler)) {
                return (ICompletionHandler) iInterfaceQueryLocalInterface;
            }
            Proxy proxy = new Proxy();
            int iA03 = C0DX.A03(1942643731);
            proxy.A00 = iBinder;
            C0DX.A09(422116867, iA03);
            return proxy;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(-1077249399, C0DX.A03(-101075406));
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            int i3;
            int iA03 = C0DX.A03(-1076387320);
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.fbservice.service.ICompletionHandler");
                    if (i == 1) {
                        CIY((OperationResult) (parcel.readInt() != 0 ? OperationResult.CREATOR.createFromParcel(parcel) : null));
                    } else if (i == 2) {
                        CIW((OperationResult) (parcel.readInt() != 0 ? OperationResult.CREATOR.createFromParcel(parcel) : null));
                    }
                    parcel2.writeNoException();
                    i3 = -245909772;
                    C0DX.A09(i3, iA03);
                    return true;
                }
                if (i == 1598968902) {
                    parcel2.writeString("com.facebook.fbservice.service.ICompletionHandler");
                    i3 = 489942589;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(325341519, iA03);
            return zOnTransact;
        }
    }

    void CIW(OperationResult operationResult);

    void CIY(OperationResult operationResult);
}
