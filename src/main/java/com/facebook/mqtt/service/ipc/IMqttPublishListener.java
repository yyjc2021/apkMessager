package com.facebook.mqtt.service.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p000X.C0DX;
import p000X.C18P;

/* loaded from: classes8.dex */
public interface IMqttPublishListener extends IInterface {

    public abstract class Stub extends Binder implements IMqttPublishListener {

        public final class Proxy implements IMqttPublishListener {
            public IBinder A00;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                int iA03 = C0DX.A03(-2045656236);
                IBinder iBinder = this.A00;
                C0DX.A09(-1136486335, iA03);
                return iBinder;
            }

            @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
            public void onFailure(int i, int i2) {
                int iA03 = C0DX.A03(832597463);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttPublishListener");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.A00.transact(2, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(1193649070, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(1987710904, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
            public void onSuccess(int i) {
                int iA03 = C0DX.A03(1125519222);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttPublishListener");
                    parcelObtain.writeInt(i);
                    this.A00.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(-537665931, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(-1449871879, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
            public void onTimeout(int i, boolean z) {
                int iA03 = C0DX.A03(-1247145901);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttPublishListener");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.A00.transact(3, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(-547534307, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(468553876, iA03);
                    throw th;
                }
            }
        }

        public Stub() {
            int iA03 = C0DX.A03(-1205729476);
            attachInterface(this, "com.facebook.mqtt.service.ipc.IMqttPublishListener");
            C0DX.A09(-311503748, iA03);
        }

        public static IMqttPublishListener A00(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.mqtt.service.ipc.IMqttPublishListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMqttPublishListener)) {
                return (IMqttPublishListener) iInterfaceQueryLocalInterface;
            }
            Proxy proxy = new Proxy();
            int iA03 = C0DX.A03(1507773689);
            proxy.A00 = iBinder;
            C0DX.A09(128547923, iA03);
            return proxy;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(-298053451, C0DX.A03(-1144845547));
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            int i3;
            int iA03 = C0DX.A03(1688132230);
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.mqtt.service.ipc.IMqttPublishListener");
                    if (i == 1) {
                        onSuccess(parcel.readInt());
                    } else if (i == 2) {
                        onFailure(parcel.readInt(), parcel.readInt());
                    } else if (i == 3) {
                        onTimeout(parcel.readInt(), C18P.A1S(parcel));
                    }
                    i3 = -1071733845;
                    C0DX.A09(i3, iA03);
                    return true;
                }
                if (i == 1598968902) {
                    parcel2.writeString("com.facebook.mqtt.service.ipc.IMqttPublishListener");
                    i3 = -563590523;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(-1515908421, iA03);
            return zOnTransact;
        }
    }

    void onFailure(int i, int i2);

    void onSuccess(int i);

    void onTimeout(int i, boolean z);
}
