package com.facebook.rti.mqtt.manager;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.facebook.acra.util.JavaProcFileReader;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.rti.mqtt.manager.MqttPushServiceDelegate;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import p000X.AbstractC07930Cw;
import p000X.AbstractC09830Mx;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19000nL;
import p000X.AbstractC254811k;
import p000X.AbstractC255611s;
import p000X.AbstractC260013k;
import p000X.AbstractServiceC24500xv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass122;
import p000X.AnonymousClass124;
import p000X.AnonymousClass126;
import p000X.C072009u;
import p000X.C07870Cq;
import p000X.C0C8;
import p000X.C0FG;
import p000X.C0Q1;
import p000X.C0RG;
import p000X.C11L;
import p000X.C11M;
import p000X.C11N;
import p000X.C11S;
import p000X.C12A;
import p000X.C12B;
import p000X.C12C;
import p000X.C12S;
import p000X.C12Z;
import p000X.C13I;
import p000X.C13J;
import p000X.C13P;
import p000X.C14F;
import p000X.C14K;
import p000X.C14S;
import p000X.C14T;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C254511h;
import p000X.C255211o;
import p000X.C255311p;
import p000X.C255811u;
import p000X.C256011w;
import p000X.C256712d;
import p000X.C256912f;
import p000X.C257812o;
import p000X.C258312t;
import p000X.C258512v;
import p000X.C259113b;
import p000X.EnumC255711t;
import p000X.InterfaceC09660Lx;
import p000X.InterfaceC257712n;

/* loaded from: classes.dex */
public abstract class MqttPushServiceDelegate extends MqttBackgroundServiceDelegate {
    public long A00;
    public InterfaceC09660Lx A01;
    public C07870Cq A02;
    public RealtimeSinceBootClock A03;
    public C255311p A04;
    public C255811u A05;
    public C256712d A06;
    public C256912f A07;
    public InterfaceC257712n A08;
    public C13J A09;
    public AtomicBoolean A0A;
    public C0C8 A0B;
    public C13P A0C;
    public final C13I A0D;
    public volatile C255211o A0E;

    public abstract C13P A0S();

    public abstract Integer A0U();

    public abstract String A0V();

    public abstract void A0b();

    public abstract void A0c();

    public abstract void A0d();

    public abstract void A0h(C254511h c254511h, Long l, String str, byte[] bArr, int i, long j);

    public abstract void A0j(C0C8 c0c8);

    public abstract void A0k(C14S c14s);

    public static String A00(MqttPushServiceDelegate mqttPushServiceDelegate) {
        long jElapsedRealtime;
        C14F c14f = mqttPushServiceDelegate.A09.A12;
        if (c14f == null || !c14f.A06()) {
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - c14f.A0a;
        }
        C255811u c255811u = mqttPushServiceDelegate.A05;
        AnonymousClass126 anonymousClass126A00 = C255811u.A00(c255811u);
        C12A c12aA01 = C255811u.A01(c255811u, jElapsedRealtime);
        AnonymousClass122 anonymousClass122 = (AnonymousClass122) c255811u.A05(AnonymousClass122.class);
        try {
            return AbstractC255611s.A00(c255811u.A06.A00(false), anonymousClass122, (AnonymousClass124) c255811u.A05(AnonymousClass124.class), anonymousClass126A00, null, c12aA01, (C12B) c255811u.A05(C12B.class), (C12C) c255811u.A05(C12C.class), true, false).toString(2);
        } catch (JSONException e) {
            AbstractC19000nL.A04("MqttHealthStats", "Failed to export MQTT health stats to JSON with indent", e);
            return "";
        }
    }

