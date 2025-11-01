package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qom */
/* loaded from: classes10.dex */
public final class C54094Qom {
    public static final long A0r = QVD.A00 / 2;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public AHU A0D;
    public C54033Qme A0E;
    public QGJ A0F;
    public AbstractC53766Qae A0G;
    public AbstractC53766Qae A0H;
    public QZ6 A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public long A0N;
    public long A0O;
    public final C53917Qif A0P;
    public final C54014Qlp A0Q;
    public final InterfaceC55724RnP A0R;
    public final InterfaceC56077RvR A0S;
    public final C53752QaJ A0T;
    public final QRI A0U;
    public final C53904QiK A0V;
    public final C52885Pv7 A0W;
    public final C53980QkI A0X;
    public final HashMap A0Y;
    public final List A0Z;
    public final Map A0a;
    public final Map A0b;
    public final Map A0c;
    public final ExecutorService A0d;
    public final AtomicInteger A0e;
    public final AtomicLong A0f;
    public final AtomicLong A0g;
    public final long A0h;
    public final C53926Qj3 A0i;
    public final InterfaceC55970RtT A0j;
    public final InterfaceC55826RqM A0k;
    public final ExecutorService A0l;
    public final ExecutorService A0m;
    public volatile long A0n;
    public volatile long A0o;
    public volatile long A0p;
    public volatile boolean A0q;

    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C54094Qom(C53917Qif c53917Qif, C54014Qlp c54014Qlp, InterfaceC55724RnP interfaceC55724RnP, InterfaceC56077RvR interfaceC56077RvR, C53926Qj3 c53926Qj3, QRI qri, C53904QiK c53904QiK, QZ6 qz6, InterfaceC55826RqM interfaceC55826RqM, C53980QkI c53980QkI) {
        boolean z;
        ThreadPoolExecutor threadPoolExecutorA03;
        HashMap mapA0E;
        int size;
        HashMap mapA0E2;
        int size2;
        AbstractC22361AkM.A0y(2, c53917Qif, qz6, c53926Qj3);
        C24750yX.A0G(interfaceC56077RvR, 8);
        this.A0X = c53980QkI;
        this.A0P = c53917Qif;
        this.A0R = interfaceC55724RnP;
        this.A0I = qz6;
        this.A0i = c53926Qj3;
        this.A0U = qri;
        this.A0k = interfaceC55826RqM;
        this.A0S = interfaceC56077RvR;
        this.A0Q = c54014Qlp;
        this.A0V = c53904QiK;
        QSX qsx = qz6.A0E;
        C52885Pv7 c52885Pv7 = new C52885Pv7();
        c52885Pv7.A0C = qsx;
        int iA0E = qsx.A0E();
        c52885Pv7.A04 = iA0E;
        int iA0F = qsx.A0F();
        c52885Pv7.A05 = iA0F;
        int iA0D = qsx.A0D();
        c52885Pv7.A03 = iA0D;
        c52885Pv7.A01 = qsx.A06();
        c52885Pv7.A02 = qsx.A07();
        c52885Pv7.A00 = qsx.A05();
        c52885Pv7.A06 = -1L;
        c52885Pv7.A07 = new P1K();
        long jNanoTime = System.nanoTime();
        P19 p19 = new P19();
        p19.A01 = -1L;
        p19.A02 = -1L;
        p19.A03 = false;
        p19.A00 = jNanoTime;
        c52885Pv7.A08 = p19;
        c52885Pv7.A0B = A02(iA0E, iA0F, iA0D);
        P1B p1b = new P1B();
        p1b.A08 = false;
        p1b.A05 = false;
        p1b.A07 = false;
        p1b.A01 = -1L;
        p1b.A00 = -1L;
        p1b.A03 = -1L;
        p1b.A02 = -1L;
        p1b.A06 = false;
        p1b.A04 = null;
        p1b.A09 = false;
        c52885Pv7.A09 = p1b;
        if (qsx.A0q() && qsx.A0U()) {
            z = true;
            if (!qsx.A0Z()) {
            }
        } else {
            z = false;
        }
        c52885Pv7.A0E = z;
        c52885Pv7.A0D = z && qsx.A0T();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0W = c52885Pv7;
        if (z) {
            Integer num = C0RG.A0N;
            C54044Qmv c54044Qmv = qz6.A0C;
            threadPoolExecutorA03 = (c54044Qmv == null || (mapA0E2 = c54044Qmv.A0E(PfR.A05)) == null || (size2 = mapA0E2.size()) == 0) ? null : c53917Qif.A03(num, size2);
        }
        this.A0l = threadPoolExecutorA03;
        Integer num2 = C0RG.A0C;
        C54044Qmv c54044Qmv2 = this.A0I.A0C;
        this.A0m = (c54044Qmv2 == null || (mapA0E = c54044Qmv2.A0E(PfR.A05)) == null || (size = mapA0E.size()) == 0) ? null : c53917Qif.A03(num2, size);
        this.A0d = c53917Qif.A01(C0RG.A03);
        this.A0j = this.A0I.A0B;
        this.A0c = AnonymousClass001.A0w();
        this.A0T = new C53752QaJ();
        this.A0Z = AnonymousClass001.A0t();
        long j = QVD.A00;
        this.A06 = j;
        this.A07 = j;
        this.A0n = -1L;
        this.A05 = -1L;
        this.A0b = AnonymousClass001.A0w();
        this.A0K = true;
        this.A0h = TimeUnit.SECONDS.toMicros(10L);
        this.A0g = new AtomicLong(0L);
        this.A0e = AbstractC50863Ofy.A18(0);
        this.A0f = new AtomicLong(0L);
        this.A0Y = AnonymousClass001.A0w();
        this.A0a = AnonymousClass001.A0w();
        QGL qgl = new QGL(this);
        Iterator itA12 = AnonymousClass001.A12(qri.A0D);
        while (itA12.hasNext()) {
            InterfaceC56024RuU interfaceC56024RuU = ((C54578RBn) C18P.A0g(itA12)).A00;
            if (interfaceC56024RuU == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC56024RuU.D1z(qgl);
        }
        if (c53904QiK != null) {
            c53904QiK.A03(this.A06);
        }
    }

    public static final long A00(C54094Qom c54094Qom, long j, long j2, long j3, boolean z, boolean z2) {
        AHU ahu;
        long j4 = j3;
        if (!z) {
            if (c54094Qom.A0I.A0E.A17() && (ahu = c54094Qom.A0D) != null) {
                ahu.A0C.compareAndSet(0L, System.nanoTime());
            }
            C54033Qme c54033Qme = c54094Qom.A0E;
            if (c54033Qme != null) {
                AbstractC50863Ofy.A1H(c54033Qme.A0D, 1);
            }
        }
        if (j3 == -1) {
            j4 = c54094Qom.A0p;
        }
        boolean z3 = false;
        PfR pfR = PfR.A05;
        ArrayList arrayListA04 = A04(pfR, c54094Qom, j4);
        if (!arrayListA04.isEmpty()) {
            if (!c54094Qom.A0I.A0E.A1F()) {
                AbstractC53766Qae abstractC53766Qae = c54094Qom.A0H;
                if (abstractC53766Qae != null) {
                    abstractC53766Qae.A01(j4);
                }
                AbstractC53766Qae abstractC53766Qae2 = c54094Qom.A0G;
                if (abstractC53766Qae2 != null) {
                    abstractC53766Qae2.A01(j4);
                }
            }
            if (j4 < j2) {
                if (!c54094Qom.A0J) {
                    AtomicLong atomicLong = new AtomicLong(c54094Qom.A0I.A0E.A2A() ? Long.MIN_VALUE : Long.MAX_VALUE);
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C52885Pv7 c52885Pv7 = c54094Qom.A0W;
                        c54094Qom.A0I(arrayListA04, atomicLong, j4);
                        c54094Qom.A08 += AbstractC50863Ofy.A0K(jCurrentTimeMillis);
                        c54094Qom.A00++;
                        c54094Qom.A0n = Math.min(j4, atomicLong.get());
                        if (c54094Qom.A0n < 0) {
                            c54094Qom.A0n = c54094Qom.A0p;
                        }
                        if (c52885Pv7.A09.A08) {
                            Iterator it = arrayListA04.iterator();
                            while (it.hasNext()) {
                                c54094Qom.A0L(pfR, AnonymousClass001.A0h(it)).AOP();
                            }
                            if (c54094Qom.A0n >= 0) {
                                c54094Qom.A0I(arrayListA04, null, c54094Qom.A0n);
                            }
                            Iterator it2 = arrayListA04.iterator();
                            while (it2.hasNext()) {
                                c54094Qom.A0L(pfR, AnonymousClass001.A0h(it2)).AQX();
                            }
                        }
                    } catch (CancellationException unused) {
                        A0F("demuxAndDecodeMediaCompositionRealtime decodeFrameAndAdvance CancellationException", new Object[0]);
                        return j4;
                    }
                }
                long j5 = j4;
                C52885Pv7 c52885Pv72 = c54094Qom.A0W;
                if (c52885Pv72.A09.A06 && c54094Qom.A0n > -1 && c54094Qom.A0I.A0E.A2A()) {
                    j5 = c54094Qom.A0n;
                }
                P1B p1b = c52885Pv72.A09;
                if ((!p1b.A08 || !p1b.A06 || ((!p1b.A05 || p1b.A07 || !c52885Pv72.A0D) && (p1b.A02 <= j5 || !c52885Pv72.A03()))) && !c54094Qom.A0J(arrayListA04, j, j5, z, z2)) {
                    return j4;
                }
                c54094Qom.A0p = Math.min(j4 + c54094Qom.A07, j2);
                c54094Qom.A07(pfR);
            }
        } else if (j4 < j2) {
            if (!c54094Qom.A0M) {
                c54094Qom.A0M = true;
                c54094Qom.A05();
            } else if ((c54094Qom.A05 + ((j4 - c54094Qom.A04) * 1000)) - System.nanoTime() > 30000000) {
                z3 = true;
            }
            c54094Qom.A0J = z3;
            if (!z3) {
                c54094Qom.A0p = Math.min(j4 + c54094Qom.A07, j2);
            }
        }
        return c54094Qom.A0p;
    }

