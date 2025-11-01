package p000X;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.os.RemoteException;
import com.facebook.common.dextricks.DexStore;
import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.mqtt.service.MqttPublishExtListener;
import com.facebook.mqtt.service.MqttPublishListener;
import com.facebook.mqtt.service.MqttSubscribeListener;
import com.facebook.mqtt.service.XplatServiceDelegate;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58042ip implements InterfaceC76563fY {
    public Context A00;
    public ConnectionConfig A01;
    public MqttSubscribeListener A02;
    public InterfaceC76323f1 A03;
    public final C32081Xy A04;
    public final C2NV A05;
    public final C2NW A06;
    public final C58032io A07;
    public final Executor A08;
    public final AtomicBoolean A09;
    public final Function0 A0A;
    public final ReentrantReadWriteLock A0B;
    public volatile InterfaceC76563fY A0C;
    public volatile boolean A0D;

    public C58042ip(C32081Xy c32081Xy, C58032io c58032io, Executor executor, Function0 function0) {
        C24750yX.A0G(c32081Xy, 1);
        C24750yX.A0G(executor, 2);
        this.A04 = c32081Xy;
        this.A08 = executor;
        this.A07 = c58032io;
        this.A0A = function0;
        this.A0B = new ReentrantReadWriteLock();
        this.A09 = new AtomicBoolean(false);
        this.A05 = new C2NV(c32081Xy);
        this.A06 = new C2NW(c32081Xy);
    }

    private final void A00() {
        Looper looper;
        if (this.A0C == null) {
            Looper looperMyLooper = Looper.myLooper();
            C32081Xy c32081Xy = this.A04;
            synchronized (c32081Xy) {
                HandlerThread handlerThread = c32081Xy.A01;
                looper = handlerThread != null ? handlerThread.getLooper() : null;
            }
            if (C24750yX.areEqual(looperMyLooper, looper)) {
                A03(this, false);
            } else {
                c32081Xy.A02(new Runnable() { // from class: X.3Wz
                    public static final String __redex_internal_original_name = "DozeAwareClientWrapper$checkDozeInHandler$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C58042ip.A03(this.A00, false);
                    }
                });
            }
        }
    }

    public static final void A01(C58042ip c58042ip, Function0 function0) {
        ReentrantReadWriteLock reentrantReadWriteLock = c58042ip.A0B;
        reentrantReadWriteLock.readLock().lock();
        try {
            function0.invoke();
            reentrantReadWriteLock.readLock().unlock();
        } catch (Throwable th) {
            AnonymousClass001.A1M(reentrantReadWriteLock);
            throw th;
        }
    }

    public static final void A02(C58042ip c58042ip, Function0 function0) {
        ReentrantReadWriteLock reentrantReadWriteLock = c58042ip.A0B;
        reentrantReadWriteLock.writeLock().lock();
        try {
            function0.invoke();
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            AnonymousClass001.A1L(reentrantReadWriteLock);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
    
        if (r7.A01 == null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(final C58042ip c58042ip, boolean z) {
        final Context context;
        if (((c58042ip.A0C == null) || z) && (context = c58042ip.A00) != null) {
            boolean z2 = false;
            try {
                final boolean zA00 = AbstractC57952ie.A00(context);
                c58042ip.A04.A02(new Runnable(c58042ip) { // from class: X.2iw
                    public static final String __redex_internal_original_name = "DozeAwareClientWrapper$isOnline$1$1";
                    public final /* synthetic */ C58042ip A00;

                    {
                        this.A00 = c58042ip;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        boolean z3 = zA00;
                        C58042ip c58042ip2 = this.A00;
                        ConnectionConfig connectionConfig = c58042ip2.A01;
                        if (z3) {
                            if (connectionConfig != null) {
                                if (connectionConfig.initialNetworkState != 1) {
                                    connectionConfig.initialNetworkState = 1;
                                    i = 14;
                                    C58042ip.A01(c58042ip2, new C22377Akd(c58042ip2, i));
                                    return;
                                }
                                return;
                            }
                            C24750yX.A0O(DexStore.CONFIG_FILENAME);
                            throw C0RU.createAndThrow();
                        }
                        if (connectionConfig != null) {
                            if (connectionConfig.initialNetworkState != 2) {
                                connectionConfig.initialNetworkState = 2;
                                i = 15;
                                C58042ip.A01(c58042ip2, new C22377Akd(c58042ip2, i));
                                return;
                            }
                            return;
                        }
                        C24750yX.A0O(DexStore.CONFIG_FILENAME);
                        throw C0RU.createAndThrow();
                    }
                });
                if (!zA00) {
                    Object systemService = context.getSystemService("power");
                    if (systemService == null) {
                        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                    } else {
                        PowerManager powerManager = (PowerManager) systemService;
                        boolean zIsDeviceLightIdleMode = true;
                        if (powerManager.isDeviceIdleMode()) {
                            z2 = true;
                        } else {
                            if (Build.VERSION.SDK_INT >= 33) {
                                zIsDeviceLightIdleMode = powerManager.isDeviceLightIdleMode();
                            } else {
                                ConnectionConfig connectionConfig = c58042ip.A01;
                                if (connectionConfig != null) {
                                    if (!connectionConfig.isAppInBackground && powerManager.isInteractive()) {
                                        zIsDeviceLightIdleMode = false;
                                    }
                                    powerManager.isPowerSaveMode();
                                }
                                C24750yX.A0O(DexStore.CONFIG_FILENAME);
                            }
                            z2 = zIsDeviceLightIdleMode;
                        }
                    }
                    throw C0RU.createAndThrow();
                }
            } catch (RuntimeException e) {
                C18960nH.A0H("MqttDozeAwareClientWrapper", "Exception checking doze mode", e);
                if (!(e.getCause() instanceof RemoteException)) {
                    throw e;
                }
            }
            c58042ip.A0D = z2;
            if (!c58042ip.A0D || c58042ip.A0C == null || !z) {
                if (!c58042ip.A0D && c58042ip.A09.get() && c58042ip.A0C == null) {
                    C18960nH.A0F("MqttDozeAwareClientWrapper", "Doze mode disabled. Starting client");
                    c58042ip.A08.execute(new Runnable() { // from class: X.2ix
                        public static final String __redex_internal_original_name = "DozeAwareClientWrapper$maybeUpdateClient$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C58042ip c58042ip2 = c58042ip;
                            C58042ip.A02(c58042ip2, new C61862rG(23, context, c58042ip2));
                        }
                    });
                    return;
                }
                return;
            }
            C18960nH.A0F("MqttDozeAwareClientWrapper", "Doze mode enabled. Stopping client");
            Integer num = C0RG.A0Y;
            C24750yX.A0G(num, 0);
            C50982Nj.A00 = num;
            A02(c58042ip, new C22377Akd(c58042ip, 13));
            C58032io c58032io = c58042ip.A07;
            ConnectionConfig connectionConfig2 = XplatServiceDelegate.A04.A00;
            if (connectionConfig2 == null || !connectionConfig2.improvedStateReportEnabled) {
                return;
            }
            c58032io.A00.A0R(EnumC58082it.A05, "");
        }
    }

    @Override // p000X.InterfaceC76563fY
    public EnumC58082it getConnectionState() {
        EnumC58082it connectionState;
        InterfaceC76563fY interfaceC76563fY = this.A0C;
        return (interfaceC76563fY == null || (connectionState = interfaceC76563fY.getConnectionState()) == null) ? EnumC58082it.A05 : connectionState;
    }

    @Override // p000X.InterfaceC76563fY
    public String getMqttHealthStats() {
        String mqttHealthStats;
        A00();
        InterfaceC76563fY interfaceC76563fY = this.A0C;
        return (interfaceC76563fY == null || (mqttHealthStats = interfaceC76563fY.getMqttHealthStats()) == null) ? "" : mqttHealthStats;
    }

    @Override // p000X.InterfaceC76563fY
    public boolean isConnected() {
        if (this.A0C == null) {
            A00();
        }
        InterfaceC76563fY interfaceC76563fY = this.A0C;
        if (interfaceC76563fY != null) {
            return interfaceC76563fY.isConnected();
        }
        return false;
    }

    @Override // p000X.InterfaceC76563fY
    public boolean isConnectedOrConnecting() {
        A00();
        InterfaceC76563fY interfaceC76563fY = this.A0C;
        if (interfaceC76563fY != null) {
            return interfaceC76563fY.isConnectedOrConnecting();
        }
        return false;
    }

    @Override // p000X.InterfaceC76563fY
    public void kickOffConnection() {
        if (this.A09.get()) {
            A03(this, false);
        }
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkAvailable() {
        ConnectionConfig connectionConfig = this.A01;
        if (connectionConfig != null) {
            connectionConfig.initialNetworkState = 1;
            if (this.A0C == null) {
                ConnectionConfig connectionConfig2 = this.A01;
                if (connectionConfig2 != null) {
                    if (!connectionConfig2.isAppInBackground) {
                        A03(this, false);
                        return;
                    }
                }
            }
            A01(this, new C61812rB(this, 49));
            return;
        }
        C24750yX.A0O(DexStore.CONFIG_FILENAME);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkInterfaceChanged(int i) {
        if (i != 0 && this.A0C == null) {
            ConnectionConfig connectionConfig = this.A01;
            if (connectionConfig == null) {
                C24750yX.A0O(DexStore.CONFIG_FILENAME);
                throw C0RU.createAndThrow();
            }
            if (!connectionConfig.isAppInBackground) {
                A03(this, false);
                return;
            }
        }
        A01(this, new C61822rC(i, 2, this));
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkUnavailable() {
        ConnectionConfig connectionConfig = this.A01;
        if (connectionConfig == null) {
            C24750yX.A0O(DexStore.CONFIG_FILENAME);
            throw C0RU.createAndThrow();
        }
        connectionConfig.initialNetworkState = 2;
        A01(this, new C22377Akd(this, 16));
    }

    @Override // p000X.InterfaceC76563fY
    public int publish(String str, byte[] bArr, EnumC58182j6 enumC58182j6, MqttPublishListener mqttPublishListener) {
        if (!this.A09.get()) {
            C18960nH.A0E("MqttDozeAwareClientWrapper", "Unable to publish. Client not stated");
            return -1;
        }
        if (this.A0D || this.A0C == null) {
            A03(this, false);
        }
        if (!this.A0D || this.A0C != null) {
            return this.A05.A00(mqttPublishListener, enumC58182j6, str, null, bArr);
        }
        C18960nH.A0F("MqttDozeAwareClientWrapper", "Unable to publish. Doze mode active without client");
        return -1;
    }

    @Override // p000X.InterfaceC76563fY
    public int publishExt(String str, byte[] bArr, EnumC58182j6 enumC58182j6, MqttPublishExtListener mqttPublishExtListener) {
        C24750yX.A0G(enumC58182j6, 2);
        if (this.A09.get()) {
            if (this.A0D || this.A0C == null) {
                A03(this, false);
            }
            if (this.A0D && this.A0C == null) {
                C18960nH.A0F("MqttDozeAwareClientWrapper", "Unable to publishExt. Doze mode active without client");
                return -1;
            }
            InterfaceC76563fY interfaceC76563fY = this.A0C;
            if (interfaceC76563fY != null) {
                return interfaceC76563fY.publishExt(str, bArr, enumC58182j6, mqttPublishExtListener);
            }
        } else {
            C18960nH.A0E("MqttDozeAwareClientWrapper", "Unable to publishExt. Client not stated");
        }
        return -1;
    }

    @Override // p000X.InterfaceC76563fY
    public void setForeground(boolean z, byte[] bArr, MqttPublishListener mqttPublishListener) {
        ConnectionConfig connectionConfig = this.A01;
        if (connectionConfig == null) {
            C24750yX.A0O(DexStore.CONFIG_FILENAME);
            throw C0RU.createAndThrow();
        }
        connectionConfig.isAppInBackground = !z;
        if (z) {
            A03(this, false);
        }
        A01(this, new C61952rP(1, this, bArr, mqttPublishListener, z));
    }

    @Override // p000X.InterfaceC76563fY
    public boolean start(Context context, ConnectionConfig connectionConfig, final InterfaceC76323f1 interfaceC76323f1, MqttSubscribeListener mqttSubscribeListener) {
        C24750yX.A0G(context, 0);
        AtomicBoolean atomicBoolean = this.A09;
        if (atomicBoolean.get()) {
            throw AnonymousClass001.A0P("Doze client already started!");
        }
        atomicBoolean.set(true);
        this.A00 = context.getApplicationContext();
        this.A01 = connectionConfig;
        this.A03 = new InterfaceC76323f1() { // from class: X.2iv
            @Override // p000X.InterfaceC76323f1
            public void BxW(ConnectionConfig connectionConfig2, Integer num) {
                C24750yX.A0G(num, 0);
                interfaceC76323f1.BxW(connectionConfig2, num);
            }

            @Override // p000X.InterfaceC76323f1
            public boolean Bxe(EnumC58082it enumC58082it, String str) {
                C24750yX.A0G(enumC58082it, 0);
                EnumC58082it enumC58082it2 = EnumC58082it.A05;
                if (enumC58082it == enumC58082it2) {
                    C58042ip.A03(this.A00, true);
                }
                if (!this.A00.A0D || enumC58082it == enumC58082it2) {
                    return interfaceC76323f1.Bxe(enumC58082it, str);
                }
                return false;
            }

            @Override // p000X.InterfaceC76323f1
            public void onMessageDropped(String str, byte[] bArr, long j) {
                interfaceC76323f1.onMessageDropped(str, bArr, j);
            }
        };
        this.A02 = mqttSubscribeListener;
        A03(this, false);
        return atomicBoolean.get();
    }

    @Override // p000X.InterfaceC76563fY
    public void stop() {
        Looper looper;
        Looper looperMyLooper = Looper.myLooper();
        C32081Xy c32081Xy = this.A04;
        synchronized (c32081Xy) {
            HandlerThread handlerThread = c32081Xy.A01;
            looper = handlerThread != null ? handlerThread.getLooper() : null;
        }
        if (!C24750yX.areEqual(looperMyLooper, looper)) {
            throw AnonymousClass001.A0P("Stop should be called inside the handler!");
        }
        this.A09.set(false);
        A02(this, new C22377Akd(this, 13));
    }

    @Override // p000X.InterfaceC76563fY
    public boolean subscribe(String str, EnumC58182j6 enumC58182j6, MqttSubscribeListener mqttSubscribeListener) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(enumC58182j6, 1);
        C24750yX.A0G(mqttSubscribeListener, 2);
        if (this.A0C == null) {
            A00();
        }
        return this.A06.A02(new C5FY(mqttSubscribeListener, enumC58182j6, str));
    }

    @Override // p000X.InterfaceC76563fY
    public boolean unsubscribe(List list) {
        return this.A06.A03(list);
    }

    @Override // p000X.InterfaceC76563fY
    public void updateRegionPreference(String str) {
        C24750yX.A0G(str, 0);
        ConnectionConfig connectionConfig = this.A01;
        if (connectionConfig == null) {
            C24750yX.A0O(DexStore.CONFIG_FILENAME);
            throw C0RU.createAndThrow();
        }
        connectionConfig.regionHint = str;
        A01(this, new C22410AlA(str, this, 38));
    }

    @Override // p000X.InterfaceC76563fY
    public boolean verifyAuthToken(String str) {
        C24750yX.A0G(str, 0);
        C0BN c0bn = new C0BN();
        A01(this, new C43376KeO(c0bn, this, str, 14));
        return c0bn.element;
    }
}
