package p000X;

import android.content.Intent;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback$Stub$Proxy;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.TjG */
/* loaded from: classes11.dex */
public final class C59152TjG implements C13I {
    public final /* synthetic */ TMN A00;

    public C59152TjG(TMN tmn) {
        this.A00 = tmn;
    }

    @Override // p000X.C13I
    public void AS9(String str, String str2, Throwable th) {
        ((C0NH) this.A00.A09.get()).softReport(str, str2, th);
    }

    @Override // p000X.C13I
    public void Bvj(Throwable th) {
        TMN tmn = this.A00;
        TB0 tb0 = tmn.A0G;
        String str = tmn.A0W;
        String string = th.toString();
        Iterator itA0u = C18O.A0u(tb0.A00.A02);
        while (itA0u.hasNext()) {
            IMultiuserMqttConnectionCallback$Stub$Proxy iMultiuserMqttConnectionCallback$Stub$Proxy = (IMultiuserMqttConnectionCallback$Stub$Proxy) itA0u.next();
            try {
                int iA03 = C0DX.A03(-956114548);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(string);
                    iMultiuserMqttConnectionCallback$Stub$Proxy.A00.transact(6, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(434727290, iA03);
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    C0DX.A09(546996236, iA03);
                    throw th2;
                }
            } catch (RemoteException e) {
                C18960nH.A0H("MultiuserMqttService", "onClientFailed", e);
            }
        }
    }

    @Override // p000X.C13I
    public void BxV() {
        TMN tmn = this.A00;
        TMN.A01(tmn);
        TB0 tb0 = tmn.A0G;
        String str = tmn.A0W;
        Iterator itA0u = C18O.A0u(tb0.A00.A02);
        while (itA0u.hasNext()) {
            IMultiuserMqttConnectionCallback$Stub$Proxy iMultiuserMqttConnectionCallback$Stub$Proxy = (IMultiuserMqttConnectionCallback$Stub$Proxy) itA0u.next();
            try {
                int iA03 = C0DX.A03(1533509645);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback");
                    parcelObtain.writeString(str);
                    iMultiuserMqttConnectionCallback$Stub$Proxy.A00.transact(3, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(-199235859, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(-474505053, iA03);
                    throw th;
                }
            } catch (RemoteException e) {
                C18960nH.A0H("MultiuserMqttService", "onConnectionConnecting", e);
            }
        }
    }

    @Override // p000X.C13I
    public void BxX() {
        TMN tmn = this.A00;
        TMN.A01(tmn);
        TMN.A00(tmn);
        TB0 tb0 = tmn.A0G;
        String str = tmn.A0W;
        Iterator itA0u = C18O.A0u(tb0.A00.A02);
        while (itA0u.hasNext()) {
            IMultiuserMqttConnectionCallback$Stub$Proxy iMultiuserMqttConnectionCallback$Stub$Proxy = (IMultiuserMqttConnectionCallback$Stub$Proxy) itA0u.next();
            try {
                int iA03 = C0DX.A03(-1786551722);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback");
                    parcelObtain.writeString(str);
                    iMultiuserMqttConnectionCallback$Stub$Proxy.A00.transact(5, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(1989462911, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(-1154387181, iA03);
                    throw th;
                }
            } catch (RemoteException e) {
                C18960nH.A0H("MultiuserMqttService", "onConnectionEstablished", e);
            }
        }
    }

    @Override // p000X.C13I
    public void Bxd(C11L c11l) {
        C14S c14s;
        ScheduledExecutorService scheduledExecutorService;
        Runnable runnable;
        long j;
        int iA03;
        Parcel parcelObtain;
        TMN tmn = this.A00;
        if (c11l.A04()) {
            c11l.A03();
            c14s = (C14S) c11l.A03();
        } else {
            c14s = C14S.FAILED_CONNECTION_REFUSED;
        }
        if (c14s == C14S.FAILED_CONNECTION_REFUSED_NOT_AUTHORIZED) {
            Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(51));
            intentA08.putExtra("EXTRA_NO_AUTH_USER_ID", tmn.A0W);
            String str = tmn.A02.mAuthToken;
            String strValueOf = "????";
            if (!TextUtils.isEmpty(str)) {
                int length = str.length();
                strValueOf = length <= 4 ? String.valueOf(str.hashCode()) : str.substring(length - 4);
            }
            intentA08.putExtra("EXTRA_NO_AUTH_ACCESS_TOKEN_SHORT", strValueOf);
            tmn.A03.Cur(intentA08);
            if (!tmn.A0Z && tmn.A0Y == null) {
                scheduledExecutorService = (ScheduledExecutorService) tmn.A0B.get();
                runnable = tmn.A0U;
                j = 120;
                tmn.A0Y = scheduledExecutorService.scheduleWithFixedDelay(runnable, j, j, TimeUnit.SECONDS);
            }
        } else if (!tmn.A0Z) {
            TMN.A00(tmn);
            scheduledExecutorService = (ScheduledExecutorService) tmn.A0B.get();
            runnable = tmn.A0V;
            j = 15;
            tmn.A0Y = scheduledExecutorService.scheduleWithFixedDelay(runnable, j, j, TimeUnit.SECONDS);
        }
        TB0 tb0 = tmn.A0G;
        String str2 = tmn.A0W;
        String strName = c14s.name();
        Iterator itA0u = C18O.A0u(tb0.A00.A02);
        while (itA0u.hasNext()) {
            IMultiuserMqttConnectionCallback$Stub$Proxy iMultiuserMqttConnectionCallback$Stub$Proxy = (IMultiuserMqttConnectionCallback$Stub$Proxy) itA0u.next();
            try {
                iA03 = C0DX.A03(-124094204);
                parcelObtain = Parcel.obtain();
            } catch (RemoteException e) {
                C18960nH.A0H("MultiuserMqttService", "onConnectFailed", e);
            }
            try {
                parcelObtain.writeInterfaceToken("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback");
                parcelObtain.writeString(str2);
                parcelObtain.writeString(strName);
                iMultiuserMqttConnectionCallback$Stub$Proxy.A00.transact(1, parcelObtain, null, 1);
                parcelObtain.recycle();
                C0DX.A09(-898433629, iA03);
            } catch (Throwable th) {
                parcelObtain.recycle();
                C0DX.A09(1472482954, iA03);
                throw th;
            }
        }
        TMN.A01(tmn);
        TB0 tb02 = tmn.A0G;
        String str3 = tmn.A0W;
        Iterator itA0u2 = C18O.A0u(tb02.A00.A02);
        while (itA0u2.hasNext()) {
            IMultiuserMqttConnectionCallback$Stub$Proxy iMultiuserMqttConnectionCallback$Stub$Proxy2 = (IMultiuserMqttConnectionCallback$Stub$Proxy) itA0u2.next();
            try {
                int iA032 = C0DX.A03(-2080813144);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain2.writeInterfaceToken("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback");
                    parcelObtain2.writeString(str3);
                    iMultiuserMqttConnectionCallback$Stub$Proxy2.A00.transact(2, parcelObtain2, null, 1);
                    parcelObtain2.recycle();
                    C0DX.A09(-1062766061, iA032);
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    C0DX.A09(647011967, iA032);
                    throw th2;
                }
            } catch (RemoteException e2) {
                C18960nH.A0H("MultiuserMqttService", "onConnectionLost", e2);
            }
        }
    }

