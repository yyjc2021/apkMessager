package p000X;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mqtt.service.MqttSubscribeListener;
import com.facebook.mqtt.service.ipc.IMqttPublishListener;
import com.facebook.mqtt.service.ipc.IMqttXplatService;
import com.facebook.mqtt.service.ipc.IMqttXplatService$Stub$Proxy;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.push.mqtt.service.xplat.MqttXplatServiceDelegate;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.C0DX;
import p000X.C4ZH;
import redex.C$StoreFenceHelper;

/* renamed from: X.3pv */
/* loaded from: classes3.dex */
public final class C81243pv {
    public IMqttXplatService A00;
    public final Context A01;
    public final C0Js A02;
    public final C58172j3 A03;
    public final C40011on A04;
    public final C81233pu A05;
    public final ServiceConnectionC81253pw A06;
    public final FbUserSession A07;
    public final MqttSubscribeListener A08;

    public C81243pv(Context context, FbUserSession fbUserSession, C0Js c0Js, MqttSubscribeListener mqttSubscribeListener, C58172j3 c58172j3, C40011on c40011on, C81233pu c81233pu) {
        this.A06 = new ServiceConnectionC81253pw(this);
        this.A07 = fbUserSession;
        this.A01 = context;
        this.A04 = c40011on;
        this.A03 = c58172j3;
        this.A02 = c0Js;
        this.A05 = c81233pu;
        this.A08 = mqttSubscribeListener;
    }

    public static GKF A00(GEB geb, C81243pv c81243pv, String str, byte[] bArr, long j) {
        GKF gkfA01;
        if (!c81243pv.A08(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT)) {
            return GKF.A00(C4SB.MQTT_FAILED_TO_CONNECT, c81243pv.A02.now());
        }
        geb.A01();
        try {
            long jNow = c81243pv.A02.now();
            if (c81243pv.A03(null, C0RG.A00, str, bArr) != -1) {
                try {
                    if (geb.A05(j)) {
                        Object obj = geb.A00;
                        gkfA01 = new GKF();
                        gkfA01.A04 = true;
                        gkfA01.A03 = obj;
                        gkfA01.A01 = null;
                        gkfA01.A02 = null;
                        gkfA01.A00 = jNow;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        gkfA01 = GKF.A00(C4SB.MQTT_DID_NOT_RECEIVE_RESPONSE, jNow);
                    }
                } catch (InterruptedException e) {
                    AnonymousClass001.A16();
                    gkfA01 = GKF.A01(e, jNow);
                }
            } else {
                gkfA01 = GKF.A00(C4SB.MQTT_PUBLISH_FAILED, jNow);
            }
            return gkfA01;
        } finally {
            geb.A02();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.facebook.mqtt.service.ipc.IMqttXplatService] */
    public static void A01(IBinder iBinder, C81243pv c81243pv) {
        IMqttXplatService$Stub$Proxy iMqttXplatService$Stub$Proxy;
        if (iBinder == null) {
            iMqttXplatService$Stub$Proxy = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.mqtt.service.ipc.IMqttXplatService");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMqttXplatService)) {
                IMqttXplatService$Stub$Proxy iMqttXplatService$Stub$Proxy2 = new IMqttXplatService$Stub$Proxy();
                int iA03 = C0DX.A03(1960952017);
                iMqttXplatService$Stub$Proxy2.A00 = iBinder;
                C0DX.A09(-1864685509, iA03);
                iMqttXplatService$Stub$Proxy = iMqttXplatService$Stub$Proxy2;
            } else {
                iMqttXplatService$Stub$Proxy = (IMqttXplatService) iInterfaceQueryLocalInterface;
            }
        }
        c81243pv.A00 = iMqttXplatService$Stub$Proxy;
    }

    @NeverInline
    public static void A02(RuntimeException runtimeException) {
        if (runtimeException.getCause() == null || !(runtimeException.getCause() instanceof DeadObjectException)) {
            throw runtimeException;
        }
        C18960nH.A0Q("MqttXplatPushServiceClientImpl", runtimeException, C18M.A00(852));
    }

