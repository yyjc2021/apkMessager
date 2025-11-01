package com.facebook.push.mqtt.ipc;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;

/* loaded from: classes11.dex */
public final class MqttPubAckCallback$Stub$Proxy implements MqttPubAckCallback {
    public IBinder A00;

    @Override // com.facebook.push.mqtt.ipc.MqttPubAckCallback
    public void C4S(int i, String str) {
        int iA03 = C0DX.A03(634089077);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.push.mqtt.ipc.MqttPubAckCallback");
            parcelObtain.writeInt(i);
            parcelObtain.writeString(str);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 2);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1621163458, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(1511198646, iA03);
            throw th;
        }
    }

    @Override // com.facebook.push.mqtt.ipc.MqttPubAckCallback
    public void CNA(int i) {
        int iA03 = C0DX.A03(1352197047);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.push.mqtt.ipc.MqttPubAckCallback");
            parcelObtain.writeInt(i);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 3);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1939138206, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1848473401, iA03);
            throw th;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(1452549602);
        IBinder iBinder = this.A00;
        C0DX.A09(-1044785833, iA03);
        return iBinder;
    }

    @Override // com.facebook.push.mqtt.ipc.MqttPubAckCallback
    public void onSuccess(int i) {
        int iA03 = C0DX.A03(-520092327);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.push.mqtt.ipc.MqttPubAckCallback");
            parcelObtain.writeInt(i);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 1);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1788834490, iA03);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-201335572, iA03);
            throw th;
        }
    }
}