    public static void A01(MqttPushServiceDelegate mqttPushServiceDelegate) {
        C0C8 c0c8;
        C14F c14f = mqttPushServiceDelegate.A09.A12;
        if (c14f == null) {
            c0c8 = C0C8.DISCONNECTED;
        } else {
            c0c8 = c14f.A0d;
            if (c0c8 == null) {
                return;
            }
        }
        C0C8 c0c82 = mqttPushServiceDelegate.A0B;
        if (c0c8 != c0c82) {
            mqttPushServiceDelegate.A01.Bes(AbstractC10760Rg.A0L(c0c8, "[state_machine] ", c0c82.toString(), JavaProcFileReader.LS_SYMLINK_ARROW));
            mqttPushServiceDelegate.A0B = c0c8;
            mqttPushServiceDelegate.A04.A01(c0c8.name());
            mqttPushServiceDelegate.A0j(c0c8);
        }
    }

    @Override // com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate, p000X.AbstractC09830Mx
    public void A0E() {
        if (this.A0E != null) {
            C255211o c255211o = this.A0E;
            String strA0Z = AbstractC10760Rg.A0Z(AbstractC260013k.A00(A0U()), ".SERVICE_ON_DESTROY");
            String strA0V = A0V();
            C072009u c072009u = C072009u.A00;
            c255211o.A06(null, c072009u, c072009u, strA0Z, strA0V, null, 0L, this.A0A.get());
        }
        super.A0E();
    }

