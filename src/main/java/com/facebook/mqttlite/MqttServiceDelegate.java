package com.facebook.mqttlite;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mqtt.debug.MqttStats;
import com.facebook.mqttlite.MqttServiceDelegate;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.push.mqtt.ipc.MqttPubAckCallback;
import com.facebook.push.mqtt.ipc.MqttPubAckCallback$Stub$Proxy;
import com.facebook.push.mqtt.ipc.MqttPublishListener;
import com.facebook.push.mqtt.ipc.MqttPublishListener$Stub$Proxy;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.rti.mqtt.manager.MqttPushServiceDelegate;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC09830Mx;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19000nL;
import p000X.AbstractC255611s;
import p000X.AbstractC259413e;
import p000X.AbstractC260013k;
import p000X.AbstractC272018e;
import p000X.AbstractC33001b8;
import p000X.AbstractC57659Ssg;
import p000X.AbstractC58892l4;
import p000X.AbstractServiceC24500xv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass071;
import p000X.AnonymousClass121;
import p000X.AnonymousClass122;
import p000X.AnonymousClass124;
import p000X.AnonymousClass129;
import p000X.C02P;
import p000X.C056602h;
import p000X.C071709r;
import p000X.C072009u;
import p000X.C0C1;
import p000X.C0C5;
import p000X.C0C8;
import p000X.C0DL;
import p000X.C0DX;
import p000X.C0K1;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0QE;
import p000X.C0RG;
import p000X.C11L;
import p000X.C11M;
import p000X.C12A;
import p000X.C12B;
import p000X.C12C;
import p000X.C13J;
import p000X.C13P;
import p000X.C13Q;
import p000X.C14F;
import p000X.C14M;
import p000X.C14N;
import p000X.C14S;
import p000X.C14T;
import p000X.C14V;
import p000X.C14W;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1ZH;
import p000X.C1ZI;
import p000X.C24750yX;
import p000X.C254011b;
import p000X.C254511h;
import p000X.C255211o;
import p000X.C255811u;
import p000X.C256912f;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C27P;
import p000X.C27U;
import p000X.C2j2;
import p000X.C31951Xi;
import p000X.C3CC;
import p000X.C3T1;
import p000X.C3XA;
import p000X.C40269J7o;
import p000X.C49Y;
import p000X.C4GU;
import p000X.C58212jB;
import p000X.C59156TjK;
import p000X.C5v7;
import p000X.C63462u4;
import p000X.EnumC32881av;
import p000X.HTL;
import p000X.InterfaceC058803j;
import p000X.InterfaceC09660Lx;
import p000X.InterfaceC257012g;
import p000X.InterfaceC75913e9;
import p000X.RunnableC58882l3;
import p000X.RunnableC59692Tve;
import p000X.SLN;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class MqttServiceDelegate extends MqttPushServiceDelegate implements InterfaceC058803j {
    public static MqttServiceDelegate A0V;
    public static Boolean A0W = false;
    public static final HashSet A0X = new HashSet(Arrays.asList("/t_rtc", "/t_rtc_multi"));
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C3CC A04;
    public SLN A05;
    public C40269J7o A06;
    public MqttServiceStub A07;
    public C1ZI A08;
    public Looper A09;
    public C02P A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C3T1 A0H;
    public Set A0I;
    public Set A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final AnonymousClass071 A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public final C0M4 A0Q;
    public final C0M4 A0R;
    public final C0M4 A0S;
    public final C0M4 A0T;
    public final C0M4 A0U;

    public MqttServiceDelegate(AbstractServiceC24500xv abstractServiceC24500xv) {
        super(abstractServiceC24500xv);
        this.A0S = C271818c.A00(114923);
        this.A0U = C271818c.A00(16837);
        this.A0M = C271818c.A00(83206);
        this.A0Q = C271818c.A00(65727);
        this.A0R = C271818c.A00(49463);
        this.A0O = C271818c.A00(16750);
        this.A0P = C271818c.A00(16749);
        this.A0T = C271818c.A00(16645);
        this.A0L = C271818c.A00(67398);
        this.A0K = C271818c.A00(115518);
        this.A05 = new SLN();
        this.A0N = new AnonymousClass071();
    }

    @Override // com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate, p000X.AbstractC09830Mx
    public int A0D(Intent intent, int i, int i2) {
        super.A0D(intent, i, i2);
        Context applicationContext = ((AbstractC09830Mx) this).A01.getApplicationContext();
        C24750yX.A0C(applicationContext);
        return C0QE.A01(applicationContext) ? 2 : 1;
    }

    @Override // p000X.AbstractC09830Mx
    public IBinder A0I(Intent intent) {
        MqttServiceStub mqttServiceStub = this.A07;
        if (mqttServiceStub != null) {
            return mqttServiceStub;
        }
        MqttServiceStub mqttServiceStub2 = new MqttServiceStub();
        this.A07 = mqttServiceStub2;
        return mqttServiceStub2;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate, com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public Looper A0M() {
        Looper looper = this.A09;
        if (looper != null) {
            return looper;
        }
        C24750yX.A0C(((AbstractC09830Mx) this).A01.getApplicationContext());
        Looper looper2 = (Looper) C272118f.A01(32857);
        this.A09 = looper2;
        return looper2;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate, com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public void A0O() {
        C27P c27p = (C27P) this.A0P.get();
        c27p.A02.execute(new C3XA(c27p));
        super.A0O();
        if (A0W != null) {
            A0W = C18N.A0g();
        }
        if (A0V == this) {
            A0V = null;
        }
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate, com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public void A0P() {
        AbstractServiceC24500xv abstractServiceC24500xv = ((AbstractC09830Mx) this).A01;
        Context applicationContext = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext);
        AbstractC33001b8.A00(applicationContext);
        this.A0D = C271918d.A00(32859);
        this.A0E = C271918d.A00(115482);
        this.A0I = C272118f.A02(230);
        this.A0J = AbstractC272018e.A0A(16945);
        this.A00 = C271818c.A00(65750);
        Context applicationContext2 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext2);
        this.A0B = new C27801Bb(applicationContext2, 65622);
        Context applicationContext3 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext3);
        this.A0C = new C27801Bb(applicationContext3, 65619);
        this.A0F = C271918d.A00(16420);
        this.A0G = C271918d.A00(16430);
        this.A0A = (C02P) C272118f.A01(131141);
        this.A01 = C271818c.A00(32856);
        this.A03 = C271918d.A00(67575);
        this.A02 = C271818c.A00(66952);
        HTL htl = (HTL) this.A0E.get();
        Context applicationContext4 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext4);
        this.A06 = htl.A17(applicationContext4, (C0K1) this.A0D.get());
        this.A08 = ((C1ZH) this.A0T.get()).A00("mqtt_instance");
        Context applicationContext5 = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext5);
        C0QE.A00(applicationContext5);
        super.A0P();
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate, com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public void A0R(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        try {
            printWriter.println("[ MqttService ]");
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("notificationCounter=");
            printWriter.println(AnonymousClass001.A0b(((C12A) super.A05.A05(C12A.class)).A01(AnonymousClass129.FbnsNotificationReceived), sbA0k));
        } catch (Exception unused) {
        }
        super.A0R(fileDescriptor, printWriter, strArr);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public C13P A0S() throws Exception {
        MqttServiceDelegate mqttServiceDelegate = A0V;
        if (mqttServiceDelegate != null) {
            mqttServiceDelegate.A0Y();
            ((C49Y) this.A0C.get()).Cus("ACTION_MQTT_FORCE_REBIND");
        }
        A0V = this;
        FbUserSession fbUserSessionA04 = C1BN.A04(FbInjector.A00());
        C27U c27u = (C27U) this.A0O.get();
        C0C8 c0c8 = C0C8.DISCONNECTED;
        long jA0E = C18P.A0E(this.A00);
        SLN sln = this.A05;
        c27u.A02(new C2j2(c0c8, jA0E, ((C13J) sln).A01, ((C13J) sln).A02, sln.A0k));
        C13P c13p = new C13P();
        this.A06.A00(((AbstractC09830Mx) this).A01, fbUserSessionA04, sln, super.A0D, c13p, C0RG.A00);
        return c13p;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public Integer A0U() {
        return C0RG.A00;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public String A0V() {
        return ((EnumC32881av) AbstractC272018e.A05(32858)).name();
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0Z() {
        super.A0Z();
        C27P c27p = (C27P) this.A0P.get();
        c27p.A02.execute(new RunnableC58882l3(c27p, new InterfaceC75913e9() { // from class: X.3TF
            @Override // p000X.InterfaceC75913e9
            public void DHZ(List list, List list2, boolean z) {
                this.A00.A05.A0N(list, list2, z);
            }
        }));
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0a() {
        super.A0a();
        HashSet hashSetA0y = C18N.A0y(this.A0I);
        hashSetA0y.addAll(this.A0J);
        SLN sln = this.A05;
        C58212jB c58212jB = (C58212jB) this.A0U.get();
        C255811u c255811u = super.A05;
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C0NH c0nh = (C0NH) this.A0Q.get();
        C255211o c255211o = super.A0E;
        C056602h c056602h = new C056602h(new C63462u4(this, 3));
        RealtimeSinceBootClock realtimeSinceBootClock = super.A03;
        C3CC c3cc = new C3CC();
        c3cc.A02 = sln;
        c3cc.A03 = c58212jB;
        c3cc.A05 = c255811u;
        c3cc.A08 = hashSetA0y;
        c3cc.A06 = immutableMap;
        c3cc.A04 = realtimeSinceBootClock;
        c3cc.A00 = c0nh;
        c3cc.A09 = c255211o;
        c3cc.A07 = new Random();
        c3cc.A01 = c056602h;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c3cc;
        Boolean bool = A0W;
        if (bool != null) {
            if (!bool.booleanValue()) {
                A0W = AnonymousClass001.A0K();
                return;
            }
            A0W = null;
            C255211o c255211o2 = super.A0E;
            String strA0Z = AbstractC10760Rg.A0Z(AbstractC260013k.A00(A0U()), ".SERVICE_DOUBLE_BOOTSTRAP");
            String strA0V = A0V();
            C072009u c072009u = C072009u.A00;
            c255211o2.A06(null, c072009u, c072009u, strA0Z, strA0V, null, 0L, super.A0A.get());
        }
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0b() {
        ((AtomicLong) ((AnonymousClass121) super.A05.A05(C12A.class)).A01(AnonymousClass129.FbnsNotificationDeliveryRetried)).addAndGet(((AbstractC259413e) this.A0R.get()).A01());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.3T1] */
    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0c() {
        if (this.A0A == C02P.A0Q) {
            InterfaceC257012g interfaceC257012g = new InterfaceC257012g() { // from class: X.3Te
                @Override // p000X.InterfaceC257012g
                public void Ble(boolean z) throws UnsupportedEncodingException {
                    SLN sln;
                    C14F c14f;
                    long j;
                    MqttServiceDelegate mqttServiceDelegate = this.A00;
                    if (!z || (c14f = (sln = mqttServiceDelegate.A05).A12) == null) {
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    synchronized (c14f) {
                        j = c14f.A0W;
                    }
                    if (jElapsedRealtime - j > 300000) {
                        sln.A0M(AnonymousClass000.A00(184));
                    }
                }
            };
            C256912f c256912f = super.A07;
            synchronized (c256912f) {
                boolean zEquals = c256912f.A02.getLooper().equals(Looper.myLooper());
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("ScreenStateListener registration should be called on MqttThread. Current Looper:");
                String strA0b = AnonymousClass001.A0b(Looper.myLooper(), sbA0k);
                if (!zEquals) {
                    Log.w(C254011b.class.getName(), strA0b);
                    if (!C254011b.A00) {
                        throw AnonymousClass001.A0J(strA0b);
                    }
                }
                c256912f.A04 = interfaceC257012g;
            }
        }
        this.A0H = new C4GU() { // from class: X.3T1
            @Override // p000X.C4GU
            public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) throws JSONException {
                FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
                MqttServiceDelegate mqttServiceDelegate = this.A00;
                if (((C32011Xq) mqttServiceDelegate.A02.get()).A01(fbUserSessionA06)) {
                    return;
                }
                boolean zA07 = ((C31951Xi) mqttServiceDelegate.A0M.get()).A07();
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    C08310Eq c08310EqA00 = C08310Eq.A00();
                    Long lA02 = zA07 ? c08310EqA00.A02(false) : c08310EqA00.A01();
                    if (lA02 != null) {
                        jSONObjectA15.put(TraceFieldType.RequestID, lA02);
                        jSONObjectA15.put("client_request_id", lA02);
                    }
                    jSONObjectA15.put("make_user_available_when_in_foreground", zA07);
                    mqttServiceDelegate.A05.A0L(C0RG.A00, "/set_client_settings", jSONObjectA15.toString());
                    ((C58162j1) mqttServiceDelegate.A0L.get()).A05(fbUserSessionA06, zA07);
                } catch (C14W | JSONException unused) {
                }
            }
        };
        ((C31951Xi) this.A0M.get()).A04(this.A0H);
        ((AbstractC259413e) this.A0R.get()).A03((Handler) this.A01.get());
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0d() {
        C31951Xi c31951Xi = (C31951Xi) this.A0M.get();
        C3T1 c3t1 = this.A0H;
        C11M.A01(c3t1);
        c31951Xi.A05(c3t1);
        this.A0H = null;
        AbstractC259413e abstractC259413e = (AbstractC259413e) this.A0R.get();
        BroadcastReceiver broadcastReceiver = abstractC259413e.A00;
        if (broadcastReceiver != null) {
            C071709r.A02.A07(broadcastReceiver, abstractC259413e.A04);
            abstractC259413e.A00 = null;
        }
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0f(long j, String str, boolean z) {
        if (str.startsWith("PUBLISH_")) {
            str = C0C5.A01(str.substring(8));
        }
        ((MqttStats) this.A0S.get()).A01(j, str, z);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0h(final C254511h c254511h, final Long l, final String str, final byte[] bArr, final int i, final long j) {
        if (l != null) {
            ((C5v7) this.A03.get()).A04(l.longValue(), "scheduleMqttMessageProcessing");
        }
        C18N.A14(A0X.contains(str) ? this.A0G : this.A0F).execute(new Runnable() { // from class: X.3aG
            public static final String __redex_internal_original_name = "MqttServiceDelegate$3";

            /* JADX WARN: Removed duplicated region for block: B:36:0x00f7  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x010f  */
            /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                Long l2 = l;
                if (l2 != null) {
                    ((C5v7) this.A02.A03.get()).A04(l2.longValue(), "pushHandlerExecutorServiceRun");
                }
                MqttServiceDelegate mqttServiceDelegate = this.A02;
                C3CC c3cc = mqttServiceDelegate.A04;
                String str2 = str;
                byte[] bArr2 = bArr;
                int i2 = i;
                long j2 = j;
                boolean z = false;
                try {
                } catch (Throwable th) {
                    C0M4 c0m4 = c3cc.A01;
                    if (c0m4 != null && l2 != null) {
                        ((C5v7) c0m4.get()).A0A(C0RG.A1O, th.getMessage(), l2.longValue());
                    }
                }
                if (str2.startsWith((String) C0C5.A00.get(116))) {
                    try {
                        c3cc.A02.A07(null, C0RG.A01, str2, bArr2);
                    } catch (C14W unused) {
                    }
                    z = true;
                    if (str2.startsWith(AnonymousClass000.A00(163))) {
                        Map map = ((C59155TjJ) mqttServiceDelegate.A0K.get()).A00;
                        map.get(str2);
                        map.size();
                    }
                    if (InterfaceC09660Lx.A00.contains(str2)) {
                        return;
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("publish_handled: topic=");
                    sbA0k.append(str2);
                    sbA0k.append(", msgId=");
                    sbA0k.append(i2);
                    sbA0k.append(", done=");
                    sbA0k.append(z);
                    ((MqttPushServiceDelegate) mqttServiceDelegate).A01.Bes(sbA0k.toString());
                    return;
                }
                C58212jB c58212jB = c3cc.A03;
                Intent intentA08 = AnonymousClass001.A08("com.facebook.push.mqtt.ACTION_MQTT_PUBLISH_ARRIVED");
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("topic_name", str2);
                bundleA0G.putByteArray("payload", bArr2);
                bundleA0G.putLong("received_time_ms", j2);
                intentA08.putExtras(bundleA0G);
                c58212jB.A01.Cur(intentA08);
                if (j2 > 0) {
                    ((AnonymousClass128) c3cc.A05.A05(AnonymousClass128.class)).A04(AnonymousClass127.StackReceivingLatencyMs, SystemClock.elapsedRealtime() - j2);
                    c3cc.A09.A0B(str2, SystemClock.elapsedRealtime() - j2);
                }
                Set<InterfaceC76233en> set = (Set) c3cc.A06.getOrDefault(str2, null);
                if (set == null) {
                    set = c3cc.A08;
                }
                int i3 = 0;
                for (InterfaceC76233en interfaceC76233en : set) {
                    try {
                        interfaceC76233en.onMessage(str2, bArr2, i2, j2, l2);
                        i3++;
                    } catch (Throwable th2) {
                        c3cc.A00.softReport("Error calling MQTT push handler", interfaceC76233en.getHandlerName(), th2);
                    }
                }
                if (i3 == set.size()) {
                    z = true;
                }
                if (z) {
                    if (str2.startsWith(AnonymousClass000.A00(163))) {
                    }
                }
                if (InterfaceC09660Lx.A00.contains(str2)) {
                }
            }
        });
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0j(C0C8 c0c8) {
        long jA0E = C18P.A0E(this.A00);
        SLN sln = this.A05;
        C2j2 c2j2 = new C2j2(c0c8, jA0E, ((C13J) sln).A01, ((C13J) sln).A02, sln.A0k);
        C1BN.A0D(FbInjector.A00());
        ((C27U) this.A0O.get()).A02(c2j2);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0k(C14S c14s) {
        if (c14s == C14S.FAILED_CONNECTION_REFUSED_NOT_AUTHORIZED) {
            ((C49Y) this.A0B.get()).Cur(AnonymousClass001.A08("ACTION_MQTT_NO_AUTH"));
        }
        AbstractC58892l4.A01();
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public void A0l(String str, String str2, Throwable th) {
        C18N.A0I(this.A0Q).softReport(str, str2, th);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttPushServiceDelegate
    public boolean A0m() {
        return super.A0m() && this.A06.A0R.Av8() != C0DL.A00;
    }

    @Override // p000X.AbstractC09830Mx, p000X.InterfaceC058803j
    public Object B80(Object obj) {
        return this.A0N.A00(obj);
    }

    @Override // p000X.AbstractC09830Mx, p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        this.A0N.A01(obj, obj2);
    }

    /* loaded from: classes11.dex */
    public final class MqttServiceStub extends Binder implements IInterface {
        public /* synthetic */ MqttServiceStub() {
            this();
            C0DX.A09(-1695710334, C0DX.A03(-1909732836));
            C0DX.A09(315583213, C0DX.A03(1531147230));
        }

        public static MqttPubAckCallback A00(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.push.mqtt.ipc.MqttPubAckCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof MqttPubAckCallback)) {
                return (MqttPubAckCallback) iInterfaceQueryLocalInterface;
            }
            MqttPubAckCallback$Stub$Proxy mqttPubAckCallback$Stub$Proxy = new MqttPubAckCallback$Stub$Proxy();
            int iA03 = C0DX.A03(-1433610503);
            mqttPubAckCallback$Stub$Proxy.A00 = iBinder;
            C0DX.A09(1738047632, iA03);
            return mqttPubAckCallback$Stub$Proxy;
        }

        public static MqttPublishListener A01(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.push.mqtt.ipc.MqttPublishListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof MqttPublishListener)) {
                return (MqttPublishListener) iInterfaceQueryLocalInterface;
            }
            MqttPublishListener$Stub$Proxy mqttPublishListener$Stub$Proxy = new MqttPublishListener$Stub$Proxy();
            int iA03 = C0DX.A03(902240915);
            mqttPublishListener$Stub$Proxy.A00 = iBinder;
            C0DX.A09(-801116874, iA03);
            return mqttPublishListener$Stub$Proxy;
        }

        private boolean A02(MqttPublishListener mqttPublishListener, String str, String str2, byte[] bArr, long j, long j2) throws RemoteException {
            C59156TjK c59156TjK;
            int iA03 = C0DX.A03(-1178593842);
            MqttServiceDelegate mqttServiceDelegate = MqttServiceDelegate.this;
            mqttServiceDelegate.A0N();
            try {
                if (InterfaceC09660Lx.A00.contains(str)) {
                    mqttServiceDelegate.A08.Bes(String.format(null, "publishAndWaitForAckWithRefCode/topic:%s/startTime:%d", str, Long.valueOf(j2)));
                }
                SLN sln = mqttServiceDelegate.A05;
                if (mqttPublishListener != null) {
                    c59156TjK = new C59156TjK();
                    c59156TjK.A00 = mqttPublishListener;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c59156TjK = null;
                }
                boolean zA0P = sln.A0P(c59156TjK, str, str2, bArr, j, j2);
                C0DX.A09(1403026246, iA03);
                return zA0P;
            } catch (C14W | InterruptedException | ExecutionException | TimeoutException e) {
                C18960nH.A0K("MqttService", "send/publish/exception; topic=%s", e, str);
                RemoteException remoteException = new RemoteException(e.toString());
                C0DX.A09(79939074, iA03);
                throw remoteException;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(-83868798, C0DX.A03(1162142793));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
        /* JADX WARN: Type inference failed for: r27v0, types: [android.os.Parcel] */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r7v28, types: [int] */
        /* JADX WARN: Type inference failed for: r7v41 */
        /* JADX WARN: Type inference failed for: r7v42 */
        /* JADX WARN: Type inference failed for: r7v43 */
        /* JADX WARN: Type inference failed for: r7v44 */
        /* JADX WARN: Type inference failed for: r7v50 */
        @Override // android.os.Binder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws ExecutionException, C14W, InterruptedException, TimeoutException, RemoteException {
            int i3;
            int iA03;
            int i4;
            int i5;
            C11L c11lA00;
            int iA032;
            int i6;
            C59156TjK c59156TjK;
            int iA033;
            String strA00;
            int i7;
            boolean zA02;
            ?? A02;
            int i8;
            int iA034 = C0DX.A03(1543883801);
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.push.mqtt.ipc.IMqttPushService");
                    switch (i) {
                        case 1:
                            iA03 = C0DX.A03(-742893031);
                            MqttServiceDelegate mqttServiceDelegate = MqttServiceDelegate.this;
                            mqttServiceDelegate.A0N();
                            C14F c14f = mqttServiceDelegate.A05.A12;
                            if (c14f != null) {
                                int i9 = c14f.A07() ? 1 : 0;
                                i5 = -1757913619;
                                i8 = i9;
                                C0DX.A09(i5, iA03);
                                A02 = i8;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -175619006;
                            }
                            C0DX.A09(i3, iA034);
                            return true;
                        case 2:
                            iA032 = C0DX.A03(1403771358);
                            MqttServiceDelegate mqttServiceDelegate2 = MqttServiceDelegate.this;
                            mqttServiceDelegate2.A0N();
                            C14F c14f2 = mqttServiceDelegate2.A05.A12;
                            if (c14f2 != null) {
                                boolean z = c14f2.A06();
                                i6 = -368352837;
                                zA02 = z;
                                C0DX.A09(i6, iA032);
                                A02 = zA02;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -175619006;
                            }
                            C0DX.A09(i3, iA034);
                            return true;
                        case 3:
                            long j = parcel.readLong();
                            iA032 = C0DX.A03(1622534981);
                            MqttServiceDelegate mqttServiceDelegate3 = MqttServiceDelegate.this;
                            mqttServiceDelegate3.A0N();
                            boolean zA0O = mqttServiceDelegate3.A05.A0O(j);
                            i6 = 577624417;
                            zA02 = zA0O;
                            C0DX.A09(i6, iA032);
                            A02 = zA02;
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -175619006;
                            C0DX.A09(i3, iA034);
                            return true;
                        case 4:
                            ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(SubscribeTopic.CREATOR);
                            int i10 = parcel.readInt();
                            iA032 = C0DX.A03(-1579533570);
                            MqttServiceDelegate mqttServiceDelegate4 = MqttServiceDelegate.this;
                            mqttServiceDelegate4.A0N();
                            i6 = -69300226;
                            zA02 = ((Handler) mqttServiceDelegate4.A01.get()).post(new RunnableC59692Tve(this, arrayListCreateTypedArrayList, i10));
                            C0DX.A09(i6, iA032);
                            A02 = zA02;
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -175619006;
                            C0DX.A09(i3, iA034);
                            return true;
                        case 5:
                            String string = parcel.readString();
                            byte[] bArrCreateByteArray = parcel.createByteArray();
                            int i11 = parcel.readInt();
                            MqttPublishListener mqttPublishListenerA01 = A01(parcel.readStrongBinder());
                            int iA035 = C0DX.A03(-213322418);
                            MqttServiceDelegate mqttServiceDelegate5 = MqttServiceDelegate.this;
                            mqttServiceDelegate5.A0N();
                            Integer numA01 = C0C1.A01(i11);
                            try {
                                SLN sln = mqttServiceDelegate5.A05;
                                if (mqttPublishListenerA01 != null) {
                                    c59156TjK = new C59156TjK();
                                    c59156TjK.A00 = mqttPublishListenerA01;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c59156TjK = null;
                                }
                                int iA07 = sln.A07(c59156TjK, numA01, string, bArrCreateByteArray);
                                C0DX.A09(1908662540, iA035);
                                A02 = iA07;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -175619006;
                                C0DX.A09(i3, iA034);
                                return true;
                            } catch (C14W e) {
                                RemoteException remoteException = new RemoteException(e.toString());
                                C0DX.A09(305815275, iA035);
                                throw remoteException;
                            }
                        case 6:
                            String string2 = parcel.readString();
                            byte[] bArrCreateByteArray2 = parcel.createByteArray();
                            long j2 = parcel.readLong();
                            MqttPublishListener mqttPublishListenerA012 = A01(parcel.readStrongBinder());
                            long j3 = parcel.readLong();
                            iA032 = C0DX.A03(620000905);
                            MqttServiceDelegate.this.A0N();
                            i6 = -309682564;
                            zA02 = A02(mqttPublishListenerA012, string2, null, bArrCreateByteArray2, j2, j3);
                            C0DX.A09(i6, iA032);
                            A02 = zA02;
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -175619006;
                            C0DX.A09(i3, iA034);
                            return true;
                        case 7:
                            A02 = A02(A01(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.createByteArray(), parcel.readLong(), parcel.readLong());
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -175619006;
                            C0DX.A09(i3, iA034);
                            return true;
                        case 8:
                            String string3 = parcel.readString();
                            byte[] bArrCreateByteArray3 = parcel.createByteArray();
                            int i12 = parcel.readInt();
                            MqttPubAckCallback mqttPubAckCallbackA00 = A00(parcel.readStrongBinder());
                            iA032 = C0DX.A03(785475179);
                            MqttServiceDelegate mqttServiceDelegate6 = MqttServiceDelegate.this;
                            mqttServiceDelegate6.A0N();
                            C11M.A01(string3);
                            C11M.A01(bArrCreateByteArray3);
                            Integer numValueOf = Integer.valueOf(i12);
                            C11M.A01(numValueOf);
                            C11M.A01(mqttPubAckCallbackA00);
                            try {
                                if (InterfaceC09660Lx.A00.contains(string3)) {
                                    mqttServiceDelegate6.A08.Bes(String.format(null, "publishWithPubAckCallbacks/topic:%s/qos:%d/len:%d", string3, numValueOf, Integer.valueOf(bArrCreateByteArray3.length)));
                                }
                                SLN sln2 = mqttServiceDelegate6.A05;
                                Integer numA012 = C0C1.A01(i12);
                                C14M c14m = new C14M();
                                C11M.A01(mqttPubAckCallbackA00);
                                c14m.A00 = mqttPubAckCallbackA00;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C11L c11lA0Q = sln2.A0Q(c14m, null, numA012, string3, null, bArrCreateByteArray3, sln2.A0F.A03().A0M, 0L);
                                i6 = 186644785;
                                zA02 = !c11lA0Q.A04() ? -1 : ((C13Q) c11lA0Q.A03()).B3N();
                                C0DX.A09(i6, iA032);
                                A02 = zA02;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -175619006;
                                C0DX.A09(i3, iA034);
                                return true;
                            } catch (C14W unused) {
                                RemoteException remoteException2 = new RemoteException();
                                C0DX.A09(-170857132, iA032);
                                throw remoteException2;
                            }
                        case 9:
                            String string4 = parcel.readString();
                            byte[] bArrCreateByteArray4 = parcel.createByteArray();
                            long j4 = parcel.readLong();
                            MqttPubAckCallback mqttPubAckCallbackA002 = A00(parcel.readStrongBinder());
                            iA03 = C0DX.A03(20769254);
                            MqttServiceDelegate mqttServiceDelegate7 = MqttServiceDelegate.this;
                            mqttServiceDelegate7.A0N();
                            SLN sln3 = mqttServiceDelegate7.A05;
                            C14M c14m2 = new C14M();
                            C11M.A01(mqttPubAckCallbackA002);
                            c14m2.A00 = mqttPubAckCallbackA002;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C14N c14n = new C14N();
                            int iB3N = -1;
                            iB3N = -1;
                            iB3N = -1;
                            iB3N = -1;
                            iB3N = -1;
                            iB3N = -1;
                            iB3N = -1;
                            C13Q c13q = null;
                            try {
                                c11lA00 = SLN.A00(sln3, null, c14n, C0RG.A01, string4, null, bArrCreateByteArray4, sln3.A0F.A03().A0M, 0, 0L);
                            } catch (C14W e2) {
                                e = e2;
                            } catch (InterruptedException e3) {
                                e = e3;
                            } catch (NullPointerException e4) {
                                e = e4;
                            } catch (ExecutionException e5) {
                                e = e5;
                            } catch (TimeoutException e6) {
                                e = e6;
                            }
                            if (!c11lA00.A04()) {
                                C14V c14v = c14n.A00;
                                if (c14v == null) {
                                    c14v = C14V.A0Z;
                                }
                                throw new C14W(c14v);
                            }
                            C13Q c13q2 = (C13Q) c11lA00.A03();
                            try {
                                c13q2.DLI(j4);
                                iB3N = c13q2.B3N();
                                c14m2.onSuccess(iB3N);
                                i4 = iB3N;
                            } catch (C14W | InterruptedException | NullPointerException | ExecutionException e7) {
                                e = e7;
                                c13q = c13q2;
                                C18960nH.A0K(sln3.A0d, "send/publishAndWaitWithPubAckCallbacks/failed; topic=%s, error=%s", e, string4, e.toString());
                                int iB3N2 = iB3N;
                                if (c13q != null) {
                                    iB3N2 = c13q.B3N();
                                }
                                C14V c14vA01 = c14n.A00;
                                if (c14vA01 == null) {
                                    c14vA01 = C14V.A00(e);
                                }
                                C14V c14v2 = C14V.A0Z;
                                if (c14vA01 == c14v2) {
                                    c14vA01 = sln3.A10 != null ? C14V.A01(((C14T) sln3.A10.first).name()) : c14v2;
                                }
                                c14m2.C4S(iB3N2, c14vA01.name());
                                i4 = iB3N2;
                                i5 = -2076392093;
                                i8 = i4;
                                C0DX.A09(i5, iA03);
                                A02 = i8;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -175619006;
                                C0DX.A09(i3, iA034);
                                return true;
                            } catch (TimeoutException e8) {
                                e = e8;
                                c13q = c13q2;
                                C18960nH.A0K(sln3.A0d, "send/publishAndWaitWithPubAckCallbacks/failed; topic=%s, error=timeoutException", e, string4);
                                int iB3N3 = iB3N;
                                if (c13q != null) {
                                    iB3N3 = c13q.B3N();
                                }
                                c14m2.CNA(iB3N3);
                                i4 = iB3N3;
                                i5 = -2076392093;
                                i8 = i4;
                                C0DX.A09(i5, iA03);
                                A02 = i8;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -175619006;
                                C0DX.A09(i3, iA034);
                                return true;
                            }
                            i5 = -2076392093;
                            i8 = i4;
                            C0DX.A09(i5, iA03);
                            A02 = i8;
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -175619006;
                            C0DX.A09(i3, iA034);
                            return true;
                        case 10:
                            iA033 = C0DX.A03(-1706368067);
                            MqttServiceDelegate mqttServiceDelegate8 = MqttServiceDelegate.this;
                            mqttServiceDelegate8.A0N();
                            C14F c14f3 = mqttServiceDelegate8.A05.A12;
                            strA00 = (c14f3 == null ? C0C8.DISCONNECTED : c14f3.A0d).name();
                            i7 = 418463291;
                            C0DX.A09(i7, iA033);
                            parcel2.writeNoException();
                            parcel2.writeString(strA00);
                            i3 = -175619006;
                            C0DX.A09(i3, iA034);
                            return true;
                        case 11:
                            iA033 = C0DX.A03(1108207001);
                            MqttServiceDelegate mqttServiceDelegate9 = MqttServiceDelegate.this;
                            mqttServiceDelegate9.A0N();
                            try {
                                C14F c14f4 = mqttServiceDelegate9.A05.A12;
                                long jElapsedRealtime = (c14f4 == null || !c14f4.A06()) ? 0L : SystemClock.elapsedRealtime() - c14f4.A0a;
                                C255811u c255811u = ((MqttPushServiceDelegate) mqttServiceDelegate9).A05;
                                try {
                                    strA00 = AbstractC255611s.A00(c255811u.A06.A00(true), (AnonymousClass122) c255811u.A05(AnonymousClass122.class), (AnonymousClass124) c255811u.A05(AnonymousClass124.class), C255811u.A00(c255811u), null, C255811u.A01(c255811u, jElapsedRealtime), (C12B) c255811u.A05(C12B.class), (C12C) c255811u.A05(C12C.class), true, false).toString();
                                } catch (JSONException e9) {
                                    AbstractC19000nL.A04("MqttHealthStats", "Failed to export MQTT health stats to JSON", e9);
                                    strA00 = "";
                                }
                                i7 = -1258936684;
                                C0DX.A09(i7, iA033);
                            } catch (Throwable th) {
                                strA00 = th.toString();
                                C0DX.A09(427612413, iA033);
                            }
                            parcel2.writeNoException();
                            parcel2.writeString(strA00);
                            i3 = -175619006;
                            C0DX.A09(i3, iA034);
                            return true;
                        case 12:
                            iA033 = C0DX.A03(851827694);
                            MqttServiceDelegate mqttServiceDelegate10 = MqttServiceDelegate.this;
                            mqttServiceDelegate10.A0N();
                            strA00 = AbstractC57659Ssg.A00(mqttServiceDelegate10.A06.A0L.A01());
                            i7 = 1130745762;
                            C0DX.A09(i7, iA033);
                            parcel2.writeNoException();
                            parcel2.writeString(strA00);
                            i3 = -175619006;
                            C0DX.A09(i3, iA034);
                            return true;
                    }
                }
                if (i == 1598968902) {
                    parcel2.writeString("com.facebook.push.mqtt.ipc.IMqttPushService");
                    i3 = 29913409;
                    C0DX.A09(i3, iA034);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(843190737, iA034);
            return zOnTransact;
        }

        public MqttServiceStub() {
            int iA03 = C0DX.A03(865785400);
            attachInterface(this, "com.facebook.push.mqtt.ipc.IMqttPushService");
            C0DX.A09(1835247252, iA03);
        }
    }
}
