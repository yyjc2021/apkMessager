package p000X;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.DeadSystemException;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Collections;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.14F */
/* loaded from: classes.dex */
public final class C14F {
    public int A00;
    public C11G A01;
    public C07840Cn A02;
    public RealtimeSinceBootClock A03;
    public C10l A04;
    public C10l A05;
    public C10l A06;
    public C254611i A07;
    public C254911l A08;
    public C255211o A09;
    public C255311p A0A;
    public C255811u A0B;
    public C256712d A0C;
    public C0K1 A0D;
    public AnonymousClass145 A0E;
    public AnonymousClass146 A0F;
    public InterfaceC261413y A0G;
    public C14H A0H;
    public C14L A0I;
    public C14Z A0J;
    public C15J A0K;
    public Long A0L;
    public List A0M;
    public Map A0N;
    public ExecutorService A0O;
    public AtomicInteger A0P;
    public AtomicReference A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public volatile long A0U;
    public volatile long A0V;
    public volatile long A0W;
    public volatile long A0X;
    public volatile long A0Y;
    public volatile long A0Z;
    public volatile long A0a;
    public volatile NetworkInfo A0b;
    public volatile C13H A0c;
    public volatile C0C8 A0d;
    public volatile String A0e;
    public volatile String A0f;
    public volatile Map A0g;
    public static final EnumSet A0h = EnumSet.of(C14E.ACKNOWLEDGED_DELIVERY, C14E.PROCESSING_LASTACTIVE_PRESENCEINFO, C14E.EXACT_KEEPALIVE, C14E.DELTA_SENT_MESSAGE_ENABLED, C14E.USE_THRIFT_FOR_INBOX, C14E.USE_ENUM_TOPIC);
    public static final AtomicInteger A0j = new AtomicInteger(1);
    public static final HashSet A0i = AnonymousClass001.A0y(new String[]{"/t_rtc", "/t_rtc_multi"});

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.14F) */
    public static synchronized Future A02(final C14F c14f, final C14P c14p, final C14T c14t, final Throwable th) {
        Future<?> futureSubmit;
        synchronized (c14f) {
            futureSubmit = c14f.A07() ? c14f.A0O.submit(new Runnable() { // from class: X.14D
                public static final String __redex_internal_original_name = "MqttClient$9";

                @Override // java.lang.Runnable
                public void run() {
                    C14F.A03(this.A00, c14p, c14t, th);
                }
            }) : C12S.A01;
        }
        return futureSubmit;
    }

    public synchronized void A04(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            C0C8 c0c8 = this.A0d;
            if (c0c8 != C0C8.CONNECTING && c0c8 != C0C8.CONNECT_SENT) {
                break;
            }
            long jElapsedRealtime2 = j - (SystemClock.elapsedRealtime() - jElapsedRealtime);
            if (jElapsedRealtime2 <= 0) {
                break;
            } else {
                wait(jElapsedRealtime2);
            }
        }
    }

    public synchronized void A05(final C254511h c254511h, final AnonymousClass132 anonymousClass132, final Integer num, final String str, final String str2, final byte[] bArr, final int i, final long j) {
        if (!A07()) {
            throw new C14W(C14V.A0Z);
        }
        this.A0O.execute(new Runnable() { // from class: X.14B
            public static final String __redex_internal_original_name = "MqttClient$7";

            /* JADX WARN: Code restructure failed: missing block: B:29:0x00ad, code lost:
            
                if (r0.equals(r12) == false) goto L30;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                C15J c15j;
                AtomicReference atomicReference;
                C13R c13r;
                C15J c15j2;
                C14F c14f = this;
                String str3 = str;
                byte[] bArr2 = bArr;
                int iA00 = C0C1.A00(num);
                int i2 = i;
                AnonymousClass132 anonymousClass1322 = anonymousClass132;
                long j2 = j;
                String str4 = str2;
                EnumSet enumSet = C14F.A0h;
                C11G c11g = c14f.A01;
                Object objBgf = c11g.Bgf(str3, bArr2);
                String str5 = null;
                try {
                    c14f.A04(c14f.A0I.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    if (!c14f.A06()) {
                        if (anonymousClass1322 != null) {
                            anonymousClass1322.C4Y(C14V.A0Z);
                        }
                        c11g.Bh6(false, "not_connected", objBgf);
                        return;
                    }
                    AnonymousClass156 anonymousClass156A00 = AnonymousClass155.A00(str3);
                    String str6 = anonymousClass156A00.A02;
                    String strA0Z = anonymousClass156A00.A03;
                    String str7 = anonymousClass156A00.A01;
                    if (!TextUtils.isEmpty(str7)) {
                        strA0Z = AbstractC10760Rg.A0Z("#", str7);
                    }
                    try {
                        if (!TextUtils.isEmpty(strA0Z) && (c15j2 = c14f.A0K) != null) {
                            if (iA00 == C0C1.A00(C0RG.A01)) {
                                c14f.A0g.put(Integer.valueOf(i2), strA0Z);
                            }
                            c15j2.A5Z(strA0Z, null, 30, 0);
                        }
                        c14f.A09.A0E(anonymousClass156A00.A03, anonymousClass156A00.A01, anonymousClass156A00.A00);
                        if ("/t_sm".equals(str6) && (atomicReference = c14f.A0Q) != null) {
                            Integer num2 = (Integer) atomicReference.get();
                            if (num2 == null || (r0 = String.valueOf(num2)) == null) {
                                if (str4 == null) {
                                }
                                C13H c13h = c14f.A0c;
                                if (c13h != null) {
                                    C14W c14w = new C14W(C14V.A0k);
                                    C13V c13v = c13h.A02.A0P;
                                    Map map = c13v.A05;
                                    synchronized (map) {
                                        c13r = (C13R) map.remove(Integer.valueOf(i2));
                                    }
                                    if (c13r != null) {
                                        c13r.A03(c14w);
                                        long j3 = c13r.A03.A0a;
                                        int i3 = c13r.A01;
                                        boolean z = c13r instanceof C259213c;
                                        if (z) {
                                            i3 = ((C259213c) c13r).A00;
                                        }
                                        c13v.A01.A0G("op_failed", c13r.A05, c14w, C0C1.A00(C0RG.A01), i2, i3, z ? ((C259213c) c13r).A01 : 0, j3);
                                    }
                                }
                                if (anonymousClass1322 != null) {
                                    anonymousClass1322.C4Y(C14V.A0k);
                                }
                                c11g.Bh6(false, "ref_code_expired", objBgf);
                                return;
                            }
                        }
                        c14f.A0G.CvS(str3, bArr2, iA00, i2);
                        if (j2 > 0) {
                            ((AnonymousClass128) c14f.A0B.A05(AnonymousClass128.class)).A04(AnonymousClass127.StackSendingLatencyMs, SystemClock.elapsedRealtime() - j2);
                        }
                        C13H c13h2 = c14f.A0c;
                        if (c13h2 != null) {
                            c13h2.A02.A06.post(new C13E(c13h2));
                        }
                        if (anonymousClass1322 != null) {
                            anonymousClass1322.CXd(SystemClock.elapsedRealtime());
                        }
                        c11g.Bh6(true, null, objBgf);
                    } catch (Throwable th) {
                        th = th;
                        str5 = strA0Z;
                        C14T c14tA01 = C14T.A01(th);
                        C14F.A03(c14f, C14P.PUBLISH, c14tA01, th);
                        if (anonymousClass1322 != null) {
                            C14V c14vA01 = C14V.A01(c14tA01.name());
                            if (!TextUtils.isEmpty(str5) && (c15j = c14f.A0K) != null) {
                                c15j.A5Z(str5, Collections.singletonList(Long.valueOf(c14vA01.ordinal() + 11000)), 27, 10);
                            }
                            anonymousClass1322.C4Y(c14vA01);
                        }
                        c11g.Bh6(false, AbstractC10760Rg.A1C("publish_exception:", th), objBgf);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0118 A[PHI: r12
      0x0118: PHI (r12v8 boolean) = (r12v7 boolean), (r12v12 boolean) binds: [B:134:0x0111, B:136:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C14F c14f, C14P c14p, C14T c14t, Throwable th) {
        C11L c11lA01;
        boolean zA04;
        InterfaceC09660Lx interfaceC09660Lx;
        String strValueOf;
        Intent intentA00;
        C18960nH.A0O("MqttClient", "connection/disconnecting; reason=%s, operation=%s", c14t, c14p);
        synchronized (c14f) {
            try {
                if (c14f.A07()) {
                    final C13H c13h = c14f.A0c;
                    c14f.A0G.AFC();
                    C255811u c255811u = c14f.A0B;
                    AnonymousClass121 anonymousClass121 = (AnonymousClass121) c255811u.A05(AnonymousClass122.class);
                    EnumC256311z enumC256311z = EnumC256311z.A06;
                    String strName = c14t.name();
                    anonymousClass121.A03(enumC256311z, strName);
                    C06W c06w = c255811u.A09;
                    String string = ((AnonymousClass121) c255811u.A05(AnonymousClass122.class)).A01(enumC256311z).toString();
                    C24750yX.A0G(string, 0);
                    List list = c06w.A01;
                    synchronized (list) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC09490Kz) it.next()).CGC(string);
                        }
                    }
                    c255811u.A06.A04.set(SystemClock.elapsedRealtime());
                    ((AtomicLong) ((AnonymousClass121) c255811u.A05(C12A.class)).A01(AnonymousClass129.MqttTotalDurationMs)).addAndGet(SystemClock.elapsedRealtime() - c14f.A0a);
                    C255211o c255211o = c14f.A09;
                    C11L c11lA00 = c14f.A00(c14f.A0V);
                    C11L c11lA002 = c14f.A00(c14f.A0Z);
                    C11L c11lA003 = c14f.A00(c14f.A0Y);
                    C11L c11lA004 = c14f.A00(c14f.A0X);
                    String string2 = c14t.toString();
                    C11M.A01(string2);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String string3 = c14p.toString();
                    C11M.A01(string3);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C11L c11lA005 = C11L.A00(th);
                    long j = c14f.A0a;
                    long jA00 = C256712d.A00(c14f.A0C);
                    NetworkInfo networkInfo = c14f.A0b;
                    C10l c10l = c14f.A05;
                    boolean zA00 = c10l == null ? false : C10l.A00(c10l);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("is_airplane_mode_on", String.valueOf(Settings.Global.getInt(c255211o.A03.getContentResolver(), "airplane_mode_on", 0) != 0));
                    try {
                        try {
                            intentA00 = C03Z.A00(null, c255211o.A08.A00, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                        } catch (RuntimeException e) {
                            if (!(e.getCause() instanceof DeadSystemException)) {
                                throw e;
                            }
                            c11lA01 = C072009u.A00;
                        }
                    } catch (IllegalArgumentException | SecurityException unused) {
                        c11lA01 = C072009u.A00;
                    }
                    if (intentA00 != null) {
                        int intExtra = intentA00.getIntExtra("status", -1);
                        boolean z = true;
                        boolean z2 = true;
                        if (intExtra != 2) {
                            z2 = false;
                            if (intExtra != 5) {
                                z = false;
                            }
                            int intExtra2 = intentA00.getIntExtra("level", -1);
                            int intExtra3 = intentA00.getIntExtra("scale", -1);
                            if (intExtra2 == -1 || intExtra3 == -1) {
                                C072009u c072009u = C072009u.A00;
                                C256412a c256412a = new C256412a();
                                c256412a.A01 = z2;
                                c256412a.A02 = z;
                                c256412a.A00 = c072009u;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c11lA01 = C11L.A01(c256412a);
                            } else {
                                C11N c11nA01 = C11L.A01(Integer.valueOf((int) ((intExtra2 / intExtra3) * 100.0f)));
                                C256412a c256412a2 = new C256412a();
                                c256412a2.A01 = z2;
                                c256412a2.A02 = z;
                                c256412a2.A00 = c11nA01;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c11lA01 = C11L.A01(c256412a2);
                            }
                        }
                        if (c11lA01.A04()) {
                            if (!((C256412a) c11lA01.A03()).A01 && !((C256412a) c11lA01.A03()).A02) {
                                strValueOf = ((C256412a) c11lA01.A03()).A00.A04() ? String.valueOf(((C256412a) c11lA01.A03()).A00.A03()) : "crg";
                            }
                            mapA0w.put("bat", strValueOf);
                        }
                        if (c11lA00.A04()) {
                            mapA0w.put("connected_duration_ms", c11lA00.A03().toString());
                        }
                        if (c11lA002.A04()) {
                            mapA0w.put("last_ping_ms_ago", c11lA002.A03().toString());
                        }
                        if (c11lA003.A04()) {
                            mapA0w.put("last_sent_ms_ago", c11lA003.A03().toString());
                        }
                        if (c11lA004.A04()) {
                            mapA0w.put("last_received_ms_ago", c11lA004.A03().toString());
                        }
                        mapA0w.put("reason", string2);
                        mapA0w.put("operation", string3);
                        zA04 = c11lA005.A04();
                        if (zA04) {
                            mapA0w.put("exception", AnonymousClass001.A0X(c11lA005.A03()));
                            mapA0w.put("error_message", ((Throwable) c11lA005.A03()).getMessage());
                        }
                        mapA0w.put("fs", String.valueOf(zA00));
                        mapA0w.put("mqtt_session_id", Long.toString(j));
                        C255211o.A05(mapA0w, jA00);
                        C255211o.A02(networkInfo, c255211o, mapA0w);
                        c255211o.A0H("mqtt_disconnection_on_failure", mapA0w);
                        interfaceC09660Lx = c255211o.A06;
                        if (interfaceC09660Lx != null) {
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            mapA0w2.put("reason", string2);
                            mapA0w2.put("operation", string3);
                            if (zA04) {
                                mapA0w2.put("exception", AnonymousClass001.A0X(c11lA005.A03()));
                            }
                            C255211o.A02(c255211o.A09.A03(), c255211o, mapA0w2);
                            interfaceC09660Lx.Beu("mqtt_disconnection_on_failure", mapA0w2);
                        }
                        if (c13h != null) {
                            C13J c13j = c13h.A02;
                            c13j.A0z = SystemClock.elapsedRealtime();
                            c13j.A10 = new Pair(c14t, c14p);
                            c13j.A06.post(new Runnable() { // from class: X.13D
                                public static final String __redex_internal_original_name = "FbnsConnectionManager$CallbackHandler$4";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C13H c13h2 = c13h;
                                    C13J c13j2 = c13h2.A02;
                                    C14F c14f2 = c13j2.A12;
                                    C14F c14f3 = c13h2.A00;
                                    if (c14f2 == c14f3) {
                                        C13J.A02(C072009u.A00, c13j2, C0RG.A01);
                                    } else if (c13j2.A13 == c14f3) {
                                        C13J.A03(c13j2);
                                    }
                                }
                            });
                            if (c14t == C14T.A0D || c14t == C14T.A0P) {
                                c13j.A06.post(new C13G(c13h, "Mqtt Unknown Exception", string2, th));
                            }
                            c14f.A0H.CG7();
                        }
                        c14f.A0J.C0p(c14f.A0a, strName);
                        c14f.A0V = Long.MAX_VALUE;
                        c14f.A0Z = Long.MAX_VALUE;
                        c14f.A0Y = Long.MAX_VALUE;
                        c14f.A0X = Long.MAX_VALUE;
                        c14f.A0W = Long.MAX_VALUE;
                    }
                    c11lA01 = C072009u.A00;
                    if (c11lA01.A04()) {
                    }
                    if (c11lA00.A04()) {
                    }
                    if (c11lA002.A04()) {
                    }
                    if (c11lA003.A04()) {
                    }
                    if (c11lA004.A04()) {
                    }
                    mapA0w.put("reason", string2);
                    mapA0w.put("operation", string3);
                    zA04 = c11lA005.A04();
                    if (zA04) {
                    }
                    mapA0w.put("fs", String.valueOf(zA00));
                    mapA0w.put("mqtt_session_id", Long.toString(j));
                    C255211o.A05(mapA0w, jA00);
                    C255211o.A02(networkInfo, c255211o, mapA0w);
                    c255211o.A0H("mqtt_disconnection_on_failure", mapA0w);
                    interfaceC09660Lx = c255211o.A06;
                    if (interfaceC09660Lx != null) {
                    }
                    if (c13h != null) {
                    }
                    c14f.A0J.C0p(c14f.A0a, strName);
                    c14f.A0V = Long.MAX_VALUE;
                    c14f.A0Z = Long.MAX_VALUE;
                    c14f.A0Y = Long.MAX_VALUE;
                    c14f.A0X = Long.MAX_VALUE;
                    c14f.A0W = Long.MAX_VALUE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean A06() {
        return this.A0d == C0C8.CONNECTED;
    }

    public boolean A07() {
        C0C8 c0c8 = this.A0d;
        return c0c8 == C0C8.CONNECTED || c0c8 == C0C8.CONNECTING || c0c8 == C0C8.CONNECT_SENT;
    }

    private C11L A00(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        return j > jElapsedRealtime ? C072009u.A00 : C11L.A01(Long.valueOf(jElapsedRealtime - j));
    }

    public static String A01(C14F c14f, long j) {
        C11L c11lA00 = c14f.A00(j);
        return c11lA00.A04() ? new Date(System.currentTimeMillis() - AnonymousClass001.A07(c11lA00.A03())).toString() : "N/A";
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[MqttClient (");
        C14L c14l = this.A0I;
        sbA0k.append(c14l.A0G);
        sbA0k.append(":");
        sbA0k.append(this.A00);
        if (c14l.A0U) {
            sbA0k.append(" +ssl");
        }
        sbA0k.append(") ");
        sbA0k.append(this.A0d);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
