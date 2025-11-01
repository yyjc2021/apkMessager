package com.facebook.mqtt.service;

import android.content.Context;
import android.content.Intent;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.mqtt.service.XplatServiceDelegate;
import com.facebook.push.mqtt.service.xplat.MqttXplatServiceDelegate;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p000X.AbstractC09830Mx;
import p000X.AbstractServiceC24500xv;
import p000X.AnonymousClass001;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C2NU;
import p000X.C2NV;
import p000X.C2NW;
import p000X.C32081Xy;
import p000X.EnumC58082it;
import p000X.InterfaceC76563fY;
import p000X.RunnableC50922Na;

/* loaded from: classes2.dex */
public abstract class XplatServiceDelegate extends AbstractC09830Mx {
    public static final C32081Xy A01;
    public static final C2NV A02;
    public static final C2NW A03;
    public static final C2NU A04;
    public static final Object A05 = AnonymousClass001.A0S();
    public static final Condition A06;
    public static final ReentrantLock A07;
    public static volatile InterfaceC76563fY A08;
    public static volatile XplatServiceDelegate A09;
    public final XplatServiceDelegate$remoteBinder$1 A00;

    static {
        C32081Xy c32081Xy = new C32081Xy("XplatClientDispatchThread");
        A01 = c32081Xy;
        ReentrantLock reentrantLock = new ReentrantLock();
        A07 = reentrantLock;
        A06 = reentrantLock.newCondition();
        A04 = new C2NU();
        A02 = new C2NV(c32081Xy);
        A03 = new C2NW(c32081Xy);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XplatServiceDelegate(AbstractServiceC24500xv abstractServiceC24500xv) {
        super(abstractServiceC24500xv);
        C24750yX.A0G(abstractServiceC24500xv, 1);
        this.A00 = new XplatServiceDelegate$remoteBinder$1();
    }

    public static final void A00(final XplatServiceDelegate xplatServiceDelegate) {
        final C32081Xy c32081Xy = A01;
        final Runnable runnable = new Runnable() { // from class: X.3X5
            public static final String __redex_internal_original_name = "XplatServiceDelegate$stopClient$result$1";

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (XplatServiceDelegate.A05) {
                    XplatServiceDelegate.A02.A01();
                    XplatServiceDelegate.A03.A00();
                    InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
                    XplatServiceDelegate.A08 = null;
                    if (interfaceC76563fY != null) {
                        interfaceC76563fY.stop();
                    }
                }
                ConnectionConfig connectionConfig = XplatServiceDelegate.A04.A00;
                if (connectionConfig == null || !connectionConfig.improvedStateReportEnabled) {
                    return;
                }
                this.A00.A0R(EnumC58082it.A05, "");
            }
        };
        c32081Xy.A03.incrementAndGet();
        Handler handlerA00 = C32081Xy.A00(c32081Xy);
        if (handlerA00 == null || !handlerA00.postAtFrontOfQueue(new Runnable() { // from class: X.3Xi
            public static final String __redex_internal_original_name = "GatewayClientHandler$postAtFront$1";

            @Override // java.lang.Runnable
            public final void run() {
                c32081Xy.A00++;
                runnable.run();
            }
        })) {
            C18960nH.A0E("MqttXplatService", "Unable to stop mqtt client. No handler available");
        }
    }

    @Override // p000X.AbstractC09830Mx
    public int A0D(Intent intent, int i, int i2) {
        A01.A02(new RunnableC50922Na(null, this));
        return 2;
    }

    @Override // p000X.AbstractC09830Mx
    public void A0E() {
        A01.A02(new Runnable() { // from class: X.3X4
            public static final String __redex_internal_original_name = "XplatServiceDelegate$onDestroy$1";

            @Override // java.lang.Runnable
            public final void run() {
                XplatServiceDelegate xplatServiceDelegate = this.A00;
                if (xplatServiceDelegate instanceof MqttXplatServiceDelegate) {
                    MqttXplatServiceDelegate mqttXplatServiceDelegate = (MqttXplatServiceDelegate) xplatServiceDelegate;
                    try {
                        Context applicationContext = ((AbstractC09830Mx) mqttXplatServiceDelegate).A01.getApplicationContext();
                        C24750yX.A0C(applicationContext);
                        applicationContext.unregisterReceiver(mqttXplatServiceDelegate.A04);
                        if (mqttXplatServiceDelegate.A00 != null) {
                            ((C31951Xi) C272118f.A01(83206)).A05(mqttXplatServiceDelegate.A00);
                            mqttXplatServiceDelegate.A00 = null;
                        }
                    } catch (IllegalArgumentException e) {
                        C18960nH.A0Q("MqttXplatServiceDelegate", e, "Illegal argument passed to unregister");
                    } catch (RuntimeException e2) {
                        if (!(e2.getCause() instanceof DeadObjectException)) {
                            throw e2;
                        }
                        C18960nH.A0Q("MqttXplatServiceDelegate", e2, "Error removing connection config listener. System is dead");
                    }
                    C27P c27p = (C27P) C272118f.A01(16749);
                    c27p.A02.execute(new C3XA(c27p));
                }
            }
        });
        if (A09 == this) {
            A09 = null;
            A00(this);
        }
        super.A0E();
    }

    @Override // p000X.AbstractC09830Mx
    public IBinder A0I(Intent intent) {
        A01.A02(new RunnableC50922Na(null, this));
        return this.A00;
    }

    @Override // p000X.AbstractC09830Mx
    public void A0J() {
        super.A0J();
        A09 = this;
        C32081Xy c32081Xy = A01;
        C32081Xy.A00(c32081Xy);
        c32081Xy.A02(new RunnableC50922Na(null, this));
        c32081Xy.A02(new Runnable() { // from class: X.2Nc
            public static final String __redex_internal_original_name = "XplatServiceDelegate$onCreate$1";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0Q();
            }
        });
    }

    public ConnectionConfig A0M(boolean z) {
        return null;
    }

    public MqttSubscribeListener A0N(C2NU c2nu) {
        return new MqttSubscribeListener() { // from class: X.3SZ
            @Override // com.facebook.mqtt.service.MqttSubscribeListener
            public void onData(String str, byte[] bArr, long j) {
            }

            @Override // com.facebook.mqtt.service.MqttSubscribeListener
            public void onSubscriptionResponse(String str, boolean z, int i) {
            }
        };
    }

    public String A0O() {
        return null;
    }

    public List A0P() {
        return C17700kr.A00;
    }

    public void A0Q() {
    }

    public void A0R(EnumC58082it enumC58082it, String str) {
    }
}
