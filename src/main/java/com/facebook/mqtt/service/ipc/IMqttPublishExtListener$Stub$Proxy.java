package com.facebook.mqtt.service.ipc;

import android.os.IBinder;
import android.os.Parcel;
import p000X.AbstractC165597oP;
import p000X.C0DX;

/* loaded from: classes2.dex */
public final class IMqttPublishExtListener$Stub$Proxy implements IMqttPublishExtListener {
    public IBinder A00;

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int iA03 = C0DX.A03(-27513317);
        IBinder iBinder = this.A00;
        C0DX.A09(-589718877, iA03);
        return iBinder;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttPublishExtListener
    public void onPublishAttempt(int i, int i2, int i3, int i4, int i5) {
        int iA03 = C0DX.A03(1793320867);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AbstractC165597oP.A00(95));
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            parcelObtain.writeInt(i4);
            parcelObtain.writeInt(i5);
            this.A00.transact(2, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(1437431218, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(-481362977, iA03);
            throw th;
        }
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttPublishExtListener
    public void onPublishCompleted(int i, int i2, int i3, int i4, int i5, boolean z, int i6) {
        int iA03 = C0DX.A03(445012398);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AbstractC165597oP.A00(95));
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            parcelObtain.writeInt(i4);
            parcelObtain.writeInt(i5);
            parcelObtain.writeInt(z ? 1 : 0);
            parcelObtain.writeInt(i6);
            this.A00.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            C0DX.A09(1229167223, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            C0DX.A09(1454962875, iA03);
            throw th;
        }
    }
}
