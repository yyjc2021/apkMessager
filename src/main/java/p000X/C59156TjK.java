package p000X;

import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.push.mqtt.ipc.MqttPublishListener;
import com.facebook.push.mqtt.ipc.MqttPublishListener$Stub$Proxy;

/* renamed from: X.TjK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59156TjK implements AnonymousClass132 {
    public MqttPublishListener A00;

    @Override // p000X.AnonymousClass132
    public void C4Y(C14V c14v) {
        try {
            MqttPublishListener$Stub$Proxy mqttPublishListener$Stub$Proxy = (MqttPublishListener$Stub$Proxy) this.A00;
            int iA03 = C0DX.A03(-1700006051);
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.facebook.push.mqtt.ipc.MqttPublishListener");
                mqttPublishListener$Stub$Proxy.A00.transact(2, parcelObtain, null, 1);
                parcelObtain.recycle();
                C0DX.A09(-1484303338, iA03);
            } catch (Throwable th) {
                parcelObtain.recycle();
                C0DX.A09(595819921, iA03);
                throw th;
            }
        } catch (RemoteException e) {
            C18960nH.A09(C59156TjK.class, "Failed to deliver onFailure", e, C18N.A1Z());
        }
    }

    @Override // p000X.AnonymousClass132
    public void CXd(long j) {
        try {
            MqttPublishListener$Stub$Proxy mqttPublishListener$Stub$Proxy = (MqttPublishListener$Stub$Proxy) this.A00;
            int iA03 = C0DX.A03(-1577590998);
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.facebook.push.mqtt.ipc.MqttPublishListener");
                parcelObtain.writeLong(j);
                mqttPublishListener$Stub$Proxy.A00.transact(1, parcelObtain, null, 1);
                parcelObtain.recycle();
                C0DX.A09(1286426040, iA03);
            } catch (Throwable th) {
                parcelObtain.recycle();
                C0DX.A09(-444895322, iA03);
                throw th;
            }
        } catch (RemoteException e) {
            C18960nH.A09(C59156TjK.class, "Failed to deliver onSuccess", e, C18N.A1Z());
        }
    }
}
