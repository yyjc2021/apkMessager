package com.facebook.realtime.mqttprotocol;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p000X.AOL;
import p000X.AnonymousClass001;
import p000X.AnonymousClass469;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1Dq;
import p000X.C1E6;
import p000X.C20050pB;
import p000X.C21302AGi;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C27U;
import p000X.C473426h;
import p000X.C51002Nl;
import p000X.C8sB;
import p000X.C97314h2;

/* loaded from: classes4.dex */
public class MQTTProtocolImp {
    public static final MQTTProtocolImp $redex_init_class = null;
    public final C0M4 mBRStreamSender;
    public final Map mConnectionCallback;
    public final Map mMessageCallback;
    public final C0M4 mMonotonicClock;
    public final C0M4 mExecutorService = new C271918d(16442);
    public final C0M4 mMqttConnectionConfigManager = new C271818c(16780);
    public final C0M4 mConnectionStarter = new C271818c(49581);

    static {
        C20050pB.loadLibrary("mqttprotocol-jni");
    }

    public MQTTProtocolImp() {
        this.mBRStreamSender = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 69342);
        this.mMonotonicClock = new C271818c(65750);
        this.mMessageCallback = Collections.synchronizedMap(new HashMap());
        this.mConnectionCallback = Collections.synchronizedMap(new HashMap());
    }

    public String getMqttHostnameForLogging() {
        return ((C51002Nl) this.mMqttConnectionConfigManager.get()).A05.A0U;
    }

    public void onConnected(FbUserSession fbUserSession) {
        Iterator itA12 = AnonymousClass001.A12(Collections.unmodifiableMap(new LinkedHashMap(this.mConnectionCallback)));
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            ((SubscribeCallback) entryA13.getValue()).onConnected();
            entryA13.getKey();
        }
    }

    public void publishWithCallback(String str, byte[] bArr, PublishCallback publishCallback) {
        if (C473426h.A00.contains(str)) {
            long jA0E = C18P.A0E(this.mMonotonicClock);
            C1BN.A0B();
            ListenableFuture listenableFutureSubmit = ((AnonymousClass469) this.mExecutorService.get()).submit(new C8sB(this.mBRStreamSender.get(), bArr, str, 3));
            C1E6.A0C(this.mExecutorService, new AOL(this, publishCallback, str, jA0E), listenableFutureSubmit);
        }
    }

    public void subscribe(String str, SubscribeCallback subscribeCallback) {
        if (C473426h.A01.contains(str)) {
            this.mMessageCallback.put(str, subscribeCallback);
        }
    }

    public void subscribeToStateChange(String str, SubscribeCallback subscribeCallback) {
        if (!C473426h.A01.contains(str)) {
            C18960nH.A0O("BladeRunnerMqttJniImp", "MQTT subscribeToStateChange topic %s not supported", str);
            return;
        }
        this.mConnectionCallback.put(str, subscribeCallback);
        FbUserSession fbUserSessionA01 = C1BN.A01();
        C97314h2 c97314h2 = (C97314h2) this.mConnectionStarter.get();
        synchronized (c97314h2.A04) {
            if (!c97314h2.A01) {
                C1Dq.A01(C1Dq.A00(c97314h2.A03.get()), new C21302AGi(fbUserSessionA01, c97314h2, this), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
                c97314h2.A01 = true;
            }
        }
        if (((C27U) c97314h2.A02.get()).A03()) {
            onConnected(fbUserSessionA01);
        }
    }

    public void unsubscribe(String str) {
        if (C473426h.A01.contains(str)) {
            this.mMessageCallback.remove(str);
        }
    }

    public void unsubscribeToStateChange(String str) {
        if (C473426h.A01.contains(str)) {
            this.mConnectionCallback.remove(str);
        } else {
            C18960nH.A0O("BladeRunnerMqttJniImp", "MQTT unsubscribeToStateChange topic %s not supported", str);
        }
    }
}