    public int A03(final C4ZH c4zh, Integer num, String str, byte[] bArr) {
        IMqttXplatService iMqttXplatService = this.A00;
        if (iMqttXplatService == null) {
            return -1;
        }
        try {
            return iMqttXplatService.Cjm(new IMqttPublishListener.Stub() { // from class: com.facebook.push.mqtt.service.xplat.MqttXplatPushServiceClientImpl$2
                {
                    C0DX.A09(1856633719, C0DX.A03(-285578095));
                }

                @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
                public void onFailure(int i, int i2) {
                    int iA03 = C0DX.A03(1915975002);
                    C4ZH c4zh2 = c4zh;
                    if (c4zh2 != null) {
                        c4zh2.C4R();
                    }
                    C0DX.A09(-891591644, iA03);
                }

                @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
                public void onSuccess(int i) {
                    int iA03 = C0DX.A03(-1016075936);
                    C4ZH c4zh2 = c4zh;
                    if (c4zh2 != null) {
                        c4zh2.CXd(i);
                    }
                    C0DX.A09(-886209414, iA03);
                }

                @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
                public void onTimeout(int i, boolean z) {
                    int iA03 = C0DX.A03(-487088064);
                    C4ZH c4zh2 = c4zh;
                    if (c4zh2 != null) {
                        c4zh2.C4R();
                    }
                    C0DX.A09(860526230, iA03);
                }
            }, str, bArr, C0C1.A00(num));
        } catch (RuntimeException e) {
            A02(e);
            return -1;
        }
    }

    public GKF A04(C4ZI c4zi, AbstractC38141kx abstractC38141kx, String str, String str2, long j) {
        try {
            return A00(this.A05.A00(c4zi, str2), this, str, AbstractC29281Ij.A0E(abstractC38141kx.toString()), j);
        } catch (RemoteException e) {
            return GKF.A01(e, this.A02.now());
        }
    }

    public GKF A05(GEB geb, String str, byte[] bArr) {
        try {
            return A00(geb, this, str, bArr, 3000L);
        } catch (RemoteException e) {
            return GKF.A01(e, this.A02.now());
        }
    }

    public C0C8 A06() {
        IMqttXplatService iMqttXplatService = this.A00;
        if (iMqttXplatService != null) {
            try {
                EnumC58082it enumC58082itA00 = AbstractC58232jD.A00(iMqttXplatService.Ag2());
                AtomicBoolean atomicBoolean = MqttXplatServiceDelegate.A05;
                int iOrdinal = enumC58082itA00.ordinal();
                return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? C0C8.DISCONNECTED : C0C8.CONNECTED : C0C8.CONNECT_SENT : C0C8.CONNECTING;
            } catch (RemoteException | RuntimeException e) {
                C18960nH.A0I("MqttXplatPushServiceClientImpl", "Error getting connection status", e);
            }
        }
        return C0C8.DISCONNECTED;
    }

    public void A07() {
        C58172j3 c58172j3 = this.A03;
        this.A02.now();
        c58172j3.A00(new C58202jA(new Object[0]));
        try {
            this.A04.A04(this.A06);
        } catch (IllegalArgumentException e) {
            C18960nH.A0H("MqttXplatPushServiceClientImpl", "Exception unbinding", e);
        } catch (RuntimeException e2) {
            A02(e2);
        }
    }

    public boolean A08(long j) {
        IMqttXplatService iMqttXplatService = this.A00;
        if (iMqttXplatService == null) {
            return false;
        }
        try {
            return iMqttXplatService.AHm(j);
        } catch (RuntimeException e) {
            A02(e);
            return false;
        }
    }

    public boolean A09(String str, byte[] bArr, long j) {
        IMqttXplatService iMqttXplatService = this.A00;
        if (iMqttXplatService == null) {
            return false;
        }
        try {
            return iMqttXplatService.Cjn(str, bArr, EnumC58182j6.A02.value, j) != -1;
        } catch (RuntimeException e) {
            A02(e);
            return false;
        }
    }

    public C81243pv() {
    }
}
