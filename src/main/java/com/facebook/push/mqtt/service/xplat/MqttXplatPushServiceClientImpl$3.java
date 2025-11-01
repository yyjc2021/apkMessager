package com.facebook.push.mqtt.service.xplat;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.mqtt.service.ipc.IMqttPublishExtListener;
import com.facebook.rsys.transport.gen.SendMessageAttemptStats;
import com.facebook.rsys.transport.gen.SendMessageStats;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import p000X.AbstractC22375Akb;
import p000X.C0DX;
import p000X.C18P;
import p000X.C1927797l;
import p000X.C22396Akw;
import p000X.C273418w;
import p000X.C81243pv;
import p000X.C98Z;

/* loaded from: classes5.dex */
public final class MqttXplatPushServiceClientImpl$3 extends Binder implements IMqttPublishExtListener {
    public final /* synthetic */ C81243pv A00;
    public final /* synthetic */ C98Z A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MqttXplatPushServiceClientImpl$3(C81243pv c81243pv, C98Z c98z) {
        this();
        this.A00 = c81243pv;
        this.A01 = c98z;
        C0DX.A09(1475761055, C0DX.A03(-2026685600));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-757161400, C0DX.A03(12776491));
        return this;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttPublishExtListener
    public void onPublishAttempt(int i, int i2, int i3, int i4, int i5) {
        int iA03 = C0DX.A03(281938914);
        C98Z c98z = this.A01;
        if (c98z != null) {
            ((C1927797l) c98z.A00).A03.sendAttemptCallbackExt(new SendMessageAttemptStats((short) i2, i3, i4, i5, 4, 0, -1L, null));
        }
        C0DX.A09(209168289, iA03);
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttPublishExtListener
    public void onPublishCompleted(int i, int i2, int i3, int i4, int i5, boolean z, int i6) {
        AbstractC22375Akb abstractC22375Akb;
        int i7;
        int iA03 = C0DX.A03(1328956263);
        C98Z c98z = this.A01;
        if (c98z != null) {
            C1927797l c1927797l = (C1927797l) c98z.A00;
            c1927797l.A03.sendCompleteCallbackExt(new SendMessageStats((short) i4, i5, i2, i3, z, i6, null, 4, 0, -1L, null));
            SignalingTransportCallback signalingTransportCallback = c1927797l.A02;
            if (z) {
                signalingTransportCallback.sendSuccessCallback();
                abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(c1927797l.A00.A03);
                i7 = 3;
            } else {
                signalingTransportCallback.sendFailureCallback();
                abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(c1927797l.A00.A03);
                i7 = 2;
            }
            AbstractC22375Akb.A01(abstractC22375Akb, new C22396Akw(abstractC22375Akb, i7));
        }
        C0DX.A09(-338284294, iA03);
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-1241703864);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.mqtt.service.ipc.IMqttPublishExtListener");
                if (i == 1) {
                    onPublishCompleted(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), C18P.A1S(parcel), parcel.readInt());
                } else if (i == 2) {
                    onPublishAttempt(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                }
                i3 = -1730346040;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.facebook.mqtt.service.ipc.IMqttPublishExtListener");
                i3 = 1036850576;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-458630145, iA03);
        return zOnTransact;
    }

    public MqttXplatPushServiceClientImpl$3() {
        int iA03 = C0DX.A03(1591715992);
        attachInterface(this, "com.facebook.mqtt.service.ipc.IMqttPublishExtListener");
        C0DX.A09(1148278927, iA03);
    }
}