    @Override // p000X.C13I
    public void Byw() {
    }

    @Override // p000X.C13I
    public void CFC() {
    }

    @Override // p000X.C13I
    public void CNF(C254511h c254511h, Long l, String str, byte[] bArr, int i, long j) {
        TMN tmn = this.A00;
        ((Executor) tmn.A0A.get()).execute(new RunnableC59730TwR(tmn, c254511h, str, bArr, j));
    }

    @Override // p000X.C13I
    public void Cqa(long j, String str, boolean z) {
        TMN tmn = this.A00;
        if (str.startsWith("PUBLISH_")) {
            str = C0C5.A01(str.substring(8));
        }
        tmn.A0C.A01(j, str, z);
    }

    @Override // p000X.C13I
    public boolean D7N() {
        TMN tmn = this.A00;
        return tmn.A0Q.D7O(AnonymousClass001.A0w()) && tmn.A0F.A0R.Av8() != C0DL.A00;
    }

    @Override // p000X.C13I
    public void onConnectSent() {
        TMN tmn = this.A00;
        TMN.A01(tmn);
        TB0 tb0 = tmn.A0G;
        String str = tmn.A0W;
        Iterator itA0u = C18O.A0u(tb0.A00.A02);
        while (itA0u.hasNext()) {
            IMultiuserMqttConnectionCallback$Stub$Proxy iMultiuserMqttConnectionCallback$Stub$Proxy = (IMultiuserMqttConnectionCallback$Stub$Proxy) itA0u.next();
            try {
                int iA03 = C0DX.A03(1801619938);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback");
                    parcelObtain.writeString(str);
                    iMultiuserMqttConnectionCallback$Stub$Proxy.A00.transact(4, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(-1791594384, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(2083558078, iA03);
                    throw th;
                }
            } catch (RemoteException e) {
                C18960nH.A0H("MultiuserMqttService", "onConnectSent", e);
            }
        }
    }
}
