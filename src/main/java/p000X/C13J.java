package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.13J */
/* loaded from: classes.dex */
public class C13J {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Context A05;
    public Handler A06;
    public C11L A07;
    public C07840Cn A08;
    public InterfaceC09660Lx A09;
    public RealtimeSinceBootClock A0A;
    public C254611i A0B;
    public C254711j A0C;
    public C255211o A0D;
    public C255811u A0E;
    public C0NB A0F;
    public InterfaceC256612c A0G;
    public C256712d A0H;
    public C06W A0I;
    public C0K1 A0J;
    public C258312t A0K;
    public InterfaceC258412u A0L;
    public C258512v A0M;
    public C13I A0N;
    public C13M A0O;
    public C13V A0P;
    public C260113l A0Q;
    public C07910Cu A0R;
    public C0KY A0S;
    public AnonymousClass130 A0T;
    public AnonymousClass132 A0U;
    public C15A A0V;
    public C15N A0W;
    public AnonymousClass165 A0X;
    public Object A0Y;
    public Runnable A0Z;
    public Runnable A0a;
    public Runnable A0b;
    public Runnable A0c;
    public String A0d = "FbnsConnectionManager";
    public String A0e;
    public Map A0f;
    public Executor A0g;
    public AtomicBoolean A0h;
    public AtomicInteger A0i;
    public AtomicLong A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public long A0v;
    public BroadcastReceiver A0w;
    public BroadcastReceiver A0x;
    public Method A0y;
    public volatile long A0z;
    public volatile Pair A10;
    public volatile C07780Cf A11;
    public volatile C14F A12;
    public volatile C14F A13;
    public volatile C14H A14;
    public volatile long A15;

    public static void A05(C13J c13j, final C14F c14f) {
        if (c14f == null || !c14f.A06()) {
            return;
        }
        AnonymousClass130 anonymousClass130 = c13j.A0T;
        C13V c13v = c13j.A0P;
        if (anonymousClass130 != null) {
            c13v.A01(c14f, c13j.A0T, EnumC262814n.PINGRESP, "callPing", -1, c13j.A0F.A03().A0M);
        } else {
            c13v.A02(c14f, EnumC262814n.PINGRESP, "callPing", -1, c13j.A0F.A03().A0M);
        }
        synchronized (c14f) {
            if (!c14f.A06()) {
                throw new C14W(C14V.A0Z);
            }
            c14f.A0O.execute(new Runnable() { // from class: X.14C
                public static final String __redex_internal_original_name = "MqttClient$8";

                @Override // java.lang.Runnable
                public void run() {
                    C14F c14f2 = c14f;
                    EnumSet enumSet = C14F.A0h;
                    try {
                        if (c14f2.A06()) {
                            c14f2.A0G.CvO();
                            c14f2.A0Z = SystemClock.elapsedRealtime();
                        }
                    } catch (Throwable th) {
                        C14F.A03(c14f2, C14P.PING, C14T.A01(th), th);
                    }
                }
            });
        }
    }

    public int A07(AnonymousClass132 anonymousClass132, Integer num, String str, byte[] bArr) throws C14W {
        C11L c11lA0Q = A0Q(null, anonymousClass132, num, str, null, bArr, this.A0F.A03().A0M, 0L);
        if (c11lA0Q.A04()) {
            return ((C13Q) c11lA0Q.A03()).B3N();
        }
        return -1;
    }

    public Future A0A(C14F c14f, C14T c14t, Integer num) {
        boolean z;
        synchronized (this) {
            if (this.A12 == c14f) {
                this.A12 = null;
            }
        }
        Future futureA02 = C12S.A01;
        if (c14f != null) {
            z = c14f.A0d == C0C8.DISCONNECTED;
            c14f.A0c = null;
            synchronized (c14f) {
                futureA02 = C14F.A02(c14f, C14P.DISCONNECT, c14t, null);
            }
            this.A02 = System.currentTimeMillis();
        } else {
            z = false;
        }
        if (z) {
            this.A0N.Bxd(C072009u.A00);
            return futureA02;
        }
        A02(C072009u.A00, this, num);
        return futureA02;
    }

    public void A0F() {
        synchronized (this.A0f) {
            final Pair pairA00 = A00(null, null);
            if (pairA00 != null) {
                this.A0g.execute(new Runnable() { // from class: X.138
                    public static final String __redex_internal_original_name = "FbnsConnectionManager$9";

                    @Override // java.lang.Runnable
                    public void run() {
                        C13J c13j = this;
                        Pair pair = pairA00;
                        c13j.A0X((List) pair.first);
                        c13j.A0Y((List) pair.second);
                    }
                });
            }
        }
    }