    private final long A01(String str) {
        Object obj = this.A0c.get(PfR.A05);
        if (obj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object obj2 = ((Map) obj).get(str);
        if (obj2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long jA02 = ((C51764P1g) obj2).A02(TimeUnit.MICROSECONDS);
        if (jA02 < 0) {
            return 0L;
        }
        return jA02;
    }

    public static P14 A02(int i, int i2, int i3) {
        P1K p1k = new P1K();
        P14 p14 = new P14();
        p14.A02 = i;
        p14.A00 = i2;
        p14.A01 = i3;
        p14.A0D = null;
        p14.A0C = p1k;
        p14.A0A = 0;
        p14.A09 = 0;
        p14.A08 = 0;
        p14.A06 = Integer.MAX_VALUE;
        p14.A05 = 0;
        p14.A03 = 0;
        p14.A04 = 0;
        p14.A0B = 0;
        p14.A07 = 0;
        return p14;
    }

    private final ArrayList A03(PfR pfR, long j, long j2) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Map map = (Map) this.A0c.get(pfR);
        if (map != null) {
            boolean zA0f = this.A0I.A0E.A0f();
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            if (zA0f) {
                long j3 = this.A0o;
                C51764P1g c51764P1g = j2 > j3 ? new C51764P1g(TimeUnit.MICROSECONDS, 0L, j2 - j3) : null;
                boolean zA2H = this.A0I.A0E.A2H();
                C51764P1g c51764P1g2 = new C51764P1g(TimeUnit.MICROSECONDS, j, j2);
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    C51764P1g c51764P1g3 = (C51764P1g) entryA13.getValue();
                    if (c51764P1g3.A04(c51764P1g2, !C54063QnV.A05(pfR, this.A0I.A0E, strA0j, r5))) {
                        hashSetA0x2.add(strA0j);
                    }
                    if (c51764P1g != null && c51764P1g3.A04(c51764P1g, zA2H)) {
                        hashSetA0x2.add(strA0j);
                    }
                }
            } else {
                Iterator itA122 = AnonymousClass001.A12(map);
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    Object key = entryA132.getKey();
                    C51764P1g c51764P1g4 = (C51764P1g) entryA132.getValue();
                    TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                    boolean zA1S = AbstractC93754aD.A1S((j2 > c51764P1g4.A02(timeUnit) ? 1 : (j2 == c51764P1g4.A02(timeUnit) ? 0 : -1)));
                    boolean z = j > c51764P1g4.A01(timeUnit);
                    if (!zA1S && !z) {
                        hashSetA0x2.add(key);
                    }
                }
            }
            hashSetA0x.addAll(hashSetA0x2);
        }
        return AbstractC12100Xa.A0g(hashSetA0x);
    }

    public static final ArrayList A04(PfR pfR, C54094Qom c54094Qom, long j) {
        return C54063QnV.A00.A06(pfR, c54094Qom.A0I.A0E, c54094Qom.A0c, j);
    }

    private final void A05() {
        AHU ahu;
        this.A05 = (!this.A0I.A0E.A17() || (ahu = this.A0D) == null) ? System.nanoTime() : ahu.A00();
    }

    private final void A06(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long micros = timeUnit.toMicros(10L);
        this.A07 = j < 0 ? j < timeUnit.toNanos(-200L) ? TimeUnit.NANOSECONDS.toMicros(-j) : this.A07 + micros : j > timeUnit.toNanos(200L) ? A0r : Math.max(this.A07 - micros, A0r);
    }

    private final void A07(PfR pfR) throws ExecutionException, InterruptedException {
        HashSet hashSetA0y;
        ArrayList arrayListA04 = A04(pfR, this, this.A0p);
        long j = this.A0p;
        if (this.A0I.A0E.A10()) {
            j += 1000000;
        }
        ArrayList arrayListA03 = A03(pfR, this.A0p, j);
        Map map = this.A0b;
        Collection<?> collection = (Collection) map.get(pfR);
        if (collection != null) {
            arrayListA03.removeAll(collection);
            hashSetA0y = C18N.A0y(collection);
            hashSetA0y.removeAll(arrayListA04);
        } else {
            hashSetA0y = null;
        }
        A0A(pfR, hashSetA0y, this.A0p);
        A08(pfR, this.A0p, false);
        Iterator it = arrayListA03.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (this.A0I.A0E.A10()) {
                C53752QaJ c53752QaJ = this.A0T;
                Future futureA01 = c53752QaJ.A01(pfR, strA0h);
                if (futureA01 == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC56028RuZ interfaceC56028RuZ = (InterfaceC56028RuZ) futureA01.get();
                if (!interfaceC56028RuZ.BS2()) {
                    A0F("createDemuxDecodeWrapperCallable", new Object[0]);
                    Future futureSubmit = this.A0d.submit(new RY1(pfR, this, interfaceC56028RuZ, strA0h, true));
                    C24750yX.A0F(futureSubmit);
                    c53752QaJ.A03(pfR, interfaceC56028RuZ, strA0h, futureSubmit);
                }
            } else {
                A0L(pfR, strA0h).CuX(0L);
            }
        }
        map.put(pfR, C18N.A0y(arrayListA04));
    }

    private final void A08(PfR pfR, long j, boolean z) throws ExecutionException, InterruptedException {
        A09(pfR, A03(pfR, j, j + (this.A0I.A0E.A0j() ? this.A0N : Math.min(this.A0o - j, this.A0N))), z);
    }

    private final void A09(PfR pfR, List list, boolean z) throws ExecutionException, InterruptedException {
        C54044Qmv c54044Qmv = this.A0I.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (this.A0q) {
                A0F("maybePreloadDemuxDecodeWrappers: CancellationException", new Object[0]);
                throw new CancellationException();
            }
            C53752QaJ c53752QaJ = this.A0T;
            C24750yX.A0G(str, 1);
            C53752QaJ.A00(c53752QaJ);
            AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, c53752QaJ.A00);
            if (abstractMapA10 == null || abstractMapA10.get(str) == null) {
                if (PfR.A05 != pfR) {
                    A0F("maybePreloadDemuxDecodeWrappers: UnsupportedOperationException", new Object[0]);
                    throw AnonymousClass001.A0p();
                }
                C53980QkI c53980QkI = this.A0X;
                QZ6 qz6 = this.A0I;
                ExecutorService executorService = this.A0m;
                if (executorService == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC55826RqM interfaceC55826RqM = this.A0k;
                if (interfaceC55826RqM == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC56028RuZ interfaceC56028RuZA03 = C54063QnV.A03(this.A0i, pfR, c54044Qmv, qz6, interfaceC55826RqM, c53980QkI, str, this.A0c, executorService, this.A07, true);
                A0F("createDemuxDecodeWrapperCallable", new Object[0]);
                Future futureSubmit = this.A0d.submit(new RY1(pfR, this, interfaceC56028RuZA03, str, false));
                C24750yX.A0F(futureSubmit);
                c53752QaJ.A03(pfR, interfaceC56028RuZA03, str, futureSubmit);
            }
        }
        if (z) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                if (this.A0q) {
                    A0F("maybePreloadDemuxDecodeWrappers: ensureLoaded CancellationException", new Object[0]);
                    throw new CancellationException();
                }
                Future futureA01 = this.A0T.A01(pfR, strA0h);
                if (futureA01 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                futureA01.get();
            }
        }
    }

    private final void A0A(PfR pfR, Set set, long j) {
        Object obj;
        InterfaceC56028RuZ interfaceC56028RuZ;
        Set setKeySet;
        ArrayList arrayListA03 = A03(pfR, j, j + (this.A0I.A0E.A0j() ? this.A0N : this.A0h));
        if (set != null && this.A0I.A0E.A0i()) {
            arrayListA03.removeAll(set);
        }
        C53752QaJ c53752QaJ = this.A0T;
        C53752QaJ.A00(c53752QaJ);
        ConcurrentHashMap concurrentHashMap = c53752QaJ.A00;
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, concurrentHashMap);
        Iterator it = C18N.A0y((abstractMapA10 == null || (setKeySet = abstractMapA10.keySet()) == null) ? AnonymousClass001.A0t() : AnonymousClass001.A0v(setKeySet)).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!arrayListA03.contains(next)) {
                C24750yX.A0G(next, 1);
                C53752QaJ.A00(c53752QaJ);
                AbstractMap abstractMapA102 = AbstractC50863Ofy.A10(pfR, concurrentHashMap);
                if (abstractMapA102 != null) {
                    obj = abstractMapA102.get(next);
                    abstractMapA102.remove(next);
                } else {
                    obj = null;
                }
                AbstractMap abstractMapA103 = AbstractC50863Ofy.A10(pfR, c53752QaJ.A01);
                if (abstractMapA103 != null && (interfaceC56028RuZ = (InterfaceC56028RuZ) abstractMapA103.get(next)) != null && (interfaceC56028RuZ instanceof C54590RBz)) {
                    C54590RBz c54590RBz = (C54590RBz) interfaceC56028RuZ;
                    c53752QaJ.A03.addAndGet(c54590RBz.A05);
                    c53752QaJ.A02.addAndGet(c54590RBz.A01);
                }
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                CallableC51116OkM callableC51116OkM = new CallableC51116OkM(this, obj, 18);
                List list = this.A0Z;
                Future futureSubmit = this.A0d.submit(callableC51116OkM);
                C24750yX.A0C(futureSubmit);
                list.add(futureSubmit);
            }
        }
    }

    public static final void A0B(C54094Qom c54094Qom, long j) {
        A0F("resetPlayer", new Object[0]);
        c54094Qom.A0M = false;
        c54094Qom.A05 = -1L;
        c54094Qom.A04 = j;
        c54094Qom.A0J = false;
        if (c54094Qom.A0I.A0E.A17()) {
            c54094Qom.A07 = c54094Qom.A06;
        }
    }

    public static final void A0C(C54094Qom c54094Qom, InterfaceC56028RuZ interfaceC56028RuZ, AtomicLong atomicLong, long j, long j2) {
        long jNanoTime = System.nanoTime();
        interfaceC56028RuZ.AMu(j2 - j);
        long jA0J = AbstractC50863Ofy.A0J(jNanoTime);
        if (!interfaceC56028RuZ.BRA() && atomicLong != null) {
            boolean zA2A = c54094Qom.A0I.A0E.A2A();
            long j3 = atomicLong.get();
            atomicLong.set(zA2A ? Math.max(j3, interfaceC56028RuZ.Ahd() + j) : Math.min(j3, interfaceC56028RuZ.B1w() + j));
        }
        c54094Qom.A0g.addAndGet(jA0J);
        AtomicLong atomicLong2 = c54094Qom.A0f;
        atomicLong2.set(Math.max(atomicLong2.get(), jA0J));
        c54094Qom.A0e.incrementAndGet();
    }

    public static final void A0D(C54094Qom c54094Qom, String str, Function1 function1) {
        C53778Qax c53778QaxA08;
        C54044Qmv c54044Qmv = c54094Qom.A0I.A0C;
        if (c54044Qmv == null || (c53778QaxA08 = c54044Qmv.A08(PfR.A05, str)) == null) {
            throw AnonymousClass001.A0O();
        }
        Iterator itA10 = AnonymousClass001.A10(c53778QaxA08.A03);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            c53778QaxA08.A03((C51764P1g) function1.invoke(((C53906QiN) entryA13.getValue()).A00), null, AnonymousClass001.A0j(entryA13));
        }
    }

    public static final void A0E(C54094Qom c54094Qom, boolean z) {
        boolean z2;
        AbstractC53766Qae abstractC53766Qae = c54094Qom.A0G;
        if (abstractC53766Qae != null) {
            abstractC53766Qae.A00();
            z2 = true;
        } else {
            z2 = false;
        }
        QZ6 qz6 = c54094Qom.A0I;
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C51852P6j c51852P6jA02 = C54063QnV.A02(c54044Qmv, new RBZ(c54094Qom), new C54567RBc(c54094Qom), qz6.A0E);
        c54094Qom.A0G = c51852P6jA02;
        if (z2 && z) {
            c51852P6jA02.A01(c54094Qom.A0p);
        }
    }

    public static final void A0F(String str, Object... objArr) {
        AbstractC53801QbX.A02("MultipleTrackCoordinatorRealtime", str, Arrays.copyOf(objArr, objArr.length));
    }

    private final void A0G(List list) {
        Integer numValueOf;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C54044Qmv c54044Qmv = this.A0I.A0C;
            if (c54044Qmv == null || (numValueOf = Integer.valueOf(c54044Qmv.A05(PfR.A05, strA0h))) == null) {
                throw AnonymousClass001.A0O();
            }
            arrayListA0t.add(numValueOf);
        }
    }

    private final void A0H(List list, long j, boolean z, boolean z2, boolean z3) {
        Integer numValueOf;
        if (z2) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                C53904QiK c53904QiK = this.A0V;
                if (c53904QiK != null) {
                    long j2 = c53904QiK.A06;
                    long j3 = c53904QiK.A0B;
                    if (j2 > 0) {
                        c53904QiK.A0B = j3 + (jCurrentTimeMillis - j2);
                        C53904QiK.A02(c53904QiK, arrayListA0t, jCurrentTimeMillis);
                    } else {
                        c53904QiK.A0B = j3 + (jCurrentTimeMillis - c53904QiK.A05);
                        C52719PsB c52719PsB = c53904QiK.A0I;
                        c52719PsB.A00 = -1;
                        c52719PsB.A0A.clear();
                        c52719PsB.A09.clear();
                        c52719PsB.A0B = false;
                    }
                    c53904QiK.A06 = jCurrentTimeMillis;
                    c53904QiK.A09++;
                }
                if (z) {
                    Long lValueOf = c53904QiK != null ? Long.valueOf(jCurrentTimeMillis - c53904QiK.A04) : null;
                    C54014Qlp c54014Qlp = this.A0Q;
                    if (c54014Qlp != null) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        AbstractC44810L6p.A1N("first_frame_render_time_ms", mapA0w, jCurrentTimeMillis - j);
                        mapA0w.put("full_first_frame_render_time_ms", String.valueOf(lValueOf));
                        AbstractC44810L6p.A1O("is_first_frame_after_loop", mapA0w, z3);
                        C54014Qlp.A01(c54014Qlp, C18M.A00(1534), mapA0w);
                        return;
                    }
                    return;
                }
                return;
            }
            String strA0h = AnonymousClass001.A0h(it);
            C54044Qmv c54044Qmv = this.A0I.A0C;
            if (c54044Qmv == null || (numValueOf = Integer.valueOf(c54044Qmv.A05(PfR.A05, strA0h))) == null) {
                break;
            } else {
                arrayListA0t.add(numValueOf);
            }
        }
        throw AnonymousClass001.A0O();
    }

    private final void A0I(List list, AtomicLong atomicLong, long j) throws ExecutionException, InterruptedException, C52313PkT {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            InterfaceC56028RuZ interfaceC56028RuZA0L = A0L(PfR.A05, strA0h);
            if (interfaceC56028RuZA0L.BWP()) {
                this.A0A++;
            } else {
                long jA01 = A01(strA0h);
                if (this.A0I.A0E.A0U()) {
                    ExecutorService executorService = this.A0l;
                    if (executorService == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Future futureSubmit = executorService.submit(new RY2(this, interfaceC56028RuZA0L, atomicLong, jA01, j));
                    C24750yX.A0F(futureSubmit);
                    arrayListA0t.add(futureSubmit);
                } else {
                    A0C(this, interfaceC56028RuZA0L, atomicLong, jA01, j);
                }
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            ((Future) it2.next()).get();
        }
    }

    private final boolean A0J(List list, long j, long j2, boolean z, boolean z2) throws Exception {
        String str;
        long j3;
        AHU ahu;
        if (this.A0L && this.A0K) {
            this.A0L = false;
            AbstractC53794QbQ.A01("MultipleTrackCoordinator.warmup");
            Iterator itA12 = AnonymousClass001.A12(this.A0U.A0D);
            while (itA12.hasNext()) {
                InterfaceC56024RuU interfaceC56024RuU = ((C54578RBn) C18P.A0g(itA12)).A00;
                if (interfaceC56024RuU == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC56024RuU.DLQ();
            }
            AbstractC53794QbQ.A00();
            InterfaceC55970RtT interfaceC55970RtT = this.A0j;
            if (interfaceC55970RtT != null) {
                interfaceC55970RtT.onStart();
            }
        }
        if (j2 >= 0) {
            if (!this.A0J) {
                try {
                    this.A0O = System.nanoTime();
                    if (this.A0I.A0E.A1F()) {
                        AbstractC53766Qae abstractC53766Qae = this.A0H;
                        if (abstractC53766Qae != null) {
                            abstractC53766Qae.A01(j2);
                        }
                        AbstractC53766Qae abstractC53766Qae2 = this.A0G;
                        if (abstractC53766Qae2 != null) {
                            abstractC53766Qae2.A01(j2);
                        }
                    }
                    this.A0U.A01(j2);
                    long jNanoTime = System.nanoTime();
                    C52885Pv7 c52885Pv7 = this.A0W;
                    if (c52885Pv7.A09.A08) {
                        c52885Pv7.A02().A0B++;
                        long j4 = jNanoTime - c52885Pv7.A08.A00;
                        P14 p14A02 = c52885Pv7.A02();
                        int i = c52885Pv7.A02().A04;
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        p14A02.A04 = Math.max(i, (int) timeUnit.toMillis(j4));
                        P19 p19 = c52885Pv7.A08;
                        p19.A00 = jNanoTime;
                        if (!p19.A03) {
                            int millis = (int) timeUnit.toMillis(jNanoTime - p19.A02);
                            c52885Pv7.A02().A09 += millis;
                            c52885Pv7.A02().A08++;
                            c52885Pv7.A02().A06 = Math.min(c52885Pv7.A02().A06, millis);
                            P19 p192 = c52885Pv7.A08;
                            p192.A03 = true;
                            p192.A02 = p192.A01;
                        }
                    }
                } catch (Exception e) {
                    A0F("demuxAndDecodeMediaCompositionRealtime renderFrame Exception=%s", e);
                    if (!(e instanceof C55166Rbf)) {
                        throw e;
                    }
                }
            }
            QSX qsx = this.A0I.A0E;
            if (qsx.A0h() || qsx.A17()) {
                long jNanoTime2 = (!qsx.A0n() || (ahu = this.A0D) == null) ? System.nanoTime() : ahu.A00();
                this.A07 = this.A06;
                str = "MultipleTrackCoordinator.displayFrame()";
                if (this.A0M) {
                    j3 = this.A05 + ((this.A0p - this.A04) * 1000);
                    long j5 = j3 - jNanoTime2;
                    if (j5 <= 30000000) {
                        if (j5 < -30000000) {
                            A06(j5);
                            QGJ qgj = this.A0F;
                            if (qgj != null) {
                                Integer num = C0RG.A01;
                                C24750yX.A0G(num, 0);
                                RBW rbw = qgj.A00;
                                rbw.A0p.postDelayed(new RU6(rbw, num, null), 0L);
                            }
                        } else {
                            this.A0B += j5;
                            this.A02++;
                        }
                        this.A0I.A0E.A1v();
                        AbstractC53794QbQ.A01(str);
                        this.A0U.A00(TimeUnit.NANOSECONDS.toMicros(j3));
                        A0H(list, j, false, z, false);
                        AbstractC53794QbQ.A00();
                    }
                    this.A0J = true;
                    A0G(list);
                    return false;
                }
                this.A0I.A0E.A1v();
                A05();
                AbstractC53794QbQ.A01(str);
                this.A0U.A00(TimeUnit.NANOSECONDS.toMicros(this.A05));
                A0H(list, j, true, z, z2);
                AbstractC53794QbQ.A00();
                this.A0M = true;
            } else {
                long j6 = QVD.A01;
                str = "MultipleTrackCoordinator.displayFrame()";
                if (this.A0M) {
                    j3 = this.A05 + ((this.A0p - this.A04) * 1000);
                    AHU ahu2 = this.A0D;
                    long jNanoTime3 = j3 - (ahu2 == null ? System.nanoTime() : ahu2.A00());
                    if (jNanoTime3 > 30000000) {
                        A06(jNanoTime3);
                        this.A0J = true;
                        A0G(list);
                        return false;
                    }
                    if (jNanoTime3 < -30000000) {
                        A06(jNanoTime3);
                        QGJ qgj2 = this.A0F;
                        if (qgj2 != null) {
                            Integer num2 = C0RG.A01;
                            C24750yX.A0G(num2, 0);
                            RBW rbw2 = qgj2.A00;
                            rbw2.A0p.postDelayed(new RU6(rbw2, num2, null), 0L);
                        }
                    } else {
                        this.A0I.A0E.A1v();
                        AbstractC53794QbQ.A01(str);
                        this.A0U.A00(TimeUnit.NANOSECONDS.toMicros(j3));
                        A0H(list, j, false, z, false);
                        AbstractC53794QbQ.A00();
                    }
                } else {
                    qsx.A1v();
                    A05();
                    AbstractC53794QbQ.A01(str);
                    this.A0U.A00(TimeUnit.NANOSECONDS.toMicros(this.A05));
                    A0H(list, j, true, z, z2);
                    AbstractC53794QbQ.A00();
                    this.A0M = true;
                }
            }
            A0G(list);
            this.A09 += System.nanoTime() - this.A0O;
            this.A01++;
        }
        this.A0J = false;
        return true;
    }

    public final long A0K() {
        boolean z = this.A0M;
        AHU ahu = this.A0D;
        long jNanoTime = ahu == null ? System.nanoTime() : ahu.A00();
        long j = this.A05;
        long j2 = this.A04;
        if (!this.A0I.A0E.A17() || !z || j <= 0 || jNanoTime <= 0) {
            return this.A0p;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        return (timeUnit.toMicros(jNanoTime) - timeUnit.toMicros(j)) + j2;
    }

    public final InterfaceC56028RuZ A0L(PfR pfR, String str) throws ExecutionException, InterruptedException, C52313PkT {
        C24750yX.A0G(str, 1);
        Future futureA01 = this.A0T.A01(pfR, str);
        if (futureA01 == null) {
            A0F("getDemuxDecodeWrapperRealtime: Null future for presentationTrack=%s", str);
            throw new C52313PkT(AbstractC10760Rg.A0Z("Null future for presentationTrack=", str));
        }
        Object obj = futureA01.get();
        C24750yX.A0C(obj);
        return (InterfaceC56028RuZ) obj;
    }

    public final void A0M() {
        this.A0q = true;
        if (this.A0I.A0E.A0W()) {
            A0F("cancel: mDemuxDecodeWrapperManager.cancel", new Object[0]);
            C53752QaJ c53752QaJ = this.A0T;
            AbstractC53801QbX.A02("DemuxDecodeWrapperManager", "cancel", new Object[0]);
            Iterator<E> it = PfR.A00.iterator();
            while (it.hasNext()) {
                AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(it.next(), c53752QaJ.A01);
                if (abstractMapA10 != null) {
                    Iterator itA11 = AnonymousClass001.A11(abstractMapA10);
                    while (itA11.hasNext()) {
                        ((InterfaceC56028RuZ) C18N.A0o(itA11)).cancel();
                    }
                }
            }
        }
        if (this.A0I.A0E.A0S()) {
            Iterator itA12 = AnonymousClass001.A12(this.A0U.A0D);
            while (itA12.hasNext()) {
                InterfaceC56024RuU interfaceC56024RuU = AbstractC50865Og0.A0V(itA12).A00;
                if (interfaceC56024RuU != null) {
                    interfaceC56024RuU.cancel();
                }
            }
        }
    }

    public final void A0N() throws Throwable {
        Set setKeySet;
        A0F("releasePlayer", new Object[0]);
        QVZ.A00();
        try {
            QZR qzr = new QZR();
            C54033Qme c54033Qme = this.A0E;
            if (c54033Qme != null) {
                try {
                    AbstractC50863Ofy.A1H(c54033Qme.A0D, 5);
                } catch (Throwable th) {
                    QZR.A00(qzr, th);
                }
            }
            QVC.A01.clear();
            PfR pfR = PfR.A05;
            QZR qzr2 = new QZR();
            C53752QaJ c53752QaJ = this.A0T;
            C53752QaJ.A00(c53752QaJ);
            ConcurrentHashMap concurrentHashMap = c53752QaJ.A00;
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(pfR);
            Iterator it = ((concurrentHashMap2 == null || (setKeySet = concurrentHashMap2.keySet()) == null) ? AnonymousClass001.A0t() : AnonymousClass001.A0v(setKeySet)).iterator();
            while (it.hasNext()) {
                Future futureA01 = c53752QaJ.A01(pfR, AnonymousClass001.A0h(it));
                if (futureA01 != null && !futureA01.isCancelled()) {
                    try {
                        new P65(qzr2, (InterfaceC56028RuZ) futureA01.get(), 0).A00();
                    } catch (Throwable th2) {
                        A0F("releaseAllDemuxDecoderWrappersRealtime: Exception=%s", th2);
                    }
                }
            }
            C53752QaJ.A00(c53752QaJ);
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) c53752QaJ.A01.get(pfR);
            if (concurrentHashMap3 != null) {
                Iterator itA11 = AnonymousClass001.A11(concurrentHashMap3);
                while (itA11.hasNext()) {
                    InterfaceC56028RuZ interfaceC56028RuZ = (InterfaceC56028RuZ) C18N.A0o(itA11);
                    if (interfaceC56028RuZ != null && (interfaceC56028RuZ instanceof C54590RBz)) {
                        C54590RBz c54590RBz = (C54590RBz) interfaceC56028RuZ;
                        c53752QaJ.A03.addAndGet(c54590RBz.A05);
                        c53752QaJ.A02.addAndGet(c54590RBz.A01);
                    }
                }
            }
            concurrentHashMap.remove(pfR);
            List list = this.A0Z;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                try {
                    ((Future) it2.next()).get();
                } catch (Throwable th3) {
                    A0F("releaseAllDemuxDecoderWrappersRealtime: releaseCallable Exception=%s", th3);
                }
            }
            list.clear();
            qzr2.A02();
            th = null;
        } catch (Throwable th4) {
            th = th4;
        }
        AbstractC53766Qae abstractC53766Qae = this.A0H;
        if (abstractC53766Qae != null) {
            abstractC53766Qae.A00();
            this.A0H = null;
        }
        AbstractC53766Qae abstractC53766Qae2 = this.A0G;
        if (abstractC53766Qae2 != null) {
            abstractC53766Qae2.A00();
            this.A0G = null;
        }
        ExecutorService executorService = this.A0m;
        if (executorService != null) {
            executorService.shutdown();
        }
        this.A0d.shutdown();
        ExecutorService executorService2 = this.A0l;
        if (executorService2 != null) {
            executorService2.shutdown();
        }
        if (th == null) {
            return;
        }
        A0F("releasePlayer: releaseException=%s", th);
        throw th;
    }

    public final void A0O(long j) throws ExecutionException, P6I, InterruptedException, C52313PkT {
        AbstractC53766Qae abstractC53766Qae = this.A0H;
        if (abstractC53766Qae != null) {
            abstractC53766Qae.A01(j);
        }
        AbstractC53766Qae abstractC53766Qae2 = this.A0G;
        if (abstractC53766Qae2 != null) {
            abstractC53766Qae2.A01(j);
        }
        PfR pfR = PfR.A05;
        A0A(pfR, null, j);
        A08(pfR, j, true);
        Iterator it = A04(pfR, this, j).iterator();
        long jMax = Long.MAX_VALUE;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            InterfaceC56028RuZ interfaceC56028RuZA0L = A0L(pfR, strA0h);
            C54044Qmv c54044Qmv = this.A0I.A0C;
            if (c54044Qmv == null) {
                throw AnonymousClass001.A0O();
            }
            C53778Qax c53778QaxA08 = c54044Qmv.A08(pfR, strA0h);
            if (c53778QaxA08 == null) {
                throw new P6I();
            }
            long j2 = c53778QaxA08.A00;
            if (j2 < 0) {
                j2 = 0;
            }
            long jNanoTime = System.nanoTime();
            interfaceC56028RuZA0L.AMu(j - j2);
            this.A0g.addAndGet(AbstractC50863Ofy.A0J(jNanoTime));
            this.A0e.incrementAndGet();
            jMax = this.A0I.A0E.A2A() ? Math.max(jMax, interfaceC56028RuZA0L.Ahd() + j2) : Math.min(jMax, interfaceC56028RuZA0L.B1w() + j2);
        }
        this.A0n = jMax;
        this.A0U.A01(j);
    }

    public final void A0P(QGJ qgj, HashSet hashSet) throws ExecutionException, InterruptedException {
        C24750yX.A0G(hashSet, 1);
        this.A0F = qgj;
        QVZ.A00();
        Map map = this.A0c;
        map.clear();
        this.A0b.clear();
        PfR pfR = PfR.A05;
        QZ6 qz6 = this.A0I;
        InterfaceC56077RvR interfaceC56077RvR = this.A0S;
        map.put(pfR, C54063QnV.A04(interfaceC56077RvR, pfR, qz6));
        C54044Qmv c54044Qmv = this.A0I.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        PfR pfR2 = PfR.A02;
        HashMap mapA0E = c54044Qmv.A0E(pfR2);
        if (mapA0E != null && !mapA0E.isEmpty()) {
            int size = mapA0E.size();
            InterfaceC56001Ru4 interfaceC56001Ru4AJ3 = this.A0R.AJ3();
            C53862QhZ c53862QhZ = this.A0I.A0F;
            int i = c53862QhZ.A03;
            int i2 = c53862QhZ.A01;
            C24750yX.A0G(AbstractC53317QBy.A00, 3);
            C53447QHt c53447QHt = new C53447QHt();
            c53447QHt.A01 = i;
            c53447QHt.A00 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int iA00 = C54063QnV.A00(AbstractC12100Xa.A0g(C54063QnV.A04(interfaceC56077RvR, pfR2, this.A0I).values()));
            new C54044Qmv(new C53763Qaa());
            C52650Pqy c52650Pqy = new C52650Pqy();
            c52650Pqy.A01 = size;
            c52650Pqy.A02 = c53447QHt;
            c52650Pqy.A03 = c53447QHt;
            c52650Pqy.A04 = c54044Qmv;
            c52650Pqy.A00 = iA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (this.A0I.A0E.A1Q() && interfaceC56001Ru4AJ3.getWarmupDurationInSec() != 0 && !hashSet.isEmpty()) {
                interfaceC56001Ru4AJ3.AHU(c52650Pqy);
                C53980QkI c53980QkI = this.A0X;
                Context context = c53980QkI.A00;
                QZ6 qz62 = this.A0I;
                C53917Qif c53917Qif = this.A0P;
                QOL qol = new QOL(interfaceC56001Ru4AJ3, new C54545RAg(), null, qz62);
                Integer num = C0RG.A00;
                P67 p67 = new P67(context, c53917Qif, this.A0Q, qol, interfaceC56077RvR, this.A0F, qz62, c53980QkI, num);
                Handler handler = p67.A0D;
                AbstractC50863Ofy.A1H(handler, 3);
                AbstractC93734aB.A1I(handler, C18O.A09(hashSet, interfaceC56001Ru4AJ3.getWarmupDurationInSec()), 9);
                p67.A0F.A02.DLJ();
                AbstractC50863Ofy.A1H(handler, 5);
            }
            interfaceC56001Ru4AJ3.AHU(c52650Pqy);
            QZ6 qz63 = this.A0I;
            C53862QhZ c53862QhZ2 = qz63.A0F;
            int i3 = c53862QhZ2.A03;
            int i4 = c53862QhZ2.A01;
            QSX qsx = qz63.A0E;
            AHU ahu = new AHU(i3, i4, qsx.A03(), qsx.A02());
            C53980QkI c53980QkI2 = this.A0X;
            Context context2 = c53980QkI2.A00;
            QZ6 qz64 = this.A0I;
            C53917Qif c53917Qif2 = this.A0P;
            QOL qol2 = new QOL(interfaceC56001Ru4AJ3, ahu, null, qz64);
            Integer num2 = C0RG.A00;
            P66 p66 = new P66(context2, c53917Qif2, this.A0Q, qol2, interfaceC56077RvR, this.A0F, qz64, c53980QkI2, num2);
            this.A0E = p66;
            AbstractC50863Ofy.A1H(p66.A0D, 3);
            C54033Qme c54033Qme = this.A0E;
            if (c54033Qme == null) {
                throw AnonymousClass001.A0O();
            }
            this.A0D = c54033Qme.A0F.A02.B9Y();
        }
        this.A0o = AbstractC54082QoB.A03(interfaceC56077RvR, pfR, c54044Qmv, this.A0I.A0E.A2I());
        this.A0N = Math.min(TimeUnit.SECONDS.toMicros(2L), this.A0o);
        AbstractC53794QbQ.A01("MultipleTrackCoordinator.decoderPreloading");
        A08(pfR, 0L, true);
        AbstractC53794QbQ.A00();
        this.A0M = false;
        this.A05 = -1L;
        this.A04 = 0L;
        this.A0J = false;
        this.A0L = true;
        this.A0Y.clear();
        this.A0H = C54063QnV.A01(new C54569RBe(this), new C54571RBg(this), this.A0I.A0E, map);
        A0E(this, true);
    }

    public final void A0Q(Integer num, long j) throws Exception {
        C24750yX.A0G(num, 1);
        A0R(num, j, -1L, false, false);
    }

    public final void A0R(Integer num, long j, long j2, boolean z, boolean z2) throws Exception {
        long jCuX;
        Integer num2 = num;
        C24750yX.A0G(num2, 4);
        A0F("seekPlayer: playbackPositionUs=%s", C18N.A1a(j));
        this.A0n = this.A0p;
        this.A0p = Math.max(Math.min(j, this.A0o - 1), 0L);
        C52885Pv7 c52885Pv7 = this.A0W;
        long j3 = this.A0n;
        long j4 = this.A0p;
        HashMap map = this.A0Y;
        boolean z3 = !map.isEmpty();
        P1B p1b = c52885Pv7.A09;
        if (!p1b.A09) {
            if (z3) {
                num2 = C0RG.A01;
            }
            c52885Pv7.A0A = A02(c52885Pv7.A04, c52885Pv7.A05, c52885Pv7.A03);
            long jNanoTime = System.nanoTime();
            P19 p19 = new P19();
            p19.A01 = -1L;
            p19.A02 = -1L;
            p19.A03 = false;
            p19.A00 = jNanoTime;
            c52885Pv7.A08 = p19;
            c52885Pv7.A02().A0D = num2;
        }
        long jNanoTime2 = System.nanoTime();
        c52885Pv7.A06 = jNanoTime2;
        P19 p192 = c52885Pv7.A08;
        if (p192.A03 || p192.A02 < 0) {
            p192.A02 = jNanoTime2;
        }
        p192.A01 = jNanoTime2;
        boolean z4 = true;
        c52885Pv7.A02().A07++;
        p1b.A08 = true;
        p1b.A06 = false;
        p1b.A04 = null;
        p1b.A07 = z3;
        p1b.A01 = j4;
        p1b.A00 = j3;
        if (j4 > p1b.A03 && j4 > j3) {
            z4 = false;
        }
        p1b.A05 = z4;
        this.A0T.A02();
        PfR pfR = PfR.A05;
        ArrayList arrayListA04 = A04(pfR, this, this.A0n);
        if (z2) {
            P1B p1b2 = c52885Pv7.A09;
            long j5 = p1b2.A01;
            if (j5 < p1b2.A03 && j5 <= p1b2.A00 && c52885Pv7.A0D && !p1b2.A07) {
                Iterator it = arrayListA04.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        A0J(arrayListA04, -1L, this.A0n, true, false);
                        break;
                    } else if (A0L(pfR, AnonymousClass001.A0h(it)).Ahd() < 0) {
                        break;
                    }
                }
            }
        }
        c52885Pv7.A08.A03 = false;
        A0B(this, this.A0p);
        ArrayList arrayListA042 = A04(pfR, this, this.A0p);
        if (this.A0I.A0E.A0k()) {
            A07(pfR);
        } else {
            A0A(pfR, null, this.A0p);
            A09(pfR, arrayListA042, true);
            this.A0b.put(pfR, C18N.A0y(arrayListA042));
        }
        Iterator it2 = arrayListA042.iterator();
        long jMax = -1;
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            boolean zBRA = A0L(pfR, strA0h).BRA();
            A0F("seekTrackTo: trackType=%s, targetPtsUs=%s, presentationTrackName=%s", pfR, Long.valueOf(this.A0p), strA0h);
            InterfaceC56028RuZ interfaceC56028RuZA0L = A0L(pfR, strA0h);
            long jA01 = A01(strA0h);
            long j6 = this.A0p - jA01;
            P1B p1b3 = c52885Pv7.A09;
            if (!(p1b3.A05 && !p1b3.A07 && c52885Pv7.A0D) ? !(!c52885Pv7.A03() || (interfaceC56028RuZA0L.BRQ(j6) && (this.A0I.A0E.A2A() || j6 >= interfaceC56028RuZA0L.B1w()))) : !(j6 < interfaceC56028RuZA0L.Ahd() || interfaceC56028RuZA0L.BRQ(j6))) {
                if (map.containsKey(strA0h)) {
                    Object obj = map.get(strA0h);
                    if (obj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC56028RuZA0L.DJZ((C51764P1g) obj);
                }
                jCuX = interfaceC56028RuZA0L.CuX(j6) + jA01;
            } else {
                jCuX = -1;
            }
            if (!zBRA) {
                jMax = Math.max(jMax, jCuX);
            }
        }
        if (this.A0I.A0E.A18()) {
            Iterator it3 = A04(pfR, this, jMax).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                } else if (!arrayListA042.contains(it3.next())) {
                    jMax = -1;
                    break;
                }
            }
        }
        if (z2 && jMax > -1 && c52885Pv7.A03()) {
            A00(this, -1L, j2, jMax, true, false);
        }
        C54033Qme c54033Qme = this.A0E;
        if (c54033Qme != null) {
            AbstractC93734aB.A1I(c54033Qme.A0D, Long.valueOf(this.A0p), 4);
        }
        if (z) {
            A00(this, -1L, j2, -1L, true, false);
        }
    }

    public final boolean A0S() {
        C52885Pv7 c52885Pv7 = this.A0W;
        if (c52885Pv7.A09.A06 && this.A0n > -1) {
            this.A0p = Math.min(this.A0n, this.A0p);
            A0B(this, this.A0p);
        }
        P1B p1b = c52885Pv7.A09;
        if (p1b.A08) {
            int millis = (int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - c52885Pv7.A06);
            c52885Pv7.A02().A0C.A00(millis < c52885Pv7.A04 ? C0RG.A00 : millis < c52885Pv7.A05 ? C0RG.A01 : millis < c52885Pv7.A03 ? C0RG.A0C : C0RG.A0N);
            c52885Pv7.A02().A0A += millis;
            if (p1b.A06) {
                p1b.A09 = true;
                long j = p1b.A01;
                p1b.A03 = j;
                if (p1b.A05) {
                    p1b.A02 = j;
                }
            } else {
                p1b.A09 = false;
                p1b.A03 = -1L;
                p1b.A02 = -1L;
                c52885Pv7.A08.A00 = -1L;
                int i = ((long) c52885Pv7.A02().A0A) > 0 ? (c52885Pv7.A02().A0B * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) / c52885Pv7.A02().A0A : 0;
                P14 p14 = c52885Pv7.A0B;
                p14.A07 += c52885Pv7.A02().A07;
                p14.A0A += c52885Pv7.A02().A0A;
                p14.A09 += c52885Pv7.A02().A09;
                p14.A05 += c52885Pv7.A02().A04;
                p14.A03 = Math.max(p14.A03, c52885Pv7.A02().A03);
                c52885Pv7.A07.A00(i > c52885Pv7.A01 ? C0RG.A00 : i > c52885Pv7.A02 ? C0RG.A01 : i > c52885Pv7.A00 ? C0RG.A0C : C0RG.A0N);
                p14.A0B += c52885Pv7.A02().A0B;
                P1K p1k = p14.A0C;
                P1K p1k2 = c52885Pv7.A02().A0C;
                C24750yX.A0G(p1k2, 0);
                p1k.A02 += p1k2.A02;
                p1k.A00 += p1k2.A00;
                p1k.A01 += p1k2.A01;
                p1k.A03 += p1k2.A03;
                c52885Pv7.A02();
                c52885Pv7.A00();
                c52885Pv7.A01();
            }
            p1b.A08 = false;
            p1b.A05 = false;
        }
        this.A0n = -1L;
        this.A0T.A02();
        return !c52885Pv7.A09.A09;
    }
}
