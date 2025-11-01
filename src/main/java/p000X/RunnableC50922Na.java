package p000X;

import android.content.Context;
import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.mqtt.service.MqttSubscribeListener;
import com.facebook.mqtt.service.XplatNativeClientWrapper;
import com.facebook.mqtt.service.XplatServiceDelegate;
import com.facebook.push.mqtt.service.xplat.MqttXplatServiceDelegate;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.2Na */
/* loaded from: classes2.dex */
public final class RunnableC50922Na implements Runnable {
    public static final String __redex_internal_original_name = "XplatServiceDelegate$startClient$1";
    public final /* synthetic */ ConnectionConfig A00;
    public final /* synthetic */ XplatServiceDelegate A01;

    public RunnableC50922Na(ConnectionConfig connectionConfig, XplatServiceDelegate xplatServiceDelegate) {
        this.A01 = xplatServiceDelegate;
        this.A00 = connectionConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        String str;
        String strA0O;
        ?? r7;
        XplatServiceDelegate xplatServiceDelegate = this.A01;
        ConnectionConfig connectionConfigA0M = this.A00;
        if (XplatServiceDelegate.A09 == null) {
            C18960nH.A0E("MqttXplatService", "Service have been destroyed!");
            return;
        }
        if (XplatServiceDelegate.A08 != null) {
            InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
            if (interfaceC76563fY != null) {
                Integer num = C0RG.A0N;
                C24750yX.A0G(num, 0);
                C50982Nj.A00 = num;
                interfaceC76563fY.kickOffConnection();
                ConnectionConfig connectionConfig = XplatServiceDelegate.A04.A00;
                if (connectionConfig == null || (str = connectionConfig.userId) == null || str.length() == 0 || (strA0O = xplatServiceDelegate.A0O()) == null || strA0O.length() == 0 || strA0O.equals(str)) {
                    return;
                }
                C18960nH.A0F("MqttXplatService", AbstractC10760Rg.A0y("Current user ", str, " is different from logged in user ", strA0O, '!'));
                XplatServiceDelegate.A01.A02(new C3X3(xplatServiceDelegate));
                return;
            }
            return;
        }
        if (connectionConfigA0M == null) {
            Integer num2 = C0RG.A00;
            r7 = 0;
            C24750yX.A0G(num2, 0);
            C50982Nj.A00 = num2;
            connectionConfigA0M = xplatServiceDelegate.A0M(true);
            XplatServiceDelegate.A04.A00 = connectionConfigA0M;
        } else {
            Integer num3 = C0RG.A0j;
            r7 = 0;
            C24750yX.A0G(num3, 0);
            C50982Nj.A00 = num3;
        }
        C2NV c2nv = XplatServiceDelegate.A02;
        boolean z = connectionConfigA0M != null;
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = c2nv.A05;
            reentrantReadWriteLock.writeLock().lock();
            c2nv.A01 = z;
            if (!z) {
                C18960nH.A0F("MqttXplatPublisher", "Disabling publisher and flushing pending tasks");
                while (true) {
                    LinkedList linkedList = c2nv.A04;
                    if (linkedList.isEmpty()) {
                        break;
                    }
                    C3SY c3sy = (C3SY) linkedList.poll();
                    if (c3sy != 0 && !c3sy.A04.get() && c3sy.A00.compareAndSet(true, r7)) {
                        c3sy.onFailure(r7, r7);
                    }
                }
            }
            reentrantReadWriteLock.writeLock().unlock();
            if (connectionConfigA0M != null) {
                C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                AbstractC57992ik.A00.execute(new Runnable() { // from class: X.2in
                    public static final String __redex_internal_original_name = "XplatServiceDelegate$startClientSync$1$1";
                    public final /* synthetic */ ConnectionConfig A00;
                    public final /* synthetic */ XplatServiceDelegate A01;
                    public final /* synthetic */ CountDownLatch A02;

                    public RunnableC58022in(ConnectionConfig connectionConfigA0M2, XplatServiceDelegate xplatServiceDelegate2, CountDownLatch countDownLatch2) {
                        countDownLatch = countDownLatch2;
                        xplatServiceDelegate = xplatServiceDelegate2;
                        connectionConfig = connectionConfigA0M2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            Object obj = XplatServiceDelegate.A05;
                            XplatServiceDelegate xplatServiceDelegate2 = xplatServiceDelegate;
                            ConnectionConfig connectionConfig2 = connectionConfig;
                            synchronized (obj) {
                                if (XplatServiceDelegate.A08 == null) {
                                    C32081Xy c32081Xy = XplatServiceDelegate.A01;
                                    C58042ip c58042ip = new C58042ip(c32081Xy, new C58032io(xplatServiceDelegate2), AbstractC57992ik.A00, new C22377Akd(xplatServiceDelegate2, 17));
                                    AbstractServiceC24500xv abstractServiceC24500xv = xplatServiceDelegate2.A01;
                                    Context applicationContext = abstractServiceC24500xv.getApplicationContext();
                                    C24750yX.A0C(applicationContext);
                                    C58052iq c58052iq = new C58052iq(applicationContext, c32081Xy, c58042ip);
                                    C58072is c58072is = new InterfaceC76323f1() { // from class: X.2is
                                        public EnumC58082it A00 = EnumC58082it.A05;
                                        public boolean A01;

                                        public C58072is() {
                                        }

                                        @Override // p000X.InterfaceC76323f1
                                        public void BxW(ConnectionConfig connectionConfig3, Integer num4) {
                                            C24750yX.A0G(num4, 0);
                                            XplatServiceDelegate xplatServiceDelegate3 = xplatServiceDelegate;
                                            if (xplatServiceDelegate3 instanceof MqttXplatServiceDelegate) {
                                                C0K1 c0k1 = (C0K1) AbstractC272018e.A05(32859);
                                                int iIntValue = num4.intValue();
                                                if (iIntValue == 2) {
                                                    C18960nH.A0E("MqttXplatServiceDelegate", "Connection hash is not used in xplat native client");
                                                } else {
                                                    if (iIntValue != 3 && iIntValue != 1) {
                                                        return;
                                                    }
                                                    ((C50992Nk) C272118f.A01(16779)).A00 = connectionConfig3;
                                                    c0k1.clear();
                                                    Context applicationContext2 = xplatServiceDelegate3.A01.getApplicationContext();
                                                    C24750yX.A0C(applicationContext2);
                                                    ((C49Y) C28231Dh.A01(applicationContext2, 65622)).Cur(AnonymousClass001.A08("ACTION_MQTT_NO_AUTH"));
                                                }
                                                XplatServiceDelegate.A01.A02(new C3X3(xplatServiceDelegate3));
                                            }
                                        }

                                        @Override // p000X.InterfaceC76323f1
                                        public boolean Bxe(EnumC58082it enumC58082it, String str2) {
                                            C24750yX.A0G(enumC58082it, 0);
                                            EnumC58082it enumC58082it2 = this.A00;
                                            this.A00 = enumC58082it;
                                            boolean z2 = enumC58082it == EnumC58082it.A03;
                                            if (z2 != this.A01) {
                                                this.A01 = z2;
                                                if (z2) {
                                                    ReentrantLock reentrantLock = XplatServiceDelegate.A07;
                                                    reentrantLock.lock();
                                                    try {
                                                        XplatServiceDelegate.A06.signalAll();
                                                    } finally {
                                                        reentrantLock.unlock();
                                                    }
                                                }
                                            }
                                            ConnectionConfig connectionConfig3 = XplatServiceDelegate.A04.A00;
                                            if (connectionConfig3 != null && connectionConfig3.improvedStateReportEnabled) {
                                                EnumC58082it enumC58082it3 = EnumC58082it.A04;
                                                if (enumC58082it == enumC58082it3) {
                                                    XplatServiceDelegate xplatServiceDelegate3 = xplatServiceDelegate;
                                                    Context applicationContext2 = xplatServiceDelegate3.A01.getApplicationContext();
                                                    C24750yX.A0C(applicationContext2);
                                                    if (!AbstractC57952ie.A00(applicationContext2)) {
                                                        xplatServiceDelegate3.A0R(EnumC58082it.A05, str2);
                                                        return false;
                                                    }
                                                }
                                                if (enumC58082it == EnumC58082it.A05 && enumC58082it2 == enumC58082it3) {
                                                    return false;
                                                }
                                            }
                                            xplatServiceDelegate.A0R(enumC58082it, str2);
                                            return false;
                                        }

                                        @Override // p000X.InterfaceC76323f1
                                        public void onMessageDropped(String str2, byte[] bArr, long j) {
                                            if (xplatServiceDelegate instanceof MqttXplatServiceDelegate) {
                                                ((C58092iu) C272118f.A01(16835)).onData(str2, bArr, j);
                                            }
                                        }
                                    };
                                    MqttSubscribeListener mqttSubscribeListenerA0N = xplatServiceDelegate2.A0N(XplatServiceDelegate.A04);
                                    Context applicationContext2 = abstractServiceC24500xv.getApplicationContext();
                                    C24750yX.A0C(applicationContext2);
                                    if (c58052iq.start(applicationContext2, connectionConfig2, c58072is, mqttSubscribeListenerA0N)) {
                                        XplatServiceDelegate.A08 = c58052iq;
                                        XplatServiceDelegate.A02.A02(c58052iq, connectionConfig2.userId);
                                        XplatServiceDelegate.A03.A01(c58052iq);
                                    } else {
                                        C18960nH.A0E("MqttXplatService", "Error starting xplat native client");
                                    }
                                }
                            }
                        } finally {
                            countDownLatch.countDown();
                        }
                    }
                });
                countDownLatch2.await(10L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            AnonymousClass001.A1L(c2nv.A05);
            throw th;
        }
    }
}