    public void A0L(Integer num, String str, String str2) throws C14W {
        try {
            A07(null, num, str, str2.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            throw AnonymousClass001.A0T("UTF-8 not supported");
        }
    }

    public void A0N(List list, List list2, boolean z) {
        boolean z2;
        Boolean boolValueOf;
        synchronized (this.A0Y) {
            boolean zCompareAndSet = this.A0h.compareAndSet(!z, z);
            if (zCompareAndSet) {
                A0G();
                C14F c14f = this.A12;
                if (c14f != null) {
                    synchronized (c14f) {
                        try {
                            c14f.A0G.CzF(z);
                        } finally {
                        }
                    }
                }
            }
            if (z) {
                z2 = this.A0o;
            } else if (this.A0n) {
            }
            Integer numValueOf = null;
            if (zCompareAndSet) {
                boolValueOf = Boolean.valueOf(z);
                boolean z3 = this.A0h.get();
                InterfaceC258412u interfaceC258412u = this.A0L;
                numValueOf = Integer.valueOf(z3 ? interfaceC258412u.ApR() : interfaceC258412u.Aar());
            } else {
                boolValueOf = null;
            }
            synchronized (this.A0f) {
                try {
                    Pair pairA00 = A00(list, list2);
                    if (boolValueOf != null || numValueOf != null || pairA00 != null) {
                        this.A0g.execute(new AnonymousClass135(pairA00, this, boolValueOf, numValueOf, z2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean A0O(long j) throws ExecutionException, InterruptedException, TimeoutException {
        Future<?> futureSubmit;
        boolean zA06 = false;
        try {
            C14F c14f = this.A12;
            if (c14f == null || !c14f.A07()) {
                A0G();
                this.A0E.A0F = C0RG.A0u;
                C15N c15n = this.A0W;
                Handler handler = c15n.A02;
                if (handler == null || handler.getLooper().getThread() != Thread.currentThread()) {
                    futureSubmit = c15n.A0C.submit(c15n.A0B);
                } else {
                    c15n.A0B.run();
                    futureSubmit = C12S.A01;
                }
                if (futureSubmit != null) {
                    futureSubmit.get(j, TimeUnit.MILLISECONDS);
                }
            }
            C14F c14f2 = this.A12;
            if (c14f2 != null) {
                if (c14f2.A06()) {
                    return true;
                }
                c14f2.A04(j);
                zA06 = c14f2.A06();
                return zA06;
            }
        } catch (InterruptedException unused) {
            C18960nH.A0F(this.A0d, "exception/connect_interrupted");
            AnonymousClass001.A16();
        } catch (CancellationException | TimeoutException unused2) {
            return zA06;
        } catch (ExecutionException e) {
            C18960nH.A0R(this.A0d, e, "exception/execution_exception");
            return zA06;
        }
        return zA06;
    }

    public boolean A0X(final List list) {
        final C14F c14f;
        if (list == null || list.isEmpty() || (c14f = this.A12) == null || !c14f.A07()) {
            return false;
        }
        try {
            final int andIncrement = C14F.A0j.getAndIncrement() & 65535;
            this.A0P.A02(c14f, EnumC262814n.SUBACK, "callSub", andIncrement, this.A0F.A03().A0M);
            synchronized (c14f) {
                if (!c14f.A07()) {
                    throw new C14W(C14V.A0Z);
                }
                c14f.A0O.execute(new Runnable() { // from class: X.149
                    public static final String __redex_internal_original_name = "MqttClient$5";

                    @Override // java.lang.Runnable
                    public void run() {
                        C14F c14f2 = c14f;
                        List list2 = list;
                        int i = andIncrement;
                        EnumSet enumSet = C14F.A0h;
                        try {
                            c14f2.A04(c14f2.A0I.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                            if (c14f2.A06()) {
                                c14f2.A0G.Cva(list2, i);
                                c14f2.A0H.CaO(list2, i);
                                C13H c13h = c14f2.A0c;
                                if (c13h != null) {
                                    c13h.A02.A06.post(new C13E(c13h));
                                }
                            }
                        } catch (Throwable th) {
                            C14F.A03(c14f2, C14P.SUBSCRIBE, C14T.A01(th), th);
                        }
                    }
                });
            }
            return true;
        } catch (C14W e) {
            C18960nH.A0R(this.A0d, e, "exception/subscribe");
            A0A(c14f, C14T.A0J, C0RG.A01);
            return false;
        }
    }

    public boolean A0Y(final List list) {
        final C14F c14f;
        if (list == null || list.isEmpty() || (c14f = this.A12) == null || !c14f.A07()) {
            return false;
        }
        try {
            final int andIncrement = C14F.A0j.getAndIncrement() & 65535;
            this.A0P.A02(c14f, EnumC262814n.UNSUBACK, "callUnSub", andIncrement, this.A0F.A03().A0M);
            synchronized (c14f) {
                if (!c14f.A07()) {
                    throw new C14W(C14V.A0Z);
                }
                c14f.A0O.execute(new Runnable() { // from class: X.14A
                    public static final String __redex_internal_original_name = "MqttClient$6";

                    @Override // java.lang.Runnable
                    public void run() {
                        C14F c14f2 = c14f;
                        List list2 = list;
                        int i = andIncrement;
                        EnumSet enumSet = C14F.A0h;
                        try {
                            c14f2.A04(c14f2.A0I.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                            if (c14f2.A06()) {
                                InterfaceC261413y interfaceC261413y = c14f2.A0G;
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    arrayListA0t.add(((SubscribeTopic) it.next()).A01);
                                }
                                interfaceC261413y.Cvd(arrayListA0t, i);
                                c14f2.A0H.CaP(list2, i);
                                C13H c13h = c14f2.A0c;
                                if (c13h != null) {
                                    c13h.A02.A06.post(new C13E(c13h));
                                }
                            }
                        } catch (Throwable th) {
                            C14F.A03(c14f2, C14P.UNSUBSCRIBE, C14T.A01(th), th);
                        }
                    }
                });
            }
            return true;
        } catch (C14W e) {
            C18960nH.A0R(this.A0d, e, "exception/unsubscribe");
            A0A(c14f, C14T.A0J, C0RG.A01);
            return false;
        }
    }

    private Pair A00(List list, List list2) {
        ArrayList arrayListA0t;
        ArrayList arrayListA0t2;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SubscribeTopic subscribeTopic = (SubscribeTopic) it.next();
                Map map = this.A0f;
                String str = subscribeTopic.A01;
                if (!map.containsKey(str)) {
                    map.put(str, subscribeTopic);
                }
            }
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                SubscribeTopic subscribeTopic2 = (SubscribeTopic) it2.next();
                Map map2 = this.A0f;
                String str2 = subscribeTopic2.A01;
                if (map2.containsKey(str2)) {
                    map2.remove(str2);
                }
            }
        }
        C14F c14f = this.A12;
        if (c14f == null) {
            return null;
        }
        Map map3 = this.A0f;
        Map map4 = c14f.A0N;
        synchronized (map4) {
            arrayListA0t = null;
            for (SubscribeTopic subscribeTopic3 : map3.values()) {
                String str3 = subscribeTopic3.A01;
                if (!map4.containsKey(str3)) {
                    map4.put(str3, subscribeTopic3);
                    if (arrayListA0t == null) {
                        arrayListA0t = AnonymousClass001.A0t();
                    }
                    arrayListA0t.add(subscribeTopic3);
                }
            }
            Iterator itA12 = AnonymousClass001.A12(map4);
            arrayListA0t2 = null;
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (!map3.containsKey(entryA13.getKey())) {
                    if (arrayListA0t2 == null) {
                        arrayListA0t2 = AnonymousClass001.A0t();
                    }
                    arrayListA0t2.add((SubscribeTopic) entryA13.getValue());
                    itA12.remove();
                }
            }
            C11M.A02(AnonymousClass001.A1P(map3.size(), map4.size()));
        }
        if (arrayListA0t == null && arrayListA0t2 == null) {
            return null;
        }
        return new Pair(arrayListA0t, arrayListA0t2);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C11L c11l, C13J c13j, Integer num) {
        String strName;
        C15N c15n;
        boolean zA04 = c11l.A04();
        if (zA04) {
            c11l.A03();
        }
        if (c13j.A0p) {
            c13j.A0N.Bxd(c11l);
        }
        C13V c13v = c13j.A0P;
        if (!zA04) {
            switch (num.intValue()) {
                case 0:
                    strName = "CONNECT_FAILED";
                    break;
                case 1:
                    strName = "CONNECTION_LOST";
                    break;
                case 2:
                    strName = "BY_REQUEST";
                    break;
                case 3:
                    strName = "DISCONNECTED";
                    break;
                case 4:
                    strName = "STALED_CONNECTION";
                    break;
                default:
                    strName = "PREEMPTIVE_RECONNECT_SUCCESS";
                    break;
            }
        } else {
            strName = ((C14S) c11l.A03()).name();
        }
        C14W c14w = new C14W(C14V.A01(strName));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map map = c13v.A05;
        synchronized (map) {
            arrayListA0t.addAll(map.values());
            map.clear();
        }
        arrayListA0t.size();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C13R c13r = (C13R) it.next();
            c13r.A03(c14w);
            int i = c13r.A01;
            boolean z = c13r instanceof C259213c;
            if (z) {
                i = ((C259213c) c13r).A00;
            }
            c13v.A01.A0G("abort", c13r.A05, c14w, C0C1.A00(C0RG.A01), i, i, z ? ((C259213c) c13r).A01 : 0, c13r.A03.A0a);
        }
        c14w.getMessage();
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            c13j.A0W.A01();
        } else if (iIntValue == 1) {
            c13j.A0E.A0F = C0RG.A15;
            long j = c13j.A03;
            if (j > 0) {
                boolean z2 = (SystemClock.elapsedRealtime() - j) / 1000 < ((long) c13j.A0F.A03().A0P);
                NetworkInfo networkInfoA02 = c13j.A0H.A02();
                boolean z3 = networkInfoA02 != null && networkInfoA02.isConnected();
                if (!c13j.A0s ? z2 : !(!z2 || z3)) {
                    C15N c15n2 = c13j.A0W;
                    synchronized (c15n2) {
                        c15n2.A0F = false;
                    }
                    c15n = c13j.A0W;
                    synchronized (c15n) {
                        C15N.A00(c15n);
                    }
                } else {
                    c15n = c13j.A0W;
                    synchronized (c15n) {
                        c15n.A0F = true;
                    }
                }
                c13j.A0W.A01();
            }
        }
        if (zA04 && c11l.A03() == C14S.FAILED_SOCKET_CONNECT_ERROR_SSL_CLOCK_SKEW) {
            c13j.A0k = true;
        } else {
            c13j.A0k = false;
        }
        if (c13j.A0p) {
            return;
        }
        c13j.A0N.Bxd(c11l);
    }

    public static void A03(C13J c13j) {
        C14F c14f = c13j.A13;
        if (c14f != null) {
            c13j.A13 = null;
            c13j.A00 = 0;
            c14f.A0c = null;
            C14T c14t = C14T.A01;
            synchronized (c14f) {
                C14F.A02(c14f, C14P.DISCONNECT, c14t, null);
            }
        }
    }

    public static void A04(C13J c13j) throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
        C14F c14fA08;
        C14F c14f;
        AnonymousClass121.A00(EnumC256311z.A03, (AnonymousClass121) c13j.A0E.A05(AnonymousClass122.class));
        c13j.A0j.set(SystemClock.elapsedRealtime());
        Thread.currentThread().setPriority(c13j.A0F.A03().A0J);
        c13j.A0G();
        if (c13j.A13 != null) {
            C18960nH.A0O(c13j.A0d, "Using preemptive client op %d", Integer.valueOf(c13j.A00));
            c14fA08 = c13j.A13;
            c13j.A13 = null;
            c13j.A00 = 0;
        } else {
            c14fA08 = c13j.A08();
        }
        synchronized (c13j) {
            c14f = c13j.A12;
            c13j.A12 = c14fA08;
        }
        if (c14f != null) {
            C18960nH.A0F(c13j.A0d, "connecting new client without disconnecting old one");
            c13j.A0A(c14f, C14T.A04, C0RG.A0N);
        }
        c13j.A01 = System.currentTimeMillis();
        c13j.A0N.BxV();
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x0405 A[Catch: all -> 0x05f1, LOOP:3: B:273:0x03ff->B:275:0x0405, LOOP_END, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0416 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0424 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0430 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x043c A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0452 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0460 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04bd A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0509 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x050c A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x050f A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0512 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0515 A[Catch: all -> 0x05f1, TRY_LEAVE, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0526 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0540 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x055f A[Catch: all -> 0x05f1, TRY_LEAVE, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0578 A[Catch: all -> 0x05f1, TryCatch #0 {, blocks: (B:253:0x032e, B:254:0x034b, B:260:0x036c, B:262:0x0371, B:263:0x0390, B:265:0x039a, B:270:0x03b6, B:271:0x03e1, B:272:0x03f3, B:273:0x03ff, B:275:0x0405, B:276:0x0412, B:278:0x0416, B:279:0x041e, B:281:0x0424, B:282:0x042c, B:284:0x0430, B:285:0x0438, B:287:0x043c, B:288:0x0444, B:290:0x0452, B:291:0x045c, B:293:0x0460, B:294:0x046a, B:300:0x04a0, B:301:0x04a2, B:302:0x04ba, B:303:0x04bd, B:304:0x04bf, B:311:0x051a, B:313:0x0526, B:314:0x052e, B:316:0x0540, B:317:0x0546, B:320:0x0568, B:322:0x0578, B:323:0x057e, B:324:0x0593, B:331:0x05ac, B:332:0x05ad, B:334:0x05c1, B:336:0x05c6, B:335:0x05c4, B:343:0x05ef, B:344:0x05f0, B:318:0x055f, B:305:0x0509, B:306:0x050c, B:307:0x050f, B:308:0x0512, B:309:0x0515, B:268:0x03a7, B:327:0x0598, B:328:0x059c, B:330:0x05a2), top: B:352:0x032e, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0594 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0595  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C14F A08() throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
        ArrayList arrayListA0t;
        int i;
        String str;
        List<SubscribeTopic> list;
        String strA01;
        String str2;
        String strTrim;
        C11Q c11qA04;
        C14L c14l;
        EnumC24480xt enumC24480xt;
        List list2;
        String str3;
        int length;
        Map map = this.A0f;
        synchronized (map) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(map.values());
            arrayListA0t = AnonymousClass001.A0t();
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                SubscribeTopic subscribeTopic = (SubscribeTopic) it.next();
                if (((Integer) C0C5.A01.get(subscribeTopic.A01)) != null) {
                    arrayListA0t.add(subscribeTopic);
                }
            }
        }
        C13M c13m = this.A0O;
        C13P c13p = c13m.A03;
        C07780Cf c07780CfA03 = c13p.A0D.A03();
        C13Z c13z = c13m.A04;
        C0KY c0ky = c13z.A0V;
        String deviceId = c0ky.getDeviceId();
        String strAjt = c0ky.Ajt();
        if (!c13m.A08 && (TextUtils.isEmpty(deviceId) || TextUtils.isEmpty(strAjt))) {
            c13z.A0R.clear();
            c0ky.DHR(C258212s.A01);
        }
        String str4 = c13z.A0k ? "mqtt-ig-p4.facebook.com" : c07780CfA03.A0U;
        String str5 = c07780CfA03.A0V;
        int i2 = c07780CfA03.A0O;
        int i3 = c07780CfA03.A0A;
        boolean z = c07780CfA03.A0Y;
        C0K1 c0k1 = c13z.A0R;
        C0DL c0dlAv8 = c0k1.Av8();
        String strAjt2 = c0ky.Ajt();
        String strAZO = c0ky.AZO();
        C0EH c0eh = c13p.A08;
        AtomicInteger atomicInteger = c13p.A0U;
        int i4 = c07780CfA03.A0L;
        int i5 = c07780CfA03.A0Q;
        int i6 = c07780CfA03.A0E;
        boolean z2 = c07780CfA03.A0X;
        boolean z3 = c13z.A0q;
        if (z2) {
            i = 1;
            if (z3) {
                i = 2;
            }
        } else {
            i = 0;
        }
        int i7 = c07780CfA03.A0H;
        int i8 = c07780CfA03.A0K;
        C10l c10l = c13z.A0N;
        boolean zA00 = C10l.A00(c13z.A0K);
        C10l c10l2 = c13z.A0M;
        boolean zA002 = c10l2 != null ? C10l.A00(c10l2) : false;
        boolean z4 = c13z.A0o;
        Map map2 = c13z.A0g;
        String str6 = c13z.A0f;
        boolean z5 = c13z.A0i;
        int i9 = c13z.A00;
        boolean z6 = c13z.A0j;
        boolean z7 = c13z.A0v;
        boolean z8 = c13z.A0l;
        C0KY c0ky2 = c13p.A0S;
        Map map3 = c07780CfA03.A02;
        C14L c14l2 = new C14L();
        c14l2.A0G = str4;
        c14l2.A0I = str5;
        c14l2.A05 = i2;
        c14l2.A00 = i3;
        c14l2.A0U = z;
        c14l2.A0B = c0dlAv8;
        c14l2.A0C = new C258212s(deviceId, strAjt2, Long.MAX_VALUE);
        c14l2.A0E = strAZO;
        c14l2.A0A = c0eh;
        c14l2.A0M = atomicInteger;
        c14l2.A01 = i4;
        c14l2.A07 = i5;
        c14l2.A03 = i6;
        c14l2.A06 = i;
        c14l2.A04 = i7;
        c14l2.A08 = i8;
        c14l2.A09 = c10l;
        c14l2.A0J = arrayListA0t;
        c14l2.A0R = zA00;
        c14l2.A0Q = zA002;
        c14l2.A0L = map3;
        try {
        } catch (C14K unused) {
            str = null;
        }
        try {
            byte[] bytes = AbstractC10760Rg.A13(c0eh.A01(), " ", (String) ((Pair) c0dlAv8).second, " ", deviceId, " ").getBytes("utf-8");
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bytes, 0, bytes.length);
                byte[] bArrDigest = messageDigest.digest();
                if (bArrDigest == null || (length = bArrDigest.length) == 0) {
                    str = "";
                } else {
                    char[] cArr = new char[length * 2];
                    int i10 = 0;
                    int i11 = 0;
                    do {
                        byte b = bArrDigest[i10];
                        int i12 = i11 + 1;
                        char[] cArr2 = AbstractC258012q.A00;
                        cArr[i11] = cArr2[(b & 240) >>> 4];
                        i11 = i12 + 1;
                        cArr[i12] = cArr2[b & 15];
                        i10++;
                    } while (i10 < length);
                    str = new String(cArr);
                }
                c14l2.A0F = str;
                c14l2.A0S = z4;
                c14l2.A0K = map2;
                c14l2.A0H = str6;
                c14l2.A0N = z5;
                c14l2.A02 = i9;
                c14l2.A0O = z6;
                c14l2.A0P = z8;
                c14l2.A0T = z7;
                c14l2.A0D = c0ky2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C14G c14g = c13z.A0W;
                C257612m c257612m = c13m.A02;
                RealtimeSinceBootClock realtimeSinceBootClock = c13p.A04;
                ScheduledExecutorService scheduledExecutorService = c13m.A07;
                AbstractC260313n abstractC260313n = c13m.A05;
                C15A c15a = c13z.A0Z;
                Context context = c13m.A00;
                boolean z9 = c13p.A0N.A0t;
                InterfaceC261413y interfaceC261413yA00 = c14g.A00(c14l2);
                InterfaceC261413y interfaceC261413y = interfaceC261413yA00;
                if (interfaceC261413yA00 == null) {
                    C255211o c255211o = c14g.A02;
                    C07900Ct c07900Ct = c14g.A01;
                    InterfaceC12540aG interfaceC12540aG = c14g.A00;
                    String str7 = c14g.A04;
                    C261513z c261513z = new C261513z();
                    c261513z.A0K = false;
                    c261513z.A05 = c257612m;
                    c261513z.A04 = c255211o;
                    c261513z.A07 = c14l2;
                    c261513z.A02 = realtimeSinceBootClock;
                    c261513z.A03 = c07900Ct;
                    c261513z.A0G = scheduledExecutorService;
                    c261513z.A06 = abstractC260313n;
                    c261513z.A0A = c15a;
                    c261513z.A00 = context;
                    c261513z.A01 = interfaceC12540aG;
                    if (str7 == null) {
                        str7 = "android_legacy";
                    }
                    c261513z.A0B = str7;
                    c261513z.A0H = z9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC261413y = c261513z;
                }
                c13p.A0C.A0G = c14g.A05;
                C0FU.A00(interfaceC261413y.Agh(), "WhistleClientCore");
                C256712d c256712d = c13p.A0H;
                C254611i c254611i = c13m.A01;
                C255211o c255211o2 = c13p.A0A;
                C255811u c255811u = c13p.A0C;
                RealtimeSinceBootClock realtimeSinceBootClock2 = c13p.A04;
                ExecutorService executorService = c13m.A06;
                C255311p c255311p = c13p.A0B;
                C11G c11g = c13z.A0G;
                C14H c14h = c13z.A0X;
                C14Z c14z = c13z.A0Y;
                C254911l c254911l = c13p.A09;
                C10l c10l3 = c13z.A0O;
                C10l c10l4 = c13z.A0P;
                AtomicReference atomicReference = c13z.A0h;
                boolean z10 = c13z.A0u;
                boolean z11 = c13z.A0s;
                C07840Cn c07840Cn = c13z.A0H;
                Long l = c13z.A0d;
                C15J c15j = c13z.A0a;
                C14F c14f = new C14F();
                c14f.A0V = Long.MAX_VALUE;
                c14f.A0Z = Long.MAX_VALUE;
                c14f.A0Y = Long.MAX_VALUE;
                c14f.A0X = Long.MAX_VALUE;
                c14f.A0W = Long.MAX_VALUE;
                c14f.A0d = C0C8.DISCONNECTED;
                c14f.A0f = "none";
                c14f.A0N = AnonymousClass001.A0w();
                AnonymousClass145 anonymousClass145 = new AnonymousClass145(c14f);
                c14f.A0E = anonymousClass145;
                AnonymousClass146 anonymousClass146 = new AnonymousClass146(c14f);
                c14f.A0F = anonymousClass146;
                boolean z12 = false;
                c14f.A0P = new AtomicInteger(0);
                c14f.A0C = c256712d;
                c14f.A07 = c254611i;
                c14f.A09 = c255211o2;
                c14f.A0B = c255811u;
                c14f.A0I = c14l2;
                c14f.A03 = realtimeSinceBootClock2;
                c14f.A0O = executorService;
                c14f.A0A = c255311p;
                c14f.A01 = c11g;
                c14f.A0H = c14h;
                c14h.Cru();
                c14f.A0J = c14z;
                c14f.A0D = c0k1;
                c14f.A08 = c254911l;
                c14f.A0G = interfaceC261413y;
                c14f.A06 = c10l3;
                c14f.A04 = c10l4;
                c14f.A0Q = atomicReference;
                interfaceC261413y.Cww(anonymousClass145, anonymousClass146);
                String strAfu = c0k1.Afu();
                if ("".equals(c0k1.Aev()) && (str3 = c14l2.A0F) != null && strAfu.equals(str3)) {
                    z12 = true;
                }
                c14f.A0T = z12;
                c14f.A05 = c10l2;
                c14f.A0S = z10;
                c14f.A0R = z11;
                c14f.A02 = c07840Cn;
                c14f.A0L = l;
                c14f.A0K = c15j;
                c14f.A0g = new LinkedHashMap<Integer, String>() { // from class: X.147
                    @Override // java.util.LinkedHashMap
                    public boolean removeEldestEntry(Map.Entry<Integer, String> entry) {
                        return size() > 100;
                    }
                };
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c14f.A0c = new C13H(this, c14f, this.A0l);
                List listA0R = A0R();
                boolean z13 = this.A0u;
                this.A0u = !z13;
                synchronized (c14f) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    c14f.A0W = jElapsedRealtime;
                    c14f.A0U = jElapsedRealtime;
                    C11M.A01(listA0R);
                    c14f.A0M = listA0R;
                    C14L c14l3 = c14f.A0I;
                    int i13 = c14l3.A0M.get();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Map map4 = c14f.A0N;
                    synchronized (map4) {
                        try {
                            list = c14l3.A0J;
                            for (SubscribeTopic subscribeTopic2 : list) {
                                String str8 = subscribeTopic2.A01;
                                arrayListA0t2.add(str8);
                                map4.put(str8, subscribeTopic2);
                            }
                        } finally {
                        }
                    }
                    boolean z14 = c14f.A0T;
                    if (z14) {
                        C0EH c0eh2 = c14l3.A0A;
                        strA01 = AbstractC10760Rg.A0k("[", String.format(null, "%s/%s;%s/%s;", "FBAN", c0eh2.A02, "FBAV", c0eh2.A01.A01), "]");
                        str2 = null;
                    } else {
                        strA01 = c14l3.A0A.A01();
                        str2 = (String) ((Pair) c14l3.A0C).first;
                    }
                    String str9 = (String) c14f.A06.get();
                    if (str9 != null) {
                        strTrim = str9.trim();
                        if (strTrim.equals("")) {
                            strTrim = null;
                        }
                        C256712d c256712d2 = c14f.A0C;
                        c14f.A0b = c256712d2.A03();
                        c14f.A0f = C11P.A00(c256712d2.A04().A02).toLowerCase();
                        c14f.A0a = SystemClock.elapsedRealtime();
                        c14f.A0g = new LinkedHashMap<Integer, String>() { // from class: X.147
                            @Override // java.util.LinkedHashMap
                            public boolean removeEldestEntry(Map.Entry<Integer, String> entry) {
                                return size() > 100;
                            }
                        };
                        long jValueOf = 0L;
                        try {
                            c14f.A0e = (String) ((Pair) c14l3.A0B).first;
                            jValueOf = Long.valueOf(Long.parseLong(c14f.A0e));
                        } catch (NumberFormatException unused2) {
                        }
                        c11qA04 = c256712d2.A04();
                        long j = 0;
                        while (C14F.A0h.iterator().hasNext()) {
                            j |= 1 << ((C14E) r7.next()).mPosition;
                        }
                        if (c14f.A0S) {
                            j |= 1 << C14E.USE_SEND_PINGRESP.mPosition;
                        }
                        c14l = c14f.A0I;
                        if (c14l.A0O) {
                            j |= 1 << C14E.REQUIRE_REPLAY_PROTECTION.mPosition;
                        }
                        if (c14l.A0P) {
                            j |= 1 << C14E.IS_LARGE_PAYLOAD_SUPPORTED.mPosition;
                        }
                        if (c14l.A0T) {
                            j |= 1 << C14E.IS_MQTT_TOPIC_EXTENSION_SUPPORTED.mPosition;
                        }
                        Long lValueOf = Long.valueOf(j);
                        Long lValueOf2 = Long.valueOf(c14f.A0a);
                        Integer numValueOf = c14f.A0b == null ? Integer.valueOf(c14f.A0b.getType()) : null;
                        Integer numValueOf2 = c14f.A0b == null ? Integer.valueOf(c14f.A0b.getSubtype()) : null;
                        Boolean boolValueOf = Boolean.valueOf(c14l3.A0R);
                        Boolean boolA0K = AnonymousClass001.A0K();
                        String str10 = (String) ((Pair) c14l3.A0C).second;
                        Boolean boolValueOf2 = Boolean.valueOf(c14l3.A0Q);
                        Long l2 = (Long) c14l3.A09.get();
                        int i14 = c14l3.A06;
                        String strAev = c14f.A0D.Aev();
                        String str11 = c14l3.A0E;
                        String str12 = !z14 ? c14l3.A0F : null;
                        InterfaceC261413y interfaceC261413y2 = c14f.A0G;
                        Byte bValueOf = Byte.valueOf(interfaceC261413y2.Aet());
                        Map map5 = c14l3.A0K;
                        Long l3 = c14f.A0L;
                        switch (c11qA04.A02.intValue()) {
                            case 2:
                                enumC24480xt = EnumC24480xt.WIFI;
                                break;
                            case 3:
                                enumC24480xt = EnumC24480xt.G2;
                                break;
                            case 4:
                                enumC24480xt = EnumC24480xt.G3;
                                break;
                            case 5:
                                enumC24480xt = EnumC24480xt.G4;
                                break;
                            case 6:
                                enumC24480xt = EnumC24480xt.G5;
                                break;
                            default:
                                enumC24480xt = EnumC24480xt.DEFAULT;
                                break;
                        }
                        C262414i c262414i = new C262414i();
                        c262414i.A0C = jValueOf;
                        c262414i.A0J = strA01;
                        c262414i.A08 = lValueOf;
                        c262414i.A0B = lValueOf2;
                        c262414i.A07 = numValueOf;
                        c262414i.A06 = numValueOf2;
                        c262414i.A02 = boolValueOf;
                        c262414i.A04 = boolA0K;
                        c262414i.A0H = str2;
                        c262414i.A0I = str10;
                        c262414i.A03 = boolValueOf2;
                        c262414i.A0A = l2;
                        c262414i.A00 = i14;
                        c262414i.A0E = strAev;
                        c262414i.A0D = str11;
                        c262414i.A0K = arrayListA0t2;
                        c262414i.A0F = str12;
                        c262414i.A0G = strTrim;
                        c262414i.A05 = bValueOf;
                        c262414i.A0L = map5;
                        c262414i.A09 = l3;
                        c262414i.A01 = enumC24480xt;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        String string = !TextUtils.isEmpty((String) ((Pair) c14l3.A0C).first) ? UUID.randomUUID().toString() : (String) ((Pair) c14l3.A0C).first;
                        String strSubstring = string.substring(0, Math.min(20, string.length()));
                        String str13 = z14 ? null : (String) ((Pair) c14l3.A0B).second;
                        Map map6 = c14l3.A0L;
                        C262314h c262314h = new C262314h();
                        c262314h.A01 = strSubstring;
                        c262314h.A06 = listA0R;
                        c262314h.A05 = null;
                        c262314h.A04 = null;
                        c262314h.A00 = c262414i;
                        c262314h.A02 = str13;
                        c262314h.A07 = map6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c262314h.A03 = c14l3.A0I;
                        c14f.A0d = C0C8.CONNECTING;
                        C255811u c255811u2 = c14f.A0B;
                        C06W c06w = c255811u2.A09;
                        String strA00 = c255811u2.A0F == null ? AbstractC254811k.A00(c255811u2.A0F) : "NotSet_MqttHealthStatsHelper";
                        ((AtomicLong) ((AnonymousClass121) c255811u2.A05(AnonymousClass122.class)).A01(EnumC256311z.A03)).intValue();
                        list2 = c06w.A01;
                        synchronized (list2) {
                            try {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    ((InterfaceC09490Kz) it2.next()).CGA(strA00);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        C256011w c256011w = c255811u2.A06;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        c256011w.A05.compareAndSet(0L, jElapsedRealtime2);
                        c256011w.A02.compareAndSet(0L, jElapsedRealtime2);
                        int i15 = z13 ? c14l3.A00 : c14l3.A05;
                        c14f.A00 = i15;
                        interfaceC261413y2.AHk(c262314h, c14l3.A0G, i15, i13, z14, c14l3.A0U);
                        c14f.A0J.BxN(c262314h, c14f.A0a);
                        c14f.A0H.CaO(list, 0);
                    } else {
                        strTrim = null;
                        C256712d c256712d22 = c14f.A0C;
                        c14f.A0b = c256712d22.A03();
                        c14f.A0f = C11P.A00(c256712d22.A04().A02).toLowerCase();
                        c14f.A0a = SystemClock.elapsedRealtime();
                        c14f.A0g = new LinkedHashMap<Integer, String>() { // from class: X.147
                            @Override // java.util.LinkedHashMap
                            public boolean removeEldestEntry(Map.Entry<Integer, String> entry) {
                                return size() > 100;
                            }
                        };
                        long jValueOf2 = 0L;
                        c14f.A0e = (String) ((Pair) c14l3.A0B).first;
                        jValueOf2 = Long.valueOf(Long.parseLong(c14f.A0e));
                        c11qA04 = c256712d22.A04();
                        long j2 = 0;
                        while (C14F.A0h.iterator().hasNext()) {
                        }
                        if (c14f.A0S) {
                        }
                        c14l = c14f.A0I;
                        if (c14l.A0O) {
                        }
                        if (c14l.A0P) {
                        }
                        if (c14l.A0T) {
                        }
                        Long lValueOf3 = Long.valueOf(j2);
                        Long lValueOf22 = Long.valueOf(c14f.A0a);
                        if (c14f.A0b == null) {
                        }
                        if (c14f.A0b == null) {
                        }
                        Boolean boolValueOf3 = Boolean.valueOf(c14l3.A0R);
                        Boolean boolA0K2 = AnonymousClass001.A0K();
                        String str102 = (String) ((Pair) c14l3.A0C).second;
                        Boolean boolValueOf22 = Boolean.valueOf(c14l3.A0Q);
                        Long l22 = (Long) c14l3.A09.get();
                        int i142 = c14l3.A06;
                        String strAev2 = c14f.A0D.Aev();
                        String str112 = c14l3.A0E;
                        if (!z14) {
                        }
                        InterfaceC261413y interfaceC261413y22 = c14f.A0G;
                        Byte bValueOf2 = Byte.valueOf(interfaceC261413y22.Aet());
                        Map map52 = c14l3.A0K;
                        Long l32 = c14f.A0L;
                        switch (c11qA04.A02.intValue()) {
                        }
                        C262414i c262414i2 = new C262414i();
                        c262414i2.A0C = jValueOf2;
                        c262414i2.A0J = strA01;
                        c262414i2.A08 = lValueOf3;
                        c262414i2.A0B = lValueOf22;
                        c262414i2.A07 = numValueOf;
                        c262414i2.A06 = numValueOf2;
                        c262414i2.A02 = boolValueOf3;
                        c262414i2.A04 = boolA0K2;
                        c262414i2.A0H = str2;
                        c262414i2.A0I = str102;
                        c262414i2.A03 = boolValueOf22;
                        c262414i2.A0A = l22;
                        c262414i2.A00 = i142;
                        c262414i2.A0E = strAev2;
                        c262414i2.A0D = str112;
                        c262414i2.A0K = arrayListA0t2;
                        c262414i2.A0F = str12;
                        c262414i2.A0G = strTrim;
                        c262414i2.A05 = bValueOf2;
                        c262414i2.A0L = map52;
                        c262414i2.A09 = l32;
                        c262414i2.A01 = enumC24480xt;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (!TextUtils.isEmpty((String) ((Pair) c14l3.A0C).first)) {
                        }
                        String strSubstring2 = string.substring(0, Math.min(20, string.length()));
                        if (z14) {
                        }
                        Map map62 = c14l3.A0L;
                        C262314h c262314h2 = new C262314h();
                        c262314h2.A01 = strSubstring2;
                        c262314h2.A06 = listA0R;
                        c262314h2.A05 = null;
                        c262314h2.A04 = null;
                        c262314h2.A00 = c262414i2;
                        c262314h2.A02 = str13;
                        c262314h2.A07 = map62;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c262314h2.A03 = c14l3.A0I;
                        c14f.A0d = C0C8.CONNECTING;
                        C255811u c255811u22 = c14f.A0B;
                        C06W c06w2 = c255811u22.A09;
                        if (c255811u22.A0F == null) {
                        }
                        ((AtomicLong) ((AnonymousClass121) c255811u22.A05(AnonymousClass122.class)).A01(EnumC256311z.A03)).intValue();
                        list2 = c06w2.A01;
                        synchronized (list2) {
                        }
                    }
                }
                return c14f;
            } catch (NoSuchAlgorithmException unused3) {
                throw new C14K();
            }
        } catch (UnsupportedEncodingException unused4) {
            throw new C14K();
        }
    }

    public HashSet A09() {
        HashSet hashSet;
        Map map = this.A0f;
        synchronized (map) {
            hashSet = new HashSet(map.keySet());
        }
        return hashSet;
    }

    public Future A0B(C14T c14t) {
        C15N c15n = this.A0W;
        synchronized (c15n) {
            C15N.A00(c15n);
        }
        A03(this);
        return A0A(this.A12, c14t, C0RG.A0C);
    }

    public void A0C() {
        this.A0M.A00();
        if (this.A0m || (this.A0q && this.A0h.get())) {
            this.A0M.A01();
        } else {
            this.A0K.A05();
        }
    }

    public void A0D() {
        C17N c17n = new C17N(this, 8);
        this.A0x = c17n;
        Context context = this.A05;
        IntentFilter intentFilter = new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED");
        Handler handler = this.A06;
        C24750yX.A0I(context, c17n);
        context.registerReceiver(c17n, intentFilter, null, handler);
        C17N c17n2 = new C17N(this, 9);
        this.A0w = c17n2;
        C03Z.A01(c17n2, this.A05, new IntentFilter("com.facebook.rti.mqtt.ACTION_MQTT_CONFIG_CHANGED"), this.A06, null, false);
        C256712d c256712d = this.A0H;
        InterfaceC256612c interfaceC256612c = this.A0G;
        synchronized (c256712d) {
            c256712d.A07.add(interfaceC256612c);
        }
        this.A0R.A03();
    }

    public void A0E() {
        this.A0K.A03();
        this.A0M.A00();
        this.A0K.A04();
        C256712d c256712d = this.A0H;
        InterfaceC256612c interfaceC256612c = this.A0G;
        synchronized (c256712d) {
            c256712d.A07.remove(interfaceC256612c);
        }
        BroadcastReceiver broadcastReceiver = this.A0x;
        if (broadcastReceiver != null) {
            try {
                this.A05.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e) {
                C18960nH.A0R(this.A0d, e, "Failed to unregister broadcast receiver");
            }
            this.A0x = null;
        }
        BroadcastReceiver broadcastReceiver2 = this.A0w;
        if (broadcastReceiver2 != null) {
            try {
                this.A05.unregisterReceiver(broadcastReceiver2);
            } catch (IllegalArgumentException e2) {
                C18960nH.A0R(this.A0d, e2, "Failed to unregister broadcast receiver");
            }
            this.A0w = null;
        }
        this.A0R.A04();
        this.A0Q.A04();
    }

    public void A0G() {
        boolean z = this.A0h.get();
        InterfaceC258412u interfaceC258412u = this.A0L;
        int iApR = z ? interfaceC258412u.ApR() : interfaceC258412u.Aar();
        if (this.A0i.getAndSet(iApR) != iApR) {
            A0C();
        }
    }

    public void A0H(PrintWriter printWriter) {
        printWriter.println(AbstractC10760Rg.A0k("[ ", this.A0d, " ]"));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("keepAliveIntervalSeconds=");
        printWriter.println(AnonymousClass001.A0b(this.A0i, sbA0k));
        NetworkInfo networkInfoA02 = this.A0H.A02();
        AbstractC10760Rg.A1E(printWriter, "networkInfo=", networkInfoA02 != null ? networkInfoA02.toString() : StrictModeDI.empty);
        if (this.A10 != null) {
            String strA0k = AbstractC10760Rg.A0k(this.A10.first.toString(), "@", this.A10.second.toString());
            AbstractC10760Rg.A1E(printWriter, "lastConnectLostTime=", new Date((System.currentTimeMillis() + this.A0z) - SystemClock.elapsedRealtime()).toString());
            AbstractC10760Rg.A1E(printWriter, "lastConnectLostReason=", strA0k);
        }
        C14F c14f = this.A12;
        if (c14f == null) {
            printWriter.println("mMqttClient=null");
            return;
        }
        synchronized (c14f) {
            printWriter.println("[ MqttClient ]");
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("state=");
            printWriter.println(AnonymousClass001.A0b(c14f.A0d, sbA0k2));
            AbstractC10760Rg.A1E(printWriter, "lastMessageSent=", C14F.A01(c14f, c14f.A0Y));
            AbstractC10760Rg.A1E(printWriter, "lastMessageReceived=", C14F.A01(c14f, c14f.A0X));
            AbstractC10760Rg.A1E(printWriter, "connectionEstablished=", C14F.A01(c14f, c14f.A0V));
            AbstractC10760Rg.A1E(printWriter, "lastPing=", C14F.A01(c14f, c14f.A0Z));
            AbstractC10760Rg.A1E(printWriter, "peer=", c14f.A0G.B9W());
        }
    }

    public void A0J(Integer num) throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
        String str;
        Integer num2;
        C14F c14f = this.A12;
        C06W c06w = this.A0I;
        C15N c15n = this.A0W;
        int i = c15n.A00;
        C15K c15k = c15n.A08;
        if (c15k == null) {
            str = "Strategy is not initialized";
        } else {
            C15O c15oBG2 = c15k.BG2();
            str = c15oBG2 == C15O.BACK_OFF ? "back_off" : c15oBG2 == C15O.BACK_TO_BACK ? "back_to_back" : "undefined";
        }
        String strA0h = AbstractC10760Rg.A0h(str, "_", i);
        C24750yX.A0G(strA0h, 1);
        List list = c06w.A01;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC09490Kz) it.next()).D1W(i, strA0h);
            }
        }
        if (!C0RG.A08.equals(num)) {
            if (!this.A0N.D7N()) {
                A0B(C14T.A07);
                return;
            }
            if (c14f != null) {
                if (c14f.A07()) {
                    return;
                } else {
                    num2 = C0RG.A0N;
                }
            }
            A04(this);
        }
        num2 = C0RG.A0C;
        A0A(c14f, C14T.A04, num2);
        A04(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.12v] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.12t] */
    public void A0K(Integer num, String str) {
        ?? r1;
        C14F c14f = this.A12;
        if (!this.A0N.D7N()) {
            A0B(C14T.A07);
            return;
        }
        if (this.A0m || (this.A0q && this.A0h.get())) {
            r1 = this.A0M;
            synchronized (r1) {
                if (!r1.A0A) {
                    r1.A01();
                }
            }
        } else {
            r1 = this.A0K;
            synchronized (r1) {
                if (r1.A03) {
                    SystemClock.elapsedRealtime();
                } else {
                    r1.A05();
                }
            }
        }
        if (c14f == null || !c14f.A06()) {
            C14F c14f2 = this.A12;
            if (c14f2 != null && c14f2.A07()) {
                return;
            }
        } else if (!((String) ((Pair) this.A0J.Av8()).first).equals(c14f.A0e)) {
            A0B(C14T.A02);
        } else if (this.A04 <= this.A03) {
            if (!num.equals(C0RG.A08)) {
                return;
            }
            this.A0E.A0F = C0RG.A0u;
            C15N c15n = this.A0W;
            synchronized (c15n) {
                if (c15n.A0A == null) {
                    C18960nH.A0F("ConnectionRetryManager", "No force reconnect runnable set. Completing early from kickNow()");
                } else {
                    Handler handler = c15n.A02;
                    if (handler == null || handler.getLooper().getThread() != Thread.currentThread()) {
                        c15n.A0C.submit(c15n.A0A);
                    } else {
                        c15n.A0A.run();
                    }
                }
            }
        }
        List list = this.A0I.A01;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC09490Kz) it.next()).D1V(str);
            }
        }
        A0I(num);
    }

    public void A0M(String str) throws UnsupportedEncodingException {
        String string;
        C14F c14f = this.A12;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if ((jElapsedRealtime - this.A15) / 1000 >= this.A0F.A03().A00) {
                this.A15 = jElapsedRealtime;
                C0E5.A03.A02 = str;
                C07840Cn c07840Cn = this.A08;
                this.A0H.A04();
                if (!c07840Cn.A00) {
                    A05(this, c14f);
                    return;
                }
                if (this.A0h.get()) {
                    AnonymousClass121.A00(AnonymousClass129.ForegroundPing, (AnonymousClass121) this.A0E.A05(C12A.class));
                } else {
                    AnonymousClass121.A00(AnonymousClass129.BackgroundPing, (AnonymousClass121) this.A0E.A05(C12A.class));
                }
                if (c14f == null || !c14f.A06()) {
                    return;
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - c14f.A0a;
                C255811u c255811u = this.A0E;
                try {
                    string = AbstractC255611s.A00(null, null, null, C255811u.A00(c255811u), (AnonymousClass128) c255811u.A05(AnonymousClass128.class), C255811u.A01(c255811u, jElapsedRealtime2), null, null, false, true).toString();
                } catch (JSONException e) {
                    AbstractC19000nL.A04("MqttHealthStats", "Failed to export MQTT health stats to JSON", e);
                    string = "";
                }
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                try {
                    try {
                        C11L c11lA0Q = A0Q(this.A0T, this.A0U, C0RG.A01, "/mqtt_health_stats", null, string.getBytes("UTF-8"), this.A0F.A03().A0M, 0L);
                        if (c11lA0Q.A04()) {
                            c11lA0Q.A03();
                        }
                    } catch (UnsupportedEncodingException unused) {
                        throw AnonymousClass001.A0T("UTF-8 not supported");
                    }
                } catch (C14W unused2) {
                }
            }
        } catch (C14W e2) {
            C18960nH.A0Q(this.A0d, e2, "exception/send_keepalive");
            A0A(c14f, C14T.A0J, C0RG.A01);
        }
    }

    public boolean A0P(AnonymousClass132 anonymousClass132, String str, String str2, byte[] bArr, long j, long j2) throws C14W {
        C11L c11lA0Q = A0Q(null, anonymousClass132, C0RG.A01, str, str2, bArr, this.A0F.A03().A0M, j2);
        if (!c11lA0Q.A04()) {
            return false;
        }
        try {
            ((C13Q) c11lA0Q.A03()).DLI(j);
            c11lA0Q.A03();
            return true;
        } catch (ExecutionException | TimeoutException e) {
            throw e;
        }
    }

    public C13J() {
        C06V.A01(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Intent intent, C13J c13j) {
        String str;
        String str2;
        int type;
        int subtype;
        Integer num;
        C14F c14f;
        boolean z;
        String action = intent.getAction();
        if (C0C3.A00(action, "com.facebook.rti.mqtt.ACTION_MQTT_CONFIG_CHANGED")) {
            c13j.A0F.A04();
            C07780Cf c07780CfA03 = c13j.A0F.A03();
            C07780Cf c07780Cf = c13j.A11;
            if (c07780CfA03.A0U.equals(c07780Cf.A0U) && c07780CfA03.A0O == c07780Cf.A0O && c07780CfA03.A0A == c07780Cf.A0A && c07780CfA03.A0Y == c07780Cf.A0Y) {
                String str3 = c07780CfA03.A0V;
                String str4 = c07780Cf.A0V;
                if ((TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4)) || (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && str3.equals(str4))) {
                    z = false;
                    if (!c07780CfA03.A02.equals(c07780Cf.A02)) {
                    }
                    c13j.A11 = c07780CfA03;
                    if (z) {
                    }
                    num = C0RG.A0Y;
                }
            } else {
                z = true;
                c13j.A11 = c07780CfA03;
                if (z) {
                    C14F c14f2 = c13j.A12;
                    if (c14f2 != null && c14f2.A07()) {
                        c13j.A0G();
                        return;
                    }
                } else {
                    c13j.A0B(C14T.A06);
                }
                num = C0RG.A0Y;
            }
        } else {
            if (C0C3.A00(action, "android.os.action.POWER_SAVE_MODE_CHANGED")) {
                try {
                    if (c13j.A0y == null) {
                        c13j.A0y = PowerManager.class.getDeclaredMethod("isPowerSaveMode", null);
                    }
                    C11L c11lA00 = c13j.A0C.A00(PowerManager.class, "power");
                    if (c11lA00.A04()) {
                        String string = c13j.A0y.invoke(c11lA00.A03(), null).toString();
                        C255211o c255211o = c13j.A0D;
                        HashMap mapA01 = C10W.A01("pow", string);
                        c255211o.A0H("mqtt_device_state", mapA01);
                        InterfaceC09660Lx interfaceC09660Lx = c255211o.A06;
                        if (interfaceC09660Lx != null) {
                            interfaceC09660Lx.Beu("mqtt_device_state", mapA01);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (IllegalAccessException e) {
                    e = e;
                    str = c13j.A0d;
                    str2 = "exception/IllegalAccessException";
                    C18960nH.A0R(str, e, str2);
                    return;
                } catch (NoSuchMethodException e2) {
                    e = e2;
                    str = c13j.A0d;
                    str2 = "exception/NoSuchMethodException";
                    C18960nH.A0R(str, e, str2);
                    return;
                } catch (InvocationTargetException e3) {
                    e = e3;
                    str = c13j.A0d;
                    str2 = "exception/InvocationTargetException";
                    C18960nH.A0R(str, e, str2);
                    return;
                }
            }
            if (!C0C3.A00(action, "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED")) {
                return;
            }
            C255211o c255211o2 = c13j.A0D;
            long jA00 = C256712d.A00(c13j.A0H);
            NetworkInfo networkInfoA03 = c13j.A0H.A03();
            HashMap mapA0w = AnonymousClass001.A0w();
            C255211o.A05(mapA0w, jA00);
            C255211o.A02(networkInfoA03, c255211o2, mapA0w);
            long j = c255211o2.A09.A0B.get();
            if (j != -1) {
                mapA0w.put("dc_ms_ago", String.valueOf(j));
            }
            c255211o2.A0H("mqtt_network_changed", mapA0w);
            InterfaceC09660Lx interfaceC09660Lx2 = c255211o2.A06;
            if (interfaceC09660Lx2 != null) {
                interfaceC09660Lx2.Beu("mqtt_network_changed", mapA0w);
            }
            NetworkInfo networkInfoA02 = c13j.A0H.A02();
            boolean z2 = networkInfoA02 != null && networkInfoA02.isConnected();
            NetworkInfo networkInfoA032 = c13j.A0H.A03();
            NetworkInfo.State state = NetworkInfo.State.DISCONNECTED;
            if (networkInfoA032 != null) {
                type = networkInfoA032.getType();
                subtype = networkInfoA032.getSubtype();
                state = networkInfoA032.getState();
                networkInfoA032.getTypeName();
                networkInfoA032.getSubtypeName();
                networkInfoA032.getState();
            } else {
                type = 0;
                subtype = 0;
            }
            long jHashCode = Arrays.hashCode(new Object[]{Integer.valueOf(type), Integer.valueOf(subtype), state});
            if (jHashCode == c13j.A0v && (c14f = c13j.A12) != null && c14f.A07()) {
                return;
            }
            c13j.A0v = jHashCode;
            c13j.A04 = SystemClock.elapsedRealtime();
            if (!z2) {
                c13j.A0K.A03();
                c13j.A0M.A00();
                c13j.A0B(C14T.A08);
                return;
            }
            num = C0RG.A0N;
        }
        c13j.A0K(num, "FbnsConnectionManager");
    }

    public void A0I(Integer num) {
        A0G();
        this.A0E.A0F = num;
        C15N c15n = this.A0W;
        synchronized (c15n) {
            C15N.A00(c15n);
            c15n.A01();
        }
    }

    public List A0R() {
        return Collections.emptyList();
    }

    public void A0S(Boolean bool) {
    }

    public void A0T(Boolean bool) {
    }

    public void A0U(Boolean bool) {
    }

    public void A0V(List list) {
    }

    public void A0W(List list) {
    }

    public C11L A0Q(AnonymousClass130 anonymousClass130, AnonymousClass132 anonymousClass132, Integer num, String str, String str2, byte[] bArr, int i, long j) throws C14W {
        long j2;
        long jElapsedRealtime;
        int i2;
        C13R c13r;
        int i3 = i;
        int iA00 = C0C1.A00(num);
        if (iA00 < C0C1.A00(C0RG.A0C)) {
            C14F c14f = this.A12;
            if (c14f != null) {
                if (!c14f.A07()) {
                    j2 = c14f.A0a;
                } else {
                    C254511h c254511h = C254511h.A00;
                    try {
                        int andIncrement = C14F.A0j.getAndIncrement() & 65535;
                        C0C8 c0c8 = c14f.A0d;
                        if (c0c8 == C0C8.CONNECTING || c0c8 == C0C8.CONNECT_SENT) {
                            long j3 = 0;
                            if (c14f.A0a > 0) {
                                jElapsedRealtime = SystemClock.elapsedRealtime() - c14f.A0a;
                            } else {
                                jElapsedRealtime = 0;
                            }
                            long j4 = this.A0F.A03().A0L * 1000;
                            long j5 = j4 - jElapsedRealtime;
                            if (j5 >= 0) {
                                j3 = j5 > j4 ? j4 : j5;
                            }
                            i2 = (int) (j3 / 1000);
                        } else {
                            i2 = 0;
                        }
                        int i4 = i2 + i;
                        if (i4 < Integer.MAX_VALUE) {
                            i3 = i4;
                        }
                        Integer num2 = C0RG.A01;
                        if (num != num2) {
                            c13r = new C13R(c14f, EnumC262814n.PUBACK, str, andIncrement, SystemClock.elapsedRealtime());
                            c13r.A00();
                            this.A0D.A0A(str, iA00, andIncrement, c13r.A01, 0, 0L, c14f.A0a);
                        } else if (anonymousClass130 == null) {
                            c13r = this.A0P.A02(c14f, EnumC262814n.PUBACK, str, andIncrement, i3);
                        } else {
                            c13r = this.A0P.A01(c14f, anonymousClass130, EnumC262814n.PUBACK, str, andIncrement, i3);
                        }
                        c14f.A05(c254511h, anonymousClass132, num, str, str2, bArr, andIncrement, j);
                        if (!"/mqtt_health_stats".equals(str) && num == num2) {
                            A0C();
                        }
                        return C11L.A01(c13r);
                    } catch (C14W e) {
                        C18960nH.A0R(this.A0d, e, "exception/publish");
                        A0A(c14f, C14T.A0J, C0RG.A01);
                        throw e;
                    }
                }
            } else {
                j2 = 0;
            }
            this.A0D.A0G("not_connected", str, null, iA00, 0, 0, 0, j2);
            return C072009u.A00;
        }
        throw new IllegalArgumentException();
    }
}