    @Override // com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public Looper A0M() {
        return null;
    }

    @Override // com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public void A0O() {
        C255211o c255211o = this.A0E;
        String strA0Z = AbstractC10760Rg.A0Z(AbstractC260013k.A00(A0U()), ".SERVICE_DESTROY");
        String strA0V = A0V();
        C072009u c072009u = C072009u.A00;
        boolean z = this.A0A.get();
        c255211o.A06(this.A06.A03(), c072009u, c072009u, strA0Z, strA0V, null, C256712d.A00(this.A06), z);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("event", "doDestroy");
        mapA0w.put("pid", String.valueOf(Process.myPid()));
        this.A01.Beu("life_cycle", mapA0w);
        this.A01.D58(null);
        A0Y();
    }

    @Override // com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public void A0P() {
        C11M.A02(AnonymousClass001.A1T(this.A0C));
        this.A0C = A0S();
        A0a();
        A0Z();
        this.A01.D58(new C0FG(this));
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("event", "doCreate");
        mapA0w.put("pid", String.valueOf(Process.myPid()));
        this.A01.Beu("life_cycle", mapA0w);
        C255211o c255211o = this.A0E;
        String strA0Z = AbstractC10760Rg.A0Z(AbstractC260013k.A00(A0U()), ".SERVICE_CREATE");
        String strA0V = A0V();
        C072009u c072009u = C072009u.A00;
        boolean z = this.A0A.get();
        c255211o.A06(this.A06.A03(), c072009u, c072009u, strA0Z, strA0V, null, C256712d.A00(this.A06), z);
    }

    @Override // com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    public void A0R(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        try {
            printWriter.println("[ MqttPushService ]");
            AbstractC10760Rg.A1E(printWriter, "persistence=", A0V());
            long j = this.A09.A04;
            AbstractC10760Rg.A1E(printWriter, "networkChangedTime=", j > 0 ? new Date(j).toString() : String.valueOf(j));
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("subscribedTopics=");
            printWriter.println(AnonymousClass001.A0b(this.A09.A09(), sbA0k));
            if (!this.A0C.A06.A02) {
                return;
            }
            this.A09.A0H(printWriter);
            printWriter.println("[ MqttHealthStats ]");
            printWriter.println(A00(this));
        } catch (Exception unused) {
        }
    }

    public C0Q1 A0T(Intent intent, int i, int i2) {
        String action;
        C259113b c259113b = new C259113b();
        AbstractServiceC24500xv abstractServiceC24500xv = ((AbstractC09830Mx) this).A01;
        Context applicationContext = abstractServiceC24500xv.getApplicationContext();
        C24750yX.A0C(applicationContext);
        C0Q1 c0q1A00 = c259113b.A00(applicationContext, this.A02);
        if (intent != null) {
            if (intent.hasExtra("caller")) {
                c0q1A00.A03 = intent.getStringExtra("caller");
            }
            if (intent.hasExtra("EXPIRED_SESSION")) {
                c0q1A00.A00 = intent.getLongExtra("EXPIRED_SESSION", 0L);
            }
            if (intent.hasExtra("DELIVERY_RETRY_INTERVAL")) {
                Integer numValueOf = Integer.valueOf(intent.getIntExtra("DELIVERY_RETRY_INTERVAL", MapboxConstants.ANIMATION_DURATION));
                if (!numValueOf.equals(c0q1A00.A02)) {
                    c0q1A00.A02 = numValueOf;
                    Context applicationContext2 = abstractServiceC24500xv.getApplicationContext();
                    C24750yX.A0C(applicationContext2);
                    C11S c11sAQE = AbstractC07930Cw.A00(applicationContext2, this.A02, C0RG.A05).AQE();
                    Integer num = c0q1A00.A02;
                    if (num != null) {
                        c11sAQE.Ck9("DELIVERY_RETRY_INTERVAL", num.intValue());
                        c11sAQE.AGx();
                    }
                }
            }
            action = intent.getAction();
        } else {
            action = "NULL";
        }
        Integer numValueOf2 = Integer.valueOf(i);
        Integer numValueOf3 = Integer.valueOf(i2);
        C255211o c255211o = this.A0E;
        String strA0b = AbstractC10760Rg.A0b(AbstractC260013k.A00(A0U()), action, '.');
        String strA0V = A0V();
        String str = c0q1A00.A03;
        C11N c11nA01 = C11L.A01(numValueOf2);
        C11N c11nA012 = C11L.A01(numValueOf3);
        boolean z = this.A0A.get();
        c255211o.A06(this.A06.A03(), c11nA01, c11nA012, strA0b, strA0V, str, C256712d.A00(this.A06), z);
        return c0q1A00;
    }

    public Future A0W(C14T c14t) {
        C12S c12s = C12S.A01;
        if (!this.A0A.getAndSet(false)) {
            C18960nH.A0F("MqttPushService", "service/stop/inactive_connection");
            return c12s;
        }
        A0d();
        this.A09.A0E();
        Future futureA0B = this.A09.A0B(c14t);
        A01(this);
        return futureA0B;
    }

    public void A0X() {
    }

    public void A0Y() {
        if (this.A0A.get()) {
            A0W(C14T.A0L);
        }
        C13J c13j = this.A09;
        if (c13j != null) {
            c13j.A0B(C14T.A0L);
        }
        C13P c13p = this.A0C;
        if (c13p == null || c13p.A0V) {
            return;
        }
        c13p.A0V = true;
        C258512v c258512v = c13p.A0L;
        if (c258512v != null) {
            synchronized (c258512v) {
                c258512v.A00();
                if (c258512v.A0B) {
                    c258512v.A0B = !c258512v.A07.A07(c258512v.A03, c258512v.A04);
                }
            }
        }
        C256712d c256712d = c13p.A0H;
        if (c256712d != null) {
            synchronized (c256712d) {
                try {
                    c256712d.A01.unregisterReceiver(c256712d.A00);
                } catch (IllegalArgumentException e) {
                    C18960nH.A0R("MqttNetworkManager", e, "Failed to unregister broadcast receiver");
                }
            }
        }
        C12Z c12z = c13p.A0F;
        if (c12z != null) {
            c12z.shutdown();
        }
        C258312t c258312t = c13p.A0K;
        if (c258312t != null) {
            c258312t.A04();
        }
        C256912f c256912f = c13p.A0I;
        if (c256912f != null) {
            synchronized (c256912f) {
                try {
                    c256912f.A01.unregisterReceiver(c256912f.A00);
                } catch (IllegalArgumentException e2) {
                    C18960nH.A0R("ScreenPowerState", e2, "Failed to unregister broadcast receiver");
                }
                c256912f.A06.set(null);
            }
        }
    }

    public void A0Z() {
        C255811u c255811u = this.A05;
        EnumC255711t enumC255711t = EnumC255711t.A01;
        C255811u.A04(enumC255711t, c255811u).set(SystemClock.elapsedRealtime());
    }

    public void A0a() {
        C13P c13p = this.A0C;
        C13J c13j = c13p.A0N;
        C256712d c256712d = c13p.A0H;
        C257812o c257812o = c13p.A0J;
        RealtimeSinceBootClock realtimeSinceBootClock = c13p.A04;
        C255211o c255211o = c13p.A0A;
        C255811u c255811u = c13p.A0C;
        C256912f c256912f = c13p.A0I;
        C255311p c255311p = c13p.A0B;
        InterfaceC09660Lx interfaceC09660Lx = c13p.A02;
        C07870Cq c07870Cq = c13p.A03;
        this.A09 = c13j;
        this.A06 = c256712d;
        this.A08 = c257812o;
        this.A03 = realtimeSinceBootClock;
        this.A0E = c255211o;
        this.A05 = c255811u;
        this.A07 = c256912f;
        this.A04 = c255311p;
        this.A01 = interfaceC09660Lx;
        this.A02 = c07870Cq;
    }

    public void A0i(C0Q1 c0q1, Integer num) {
        if (!this.A0A.getAndSet(true)) {
            Integer num2 = c0q1.A02;
            if (num2 != null) {
                A0e(num2.intValue());
            }
            C255811u c255811u = this.A05;
            String strA00 = AbstractC254811k.A00(num);
            C256011w c256011w = c255811u.A06;
            if (c256011w.A07 == null) {
                c256011w.A07 = strA00;
                c256011w.A06.set(SystemClock.elapsedRealtime());
                c256011w.A04.set(SystemClock.elapsedRealtime());
            }
            A0c();
            this.A09.A0D();
        }
        String str = c0q1.A03;
        C13J c13j = this.A09;
        if (str == null) {
            str = "MqttPushService";
        }
        c13j.A0K(num, str);
    }

    public boolean A0m() {
        if (!this.A0A.get()) {
            this.A01.Bes("MqttPushService/not_started");
            return false;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        if (this.A08.D7O(mapA0w)) {
            return true;
        }
        this.A01.Beu("MqttPushService/should_not_connect", mapA0w);
        return false;
    }

    public MqttPushServiceDelegate(AbstractServiceC24500xv abstractServiceC24500xv) {
        super(abstractServiceC24500xv);
        this.A0A = new AtomicBoolean(false);
        this.A0B = C0C8.DISCONNECTED;
        this.A0D = new C13I() { // from class: X.13a
            @Override // p000X.C13I
            public void AS9(String str, String str2, Throwable th) {
                this.A00.A0l(str, str2, th);
            }

            @Override // p000X.C13I
            public void BxV() {
                MqttPushServiceDelegate.A01(this.A00);
            }

            @Override // p000X.C13I
            public void BxX() {
                MqttPushServiceDelegate mqttPushServiceDelegate = this.A00;
                mqttPushServiceDelegate.A00 = SystemClock.elapsedRealtime();
                MqttPushServiceDelegate.A01(mqttPushServiceDelegate);
            }

            @Override // p000X.C13I
            public void Bxd(C11L c11l) {
                MqttPushServiceDelegate mqttPushServiceDelegate = this.A00;
                if (c11l.A04()) {
                    mqttPushServiceDelegate.A0k((C14S) c11l.A03());
                }
                MqttPushServiceDelegate.A01(mqttPushServiceDelegate);
            }

            @Override // p000X.C13I
            public void Byw() {
                this.A00.A0X();
            }

            @Override // p000X.C13I
            public void CFC() {
                this.A00.A0b();
            }

            @Override // p000X.C13I
            public void CNF(C254511h c254511h, Long l, String str, byte[] bArr, int i, long j) {
                this.A00.A0h(c254511h, l, str, bArr, i, j);
            }

            @Override // p000X.C13I
            public void Cqa(long j, String str, boolean z) {
                this.A00.A0f(j, str, z);
            }

            @Override // p000X.C13I
            public boolean D7N() {
                return this.A00.A0m();
            }

            @Override // p000X.C13I
            public void onConnectSent() {
                MqttPushServiceDelegate.A01(this.A00);
            }

            @Override // p000X.C13I
            public void Bvj(Throwable th) {
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0019  */
    @Override // com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0Q(int i, int i2, Intent intent) throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
        String str;
        String stringExtra;
        boolean zA1W;
        Integer num;
        C14F c14f;
        C14F c14f2;
        long j;
        Integer num2;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (intent != null) {
            mapA0w.put("action", intent.getAction());
            str = "caller";
            stringExtra = intent.getStringExtra("caller");
            if (stringExtra != null) {
            }
            this.A01.Beu("start_command", mapA0w);
            if (!A0n(intent)) {
                intent = null;
            }
            C0Q1 c0q1A0T = A0T(intent, i, i2);
            if (intent == null) {
                zA1W = false;
                if (!this.A0A.get()) {
                    if (zA1W) {
                        num = C0RG.A08;
                    } else {
                        if (A0m() && (c14f = this.A09.A12) != null && c14f.A06()) {
                            if (intent == null || !AnonymousClass001.A1W("Orca.PERSISTENT_KICK", intent)) {
                                return;
                            }
                            C13J c13j = this.A09;
                            String str2 = c0q1A0T.A03;
                            int i3 = c13j.A0F.A03().A0G;
                            if (i3 < 0 || (c14f2 = c13j.A12) == null) {
                                return;
                            }
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            synchronized (c14f2) {
                                j = c14f2.A0W;
                            }
                            if (jElapsedRealtime - j > i3 * 1000) {
                                c13j.A0M(str2);
                                return;
                            }
                            return;
                        }
                        num = C0RG.A0C;
                    }
                    String str3 = c0q1A0T.A03;
                    C13J c13j2 = this.A09;
                    if (str3 == null) {
                        str3 = "MqttPushService";
                    }
                    c13j2.A0K(num, str3);
                    return;
                }
                num2 = intent == null ? C0RG.A01 : C0RG.A0C;
            } else if (AnonymousClass001.A1W("Orca.PERSISTENT_KICK", intent) || AnonymousClass001.A1W("Orca.FORCE_KICK", intent) || AnonymousClass001.A1W("Orca.PERSISTENT_KICK_SKIP_PING", intent)) {
                if (intent.getAction() != null) {
                    zA1W = AnonymousClass001.A1W("Orca.FORCE_KICK", intent);
                }
                if (!this.A0A.get()) {
                }
            } else {
                String action = intent.getAction();
                if ("Orca.STOP".equals(action)) {
                    A0W(C14T.A0M);
                    ((AbstractC09830Mx) this).A01.A05();
                    return;
                }
                if (!"Orca.START".equals(action)) {
                    if (!"Orca.EXPIRE_CONNECTION".equals(action)) {
                        A0g(intent, c0q1A0T);
                        return;
                    }
                    C13J c13j3 = this.A09;
                    long j2 = c0q1A0T.A00;
                    C14F c14f3 = c13j3.A12;
                    C255811u c255811u = c13j3.A0E;
                    Integer num3 = C0RG.A0j;
                    c255811u.A0F = num3;
                    if (c14f3 == null || c14f3.A0a != j2) {
                        c13j3.A0J(num3);
                        return;
                    } else {
                        c13j3.A0A(c14f3, C14T.A04, C0RG.A0Y);
                        C13J.A04(c13j3);
                        return;
                    }
                }
                num2 = C0RG.A00;
            }
            A0i(c0q1A0T, num2);
        }
        str = "intent";
        stringExtra = null;
        mapA0w.put(str, stringExtra);
        this.A01.Beu("start_command", mapA0w);
        if (!A0n(intent)) {
        }
        C0Q1 c0q1A0T2 = A0T(intent, i, i2);
        if (intent == null) {
        }
        A0i(c0q1A0T2, num2);
    }

    public void A0f(long j, String str, boolean z) {
    }

    public void A0l(String str, String str2, Throwable th) {
    }

    public void A0e(int i) {
    }

    public void A0g(Intent intent, C0Q1 c0q1) {
    }

    public boolean A0n(Intent intent) {
        return true;
    }
}
