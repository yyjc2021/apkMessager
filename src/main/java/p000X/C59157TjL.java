package p000X;

import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.push.multiusermqtt.ipc.MultiuserMqttPublishListener;
import com.facebook.push.multiusermqtt.ipc.MultiuserMqttPublishListener$Stub$Proxy;

/* renamed from: X.TjL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59157TjL implements AnonymousClass132 {
    public MultiuserMqttPublishListener A00;
    public String A01;

    @Override // p000X.AnonymousClass132
    public void C4Y(C14V c14v) {
        try {
            MultiuserMqttPublishListener multiuserMqttPublishListener = this.A00;
            String str = this.A01;
            String strName = c14v.name();
            MultiuserMqttPublishListener$Stub$Proxy multiuserMqttPublishListener$Stub$Proxy = (MultiuserMqttPublishListener$Stub$Proxy) multiuserMqttPublishListener;
            int iA03 = C0DX.A03(-1216835017);
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.facebook.push.multiusermqtt.ipc.MultiuserMqttPublishListener");
                parcelObtain.writeString(str);
                parcelObtain.writeString(strName);
                multiuserMqttPublishListener$Stub$Proxy.A00.transact(2, parcelObtain, null, 1);
                parcelObtain.recycle();
                C0DX.A09(871670938, iA03);
            } catch (Throwable th) {
                parcelObtain.recycle();
                C0DX.A09(-509396473, iA03);
                throw th;
            }
        } catch (RemoteException e) {
            C18960nH.A09(C59157TjL.class, "Failed to deliver onFailure for user %s", e, this.A01);
        }
    }

    @Override // p000X.AnonymousClass132
    public void CXd(long j) {
        try {
            MultiuserMqttPublishListener multiuserMqttPublishListener = this.A00;
            String str = this.A01;
            MultiuserMqttPublishListener$Stub$Proxy multiuserMqttPublishListener$Stub$Proxy = (MultiuserMqttPublishListener$Stub$Proxy) multiuserMqttPublishListener;
            int iA03 = C0DX.A03(-1032072665);
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.facebook.push.multiusermqtt.ipc.MultiuserMqttPublishListener");
                parcelObtain.writeString(str);
                parcelObtain.writeLong(j);
                multiuserMqttPublishListener$Stub$Proxy.A00.transact(1, parcelObtain, null, 1);
                parcelObtain.recycle();
                C0DX.A09(744455327, iA03);
            } catch (Throwable th) {
                parcelObtain.recycle();
                C0DX.A09(102729580, iA03);
                throw th;
            }
        } catch (RemoteException e) {
            C18960nH.A09(C59157TjL.class, "Failed to deliver onSuccess for user %s", e, this.A01);
        }
    }
}
