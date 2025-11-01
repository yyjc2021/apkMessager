package com.facebook.mqtt.service.ipc;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p000X.C0DX;

/* loaded from: classes2.dex */
public final class IMqttXplatService$Stub$Proxy implements IMqttXplatService {
    public IBinder A00;

    public static int A00(IBinder iBinder, Parcel parcel, Parcel parcel2, int i) throws RemoteException {
        iBinder.transact(i, parcel, parcel2, 0);
        parcel2.readException();
        int i2 = parcel2.readInt();
        parcel2.recycle();
        parcel.recycle();
        return i2;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public boolean AHm(long j) {
        int iA03 = C0DX.A03(-713243440);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttXplatService");
            parcelObtain.writeLong(j);
            this.A00.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-159202127, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1178614628, iA03);
            throw th;
        }
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public int Ag2() {
        int iA03 = C0DX.A03(-1263948066);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttXplatService");
            int iA00 = A00(this.A00, parcelObtain, parcelObtain2, 10);
            C0DX.A09(-1613327111, iA03);
            return iA00;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(2071556154, iA03);
            throw th;
        }
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public int Cjm(IMqttPublishListener iMqttPublishListener, String str, byte[] bArr, int i) {
        int iA03 = C0DX.A03(-1317056790);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttXplatService");
            parcelObtain.writeString(str);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeInt(i);
            parcelObtain.writeStrongInterface(iMqttPublishListener);
            int iA00 = A00(this.A00, parcelObtain, parcelObtain2, 6);
            C0DX.A09(-1152024298, iA03);
            return iA00;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1872755461, iA03);
            throw th;
        }
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public int Cjn(String str, byte[] bArr, int i, long j) {
        int iA03 = C0DX.A03(1212407540);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttXplatService");
            parcelObtain.writeString(str);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeInt(i);
            parcelObtain.writeLong(j);
            int iA00 = A00(this.A00, parcelObtain, parcelObtain2, 9);
            C0DX.A09(-1890734002, iA03);
            return iA00;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(816928515, iA03);
            throw th;
        }
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public int Cjo(IMqttPublishExtListener iMqttPublishExtListener, String str, byte[] bArr, int i) {
        int iA03 = C0DX.A03(-1571247375);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttXplatService");
            parcelObtain.writeString("/t_rtc_multi");
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeInt(i);
            parcelObtain.writeStrongInterface(iMqttPublishExtListener);
            int iA00 = A00(this.A00, parcelObtain, parcelObtain2, 8);
            C0DX.A09(1398401324, iA03);
            return iA00;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-800328969, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-1990897626);
        IBinder iBinder = this.A00;
        C0DX.A09(668650228, iA03);
        return iBinder;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public boolean isConnected() {
        int iA03 = C0DX.A03(723640465);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttXplatService");
            this.A00.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-361487232, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1596640682, iA03);
            throw th;
        }
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public boolean isConnectedOrConnecting() {
        int iA03 = C0DX.A03(-841056601);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttXplatService");
            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-2017411129, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1675087998, iA03);
            throw th;
        }
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public boolean verifyAuthToken(String str) {
        int iA03 = C0DX.A03(209623644);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.mqtt.service.ipc.IMqttXplatService");
            parcelObtain.writeString(str);
            this.A00.transact(12, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(539290625, iA03);
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(850598392, iA03);
            throw th;
        }
    }
}
