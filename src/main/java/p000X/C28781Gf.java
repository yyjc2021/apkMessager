package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.common.util.TriState;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickEventImpl;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.CRC32;

/* renamed from: X.1Gf */
/* loaded from: classes2.dex */
public final class C28781Gf implements C4ET, InterfaceC872944g {
    public C0K3 A00;
    public AnonymousClass455 A01;
    public QuickEventImpl A02;
    public C1JX A03;
    public InterfaceC30961Qp[] A04;
    public InterfaceC89454Ff A05;
    public InterfaceC12750aj A06;
    public final InterfaceC17960lN A07;
    public final C28941Gz A08;
    public final QuickPerformanceLoggerGKs A09;
    public final Random A0A;
    public final ConcurrentLinkedQueue A0B;
    public final InterfaceC12750aj A0C;
    public final InterfaceC12750aj A0D;
    public final InterfaceC12750aj A0E;
    public final AwakeTimeSinceBootClock A0F;
    public final C1Gx A0G;
    public final C28921Gw A0H;
    public final C1FT A0I;
    public final ConcurrentLinkedQueue A0J;
    public final ReentrantLock A0K;
    public final InterfaceC12750aj A0L;
    public final InterfaceC12750aj A0M;
    public final InterfaceC12750aj A0N;
    public final InterfaceC12750aj A0O;
    public final InterfaceC12750aj A0P;
    public final InterfaceC12750aj A0Q;
    public final InterfaceC12750aj A0R;
    public final InterfaceC12750aj A0S;
    public final InterfaceC12750aj A0T;
    public final InterfaceC12750aj A0U;
    public final InterfaceC12750aj A0V;
    public final InterfaceC12750aj A0W;
    public volatile int A0X;
    public volatile TriState A0Y;
    public volatile TriState A0Z;
    public volatile TriState A0a;
    public volatile InterfaceC25060zl A0b;
    public volatile C0L7 A0c;
    public volatile InterfaceC09760Mm A0d;
    public volatile C1HO A0e;

    public C28781Gf(AwakeTimeSinceBootClock awakeTimeSinceBootClock, InterfaceC17960lN interfaceC17960lN, QuickPerformanceLoggerGKs quickPerformanceLoggerGKs, C1FT c1ft, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3, InterfaceC12750aj interfaceC12750aj4, InterfaceC12750aj interfaceC12750aj5, InterfaceC12750aj interfaceC12750aj6, InterfaceC12750aj interfaceC12750aj7, InterfaceC12750aj interfaceC12750aj8, InterfaceC12750aj interfaceC12750aj9, InterfaceC12750aj interfaceC12750aj10, InterfaceC12750aj interfaceC12750aj11, InterfaceC12750aj interfaceC12750aj12, InterfaceC12750aj interfaceC12750aj13, InterfaceC12750aj interfaceC12750aj14, InterfaceC12750aj interfaceC12750aj15, InterfaceC12750aj interfaceC12750aj16) {
        TriState triState = TriState.UNSET;
        this.A0Y = triState;
        this.A0Z = triState;
        this.A0a = triState;
        this.A0A = new Random();
        this.A0J = new ConcurrentLinkedQueue();
        this.A0B = new ConcurrentLinkedQueue();
        this.A0X = 0;
        this.A0K = new ReentrantLock();
        this.A0C = interfaceC12750aj;
        this.A0P = interfaceC12750aj2;
        this.A0M = interfaceC12750aj3;
        this.A0c = new C28811Gi(10);
        this.A0F = awakeTimeSinceBootClock;
        this.A07 = interfaceC17960lN;
        this.A0O = interfaceC12750aj4;
        this.A0L = interfaceC12750aj5;
        this.A0N = interfaceC12750aj10;
        this.A0D = interfaceC12750aj11;
        this.A09 = quickPerformanceLoggerGKs;
        AbstractC28911Gu.A01 = quickPerformanceLoggerGKs.enableTracing();
        this.A0E = interfaceC12750aj12;
        this.A0R = interfaceC12750aj13;
        this.A06 = interfaceC12750aj16;
        this.A0I = c1ft;
        C28921Gw c28921Gw = C28921Gw.A00;
        this.A0H = c28921Gw;
        this.A0G = new C1Gx();
        this.A0W = interfaceC12750aj9;
        this.A08 = new C28941Gz(awakeTimeSinceBootClock, new C28931Gy(), quickPerformanceLoggerGKs, c28921Gw, c1ft);
        this.A0Q = interfaceC12750aj6;
        this.A0T = interfaceC12750aj14;
        this.A0V = interfaceC12750aj7;
        this.A0S = interfaceC12750aj8;
        this.A0U = interfaceC12750aj15;
    }

    private long A00(int i) {
        C1JQ c1jq;
        QuickEventImpl quickEventImplA02;
        InterfaceC25060zl interfaceC25060zl = this.A0b;
        if (interfaceC25060zl != null) {
            C1JT c1jt = (C1JT) interfaceC25060zl;
            if (!c1jt.A03.getAndSet(true) && (quickEventImplA02 = C1JQ.A02((c1jq = c1jt.A02), TimeUnit.NANOSECONDS, 27787268, 0L, false)) != null) {
                quickEventImplA02.A04("markerId", i);
                c1jq.A00.execute(quickEventImplA02);
            }
        }
        AnonymousClass455 anonymousClass455 = this.A01;
        return (anonymousClass455 == null || !anonymousClass455.BYp()) ? AbstractC063205p.A00(this.A0c.Ckb(Integer.MAX_VALUE), 3, 1) : AbstractC063205p.A00;
    }

    public static long A01(C28781Gf c28781Gf, TimeUnit timeUnit, long j) {
        return j == -1 ? c28781Gf.A0F.nowNanos() : timeUnit.toNanos(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x009c, code lost:
    
        if (r9.isEmpty() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0057, code lost:
    
        if (r9.isEmpty() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0059, code lost:
    
        r5 = (int) r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x005a, code lost:
    
        if (r5 == 0) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x005c, code lost:
    
        if (r5 == 1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x005e, code lost:
    
        r1 = new java.util.zip.CRC32();
        r0 = r9.getBytes();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0074, code lost:
    
        if ((r1.getValue() % r5) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x008b, code lost:
    
        if (((int) r11) == 0) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long A02(String str, String str2, int i, long j, boolean z, boolean z2) {
        int i2;
        if (z) {
            return AbstractC063205p.A00(1, 7, 1);
        }
        if (z2) {
            return A00(i);
        }
        QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = this.A09;
        if (!quickPerformanceLoggerGKs.isAppIdBasedConfigWithSamplingFallbackEnabled() && C18P.A1Z(AbstractC33632Fsr.A00) && ((int) ((j >> 48) & 255)) == 19) {
            Set set = (Set) C18N.A0q(AbstractC33632Fsr.A02);
            Integer numValueOf = Integer.valueOf(i);
            if (set.add(numValueOf)) {
                ((AbstractCollection) AbstractC33632Fsr.A01.getValue()).add(numValueOf);
            }
        }
        if (!quickPerformanceLoggerGKs.enableSamplingBasisFixForNonRandomSampleMethod()) {
            if (str == null) {
                if (str2 != null) {
                }
            }
            i2 = (int) j;
            if (i2 != 0) {
                if (i2 != 1) {
                    CRC32 crc32 = new CRC32();
                    byte[] bytes = str.getBytes();
                    crc32.update(bytes);
                }
                return j;
            }
            return AbstractC063205p.A01;
        }
        int i3 = (int) ((j >> 32) & 255);
        if (i3 == 1) {
            if (quickPerformanceLoggerGKs.enableSamplingBasisFixForNonRandomSampleMethod()) {
                if (str == null) {
                    if (str2 != null) {
                    }
                }
                i2 = (int) j;
                if (i2 != 0) {
                }
                return AbstractC063205p.A01;
            }
            return AbstractC063205p.A00(this.A0c.Ckb((int) j), (int) ((j >> 48) & 255), 1);
        }
        if (i3 != 2) {
            if (i3 == 3) {
            }
            return AbstractC063205p.A01;
        }
    }

    public static InterfaceC14350dS A03(InterfaceC14350dS interfaceC14350dS) {
        AbstractC28911Gu.A02("qpl.ensurePerfStats");
        if (interfaceC14350dS == null) {
            AbstractC28911Gu.A00();
            return null;
        }
        try {
            if (!((AbstractC14360dT) interfaceC14350dS).A0I) {
                interfaceC14350dS.AVm();
            }
            return interfaceC14350dS;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EventBuilder A04(C063105o c063105o, String str, int i) {
        QuickEventImpl quickEventImplA00;
        C0MX c0mx;
        C31021Qv c31021Qv;
        AbstractC28911Gu.A04("qpl.markEventBuilderInternal", Integer.valueOf(i));
        try {
            InterfaceC89454Ff interfaceC89454Ff = this.A05;
            if (interfaceC89454Ff != null) {
                interfaceC89454Ff.BT5(i);
            }
            InterfaceC25060zl interfaceC25060zl = this.A0b;
            C0FE c0feBjh = interfaceC25060zl != null ? interfaceC25060zl.Bjh(i) : null;
            long jCurrentMonotonicTimestampNanos = currentMonotonicTimestampNanos();
            long jNow = this.A07.now();
            C0L7 c0l7 = this.A0c;
            long jBBe = c0l7.BBe(i);
            if (c0feBjh != null) {
                c0feBjh.A08 = jBBe;
            }
            AnonymousClass455 anonymousClass455 = this.A01;
            long jB0H = c0l7.B0H(i);
            boolean z = ((int) jBBe) == -1;
            boolean zA0V = A0V();
            boolean z2 = (A0X(this) || zA0V || (anonymousClass455 != null && anonymousClass455.Bag())) && (!c0l7.BZ6(i) || zA0V);
            long jA02 = A02(null, null, i, jBBe, z2, z);
            C1HQ c1hqA07 = A07(this);
            if (((int) jA02) == Integer.MAX_VALUE) {
                if (c1hqA07 != null) {
                    C1HR c1hr = c1hqA07.A04;
                    if (c1hr == null ? false : (c1hr.A01(i) == 0 && (c063105o == null || c1hr.A01(c063105o.A00) == 0)) ? false : true) {
                        quickEventImplA00 = QuickEventImpl.A00(this.A0F, TimeUnit.NANOSECONDS, i, 0, this.A0A.nextInt(Integer.MAX_VALUE), 0, jCurrentMonotonicTimestampNanos, true, true);
                    }
                } else if (c1hqA07 == null || !c1hqA07.A02(c063105o, i)) {
                    if (interfaceC25060zl != null && c0feBjh != null) {
                        interfaceC25060zl.Cqt(c0feBjh);
                    }
                    c0mx = C0MX.A00;
                } else {
                    quickEventImplA00 = QuickEventImpl.A00(this.A0F, TimeUnit.NANOSECONDS, i, 0, this.A0A.nextInt(Integer.MAX_VALUE), 0, jCurrentMonotonicTimestampNanos, true, true);
                    quickEventImplA00.A0H = this.A08.A0E(c0feBjh, i, 0, jB0H);
                }
                return c0mx;
            }
            int iNextInt = this.A0A.nextInt(Integer.MAX_VALUE);
            InterfaceC89454Ff interfaceC89454Ff2 = this.A05;
            if (interfaceC89454Ff2 != null) {
                interfaceC89454Ff2.BT4(i);
            }
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            InterfaceC89454Ff interfaceC89454Ff3 = this.A05;
            AwakeTimeSinceBootClock awakeTimeSinceBootClock = this.A0F;
            AbstractC28911Gu.A02("qpl.QuickEvent.allocateActiveEvent");
            quickEventImplA00 = new QuickEventImpl(awakeTimeSinceBootClock, interfaceC89454Ff3);
            quickEventImplA00.mMarkerId = i;
            quickEventImplA00.A09 = jA02;
            quickEventImplA00.A06 = jB0H;
            quickEventImplA00.A0O = z2;
            quickEventImplA00.A0P = z;
            quickEventImplA00.A08 = timeUnit.toNanos(jCurrentMonotonicTimestampNanos);
            quickEventImplA00.A0T = true;
            quickEventImplA00.A07 = timeUnit.toNanos(jCurrentMonotonicTimestampNanos);
            quickEventImplA00.A0A = jNow;
            quickEventImplA00.A02 = 0;
            quickEventImplA00.A04 = iNextInt;
            quickEventImplA00.A0M = (short) 1;
            quickEventImplA00.A01 = 0;
            quickEventImplA00.A0N = true;
            quickEventImplA00.A0Q = true;
            quickEventImplA00.A05 = 0L;
            quickEventImplA00.A0I = null;
            quickEventImplA00.A0J = null;
            AbstractC28911Gu.A00();
            quickEventImplA00.A0H = this.A08.A0E(c0feBjh, i, 0, jB0H);
            quickEventImplA00.A0E = c063105o;
            quickEventImplA00.A00 = 7;
            quickEventImplA00.A06 = jB0H;
            quickEventImplA00.A0K = str;
            if (c0feBjh != null) {
                c0feBjh.A0N = quickEventImplA00.A0N;
                c0feBjh.A02 = currentMonotonicTimestampNanos() - jCurrentMonotonicTimestampNanos;
            }
            InterfaceC89454Ff interfaceC89454Ff4 = this.A05;
            ThreadLocal threadLocal = C31021Qv.A04;
            C31021Qv c31021Qv2 = (C31021Qv) threadLocal.get();
            if (c31021Qv2 == null) {
                c31021Qv = new C31021Qv();
            } else {
                threadLocal.set(null);
                c31021Qv = c31021Qv2;
            }
            c31021Qv.A02 = quickEventImplA00;
            c31021Qv.A00 = this;
            c31021Qv.A01 = c0feBjh;
            c31021Qv.A03 = interfaceC89454Ff4;
            c0mx = c31021Qv;
            return c0mx;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private C063105o A05(int i, int i2) {
        AbstractC28911Gu.A04("qpl.resolveAndDeletePivotData", Integer.valueOf(i));
        try {
            return (C063105o) this.A0G.A00.remove(Long.valueOf(C28941Gz.A00(i, i2)));
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private C063105o A06(int i, int i2) {
        AbstractC28911Gu.A04("qpl.resolvePivotData", Integer.valueOf(i));
        try {
            return (C063105o) this.A0G.A00.get(Long.valueOf(C28941Gz.A00(i, i2)));
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    public static C1HQ A07(C28781Gf c28781Gf) {
        AbstractC28911Gu.A02("qpl.getListenersList");
        try {
            C1HO c1ho = c28781Gf.A0e;
            return c1ho == null ? C1HQ.A08 : c1ho.A04;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:277:0x0171 A[Catch: all -> 0x03c3, TryCatch #1 {all -> 0x03c3, blocks: (B:207:0x000c, B:209:0x0012, B:210:0x0016, B:216:0x0027, B:218:0x002b, B:222:0x003a, B:224:0x0048, B:233:0x006d, B:236:0x0075, B:237:0x007d, B:275:0x016c, B:277:0x0171, B:279:0x0175, B:282:0x017c, B:285:0x0191, B:286:0x0199, B:288:0x01b9, B:290:0x01c3, B:292:0x01c7, B:294:0x01d5, B:297:0x01df, B:299:0x01f2, B:301:0x0206, B:303:0x020e, B:305:0x0216, B:307:0x021a, B:309:0x0224, B:311:0x0235, B:312:0x023f, B:314:0x0249, B:316:0x024e, B:317:0x0258, B:319:0x025c, B:320:0x025e, B:323:0x0279, B:324:0x0287, B:331:0x02aa, B:333:0x02af, B:348:0x02f7, B:374:0x038d, B:376:0x0395, B:377:0x039b, B:380:0x03a5, B:378:0x039e, B:372:0x037b, B:390:0x03bf, B:391:0x03c2, B:321:0x0274, B:337:0x02c5, B:341:0x02dd, B:345:0x02ee, B:347:0x02f4, B:351:0x02fd, B:353:0x0303, B:356:0x031a, B:357:0x0322, B:359:0x032a, B:367:0x0368, B:369:0x036f, B:384:0x03b1, B:340:0x02db, B:336:0x02c3, B:283:0x018c, B:388:0x03ba, B:215:0x0025, B:361:0x0345, B:364:0x035a, B:366:0x0364, B:363:0x034e, B:225:0x004d, B:227:0x0051, B:229:0x0055, B:231:0x0061, B:238:0x0084, B:240:0x008e, B:242:0x00a8, B:244:0x00ae, B:270:0x0162, B:266:0x015b, B:272:0x0167, B:273:0x016a, B:325:0x0293, B:327:0x029a, B:328:0x02a2, B:330:0x02a6), top: B:397:0x000c, inners: #0, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0395 A[Catch: all -> 0x03c3, TryCatch #1 {all -> 0x03c3, blocks: (B:207:0x000c, B:209:0x0012, B:210:0x0016, B:216:0x0027, B:218:0x002b, B:222:0x003a, B:224:0x0048, B:233:0x006d, B:236:0x0075, B:237:0x007d, B:275:0x016c, B:277:0x0171, B:279:0x0175, B:282:0x017c, B:285:0x0191, B:286:0x0199, B:288:0x01b9, B:290:0x01c3, B:292:0x01c7, B:294:0x01d5, B:297:0x01df, B:299:0x01f2, B:301:0x0206, B:303:0x020e, B:305:0x0216, B:307:0x021a, B:309:0x0224, B:311:0x0235, B:312:0x023f, B:314:0x0249, B:316:0x024e, B:317:0x0258, B:319:0x025c, B:320:0x025e, B:323:0x0279, B:324:0x0287, B:331:0x02aa, B:333:0x02af, B:348:0x02f7, B:374:0x038d, B:376:0x0395, B:377:0x039b, B:380:0x03a5, B:378:0x039e, B:372:0x037b, B:390:0x03bf, B:391:0x03c2, B:321:0x0274, B:337:0x02c5, B:341:0x02dd, B:345:0x02ee, B:347:0x02f4, B:351:0x02fd, B:353:0x0303, B:356:0x031a, B:357:0x0322, B:359:0x032a, B:367:0x0368, B:369:0x036f, B:384:0x03b1, B:340:0x02db, B:336:0x02c3, B:283:0x018c, B:388:0x03ba, B:215:0x0025, B:361:0x0345, B:364:0x035a, B:366:0x0364, B:363:0x034e, B:225:0x004d, B:227:0x0051, B:229:0x0055, B:231:0x0061, B:238:0x0084, B:240:0x008e, B:242:0x00a8, B:244:0x00ae, B:270:0x0162, B:266:0x015b, B:272:0x0167, B:273:0x016a, B:325:0x0293, B:327:0x029a, B:328:0x02a2, B:330:0x02a6), top: B:397:0x000c, inners: #0, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x039e A[Catch: all -> 0x03c3, TRY_LEAVE, TryCatch #1 {all -> 0x03c3, blocks: (B:207:0x000c, B:209:0x0012, B:210:0x0016, B:216:0x0027, B:218:0x002b, B:222:0x003a, B:224:0x0048, B:233:0x006d, B:236:0x0075, B:237:0x007d, B:275:0x016c, B:277:0x0171, B:279:0x0175, B:282:0x017c, B:285:0x0191, B:286:0x0199, B:288:0x01b9, B:290:0x01c3, B:292:0x01c7, B:294:0x01d5, B:297:0x01df, B:299:0x01f2, B:301:0x0206, B:303:0x020e, B:305:0x0216, B:307:0x021a, B:309:0x0224, B:311:0x0235, B:312:0x023f, B:314:0x0249, B:316:0x024e, B:317:0x0258, B:319:0x025c, B:320:0x025e, B:323:0x0279, B:324:0x0287, B:331:0x02aa, B:333:0x02af, B:348:0x02f7, B:374:0x038d, B:376:0x0395, B:377:0x039b, B:380:0x03a5, B:378:0x039e, B:372:0x037b, B:390:0x03bf, B:391:0x03c2, B:321:0x0274, B:337:0x02c5, B:341:0x02dd, B:345:0x02ee, B:347:0x02f4, B:351:0x02fd, B:353:0x0303, B:356:0x031a, B:357:0x0322, B:359:0x032a, B:367:0x0368, B:369:0x036f, B:384:0x03b1, B:340:0x02db, B:336:0x02c3, B:283:0x018c, B:388:0x03ba, B:215:0x0025, B:361:0x0345, B:364:0x035a, B:366:0x0364, B:363:0x034e, B:225:0x004d, B:227:0x0051, B:229:0x0055, B:231:0x0061, B:238:0x0084, B:240:0x008e, B:242:0x00a8, B:244:0x00ae, B:270:0x0162, B:266:0x015b, B:272:0x0167, B:273:0x016a, B:325:0x0293, B:327:0x029a, B:328:0x02a2, B:330:0x02a6), top: B:397:0x000c, inners: #0, #4, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private QuickEventImpl A08(InterfaceC14350dS interfaceC14350dS, C1HQ c1hq, String str, String str2, TimeUnit timeUnit, int i, int i2, int i3, int i4, long j, boolean z) {
        boolean z2;
        QuickEventImpl quickEventImplA09;
        long jB0H;
        QuickEventImpl quickEventImplA01;
        C29961Lp c29961Lp;
        boolean z3;
        C1LP c1lpA01 = null;
        Integer numValueOf = Integer.valueOf(i);
        AbstractC28911Gu.A04("qpl.markerStart", numValueOf);
        try {
            InterfaceC25060zl interfaceC25060zl = this.A0b;
            C0FE c0feBjh = interfaceC25060zl != null ? interfaceC25060zl.Bjh(i) : null;
            C063105o c063105oA06 = A06(i, i2);
            int i5 = c063105oA06 == null ? i : c063105oA06.A01;
            InterfaceC89454Ff interfaceC89454Ff = this.A05;
            if (interfaceC89454Ff != null) {
                interfaceC89454Ff.BT5(i5);
            }
            boolean z4 = j == -1;
            long jA01 = A01(this, timeUnit, j);
            if ((i3 & 16) == 0) {
                AbstractC28911Gu.A02("qpl.crashResiliency");
                try {
                    InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                    if (interfaceC09760Mm == null || ((i3 & 2) == 0 && !this.A0c.Agw().BZ7(i5))) {
                        z2 = false;
                    } else {
                        interfaceC09760Mm.CnC(i5, i2, z);
                        z2 = true;
                    }
                    AbstractC28911Gu.A00();
                } catch (Throwable th) {
                    AbstractC28911Gu.A00();
                    throw th;
                }
            } else {
                z2 = false;
            }
            if (c0feBjh != null) {
                c0feBjh.A0D = this.A0F.nowNanos();
            }
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            AbstractC28911Gu.A04("qpl.restartExistingMarker", numValueOf);
            if (isMarkerOn(i, i2)) {
                C28941Gz c28941Gz = this.A08;
                long jNow = this.A07.now();
                InterfaceC14350dS interfaceC14350dSA03 = A03(interfaceC14350dS);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (!c1h1.A04(c1hq, jA00) || (quickEventImplA09 = c1h1.A01(jA00)) == null) {
                    quickEventImplA09 = null;
                    AbstractC28911Gu.A00();
                    if (quickEventImplA09 != null) {
                        InterfaceC89454Ff interfaceC89454Ff2 = this.A05;
                        if (interfaceC89454Ff2 != null) {
                            interfaceC89454Ff2.BT4(i);
                        }
                        if (interfaceC25060zl != null && c0feBjh != null) {
                            c0feBjh.A0N = true;
                            c0feBjh.A0M = true;
                            interfaceC25060zl.Cqw(c0feBjh, this.A0F.nowNanos());
                        }
                    }
                } else {
                    c29961Lp = quickEventImplA09.A0X;
                    c29961Lp.A00(c0feBjh);
                    try {
                        if (quickEventImplA09.A0E != c063105oA06) {
                            c28941Gz.A0D(c1hq, timeUnit2, i, i2, jA01);
                        } else if (C1H1.A00(c1hq, quickEventImplA09)) {
                            quickEventImplA09.A08 = timeUnit2.toNanos(jA01);
                            quickEventImplA09.A0T = z4;
                            quickEventImplA09.A07 = timeUnit2.toNanos(jA01);
                            quickEventImplA09.A0A = jNow;
                            quickEventImplA09.A0M = (short) 1;
                            AnonymousClass064 anonymousClass064 = quickEventImplA09.A0W;
                            synchronized (anonymousClass064) {
                                anonymousClass064.A06 = null;
                                anonymousClass064.A05 = null;
                                anonymousClass064.A03 = 0;
                                anonymousClass064.A0A.clear();
                                anonymousClass064.A0B.clear();
                                anonymousClass064.A02 = 0;
                                anonymousClass064.A00 = 0;
                                anonymousClass064.A04 = null;
                                anonymousClass064.A01 = -1;
                            }
                            quickEventImplA09.A0Y.clear();
                            quickEventImplA09.A0C = interfaceC14350dSA03;
                            quickEventImplA09.A0Q = !z;
                            C06R c06r = quickEventImplA09.A0D;
                            if (c06r != null) {
                                c06r.A01 = 0;
                                Arrays.fill(c06r.A06, (Object) null);
                                Arrays.fill(c06r.A04, (Object) null);
                                Arrays.fill(c06r.A05, (Object) null);
                            }
                            InterfaceC08480Fn interfaceC08480Fn = quickEventImplA09.A0G;
                            if (interfaceC08480Fn != null) {
                                C28941Gz.A09(c28941Gz, interfaceC08480Fn, quickEventImplA09.A06);
                            }
                            if (interfaceC14350dSA03 != null) {
                                quickEventImplA09.A06 |= 6442451728L;
                            } else {
                                quickEventImplA09.A0G = C28941Gz.A01(c0feBjh, c28941Gz, i, i2, quickEventImplA09.A06);
                            }
                            quickEventImplA09.A03++;
                            C1HR c1hr = c1hq.A04;
                            if (c1hr != null) {
                                C1HR.A00(c0feBjh, quickEventImplA09, c1hr, 3);
                            }
                            c29961Lp.A01(c0feBjh);
                            AbstractC28911Gu.A00();
                            if (quickEventImplA09 != null) {
                            }
                        }
                        c29961Lp.A01(c0feBjh);
                        quickEventImplA09 = null;
                        AbstractC28911Gu.A00();
                        if (quickEventImplA09 != null) {
                        }
                    } finally {
                        c29961Lp.A01(c0feBjh);
                    }
                }
                return quickEventImplA09;
            }
            AbstractC28911Gu.A00();
            if (c0feBjh != null) {
                c0feBjh.A0E = this.A0F.nowNanos();
            }
            quickEventImplA09 = A09(c0feBjh, c063105oA06, str, str2, timeUnit2, i, i2, i3, i4, jA01, z4, z);
            if (c0feBjh != null) {
                c0feBjh.A0C = this.A0F.nowNanos();
            }
            if (quickEventImplA09 != null && this.A0b != null) {
                InterfaceC25060zl interfaceC25060zl2 = this.A0b;
                int markerId = quickEventImplA09.getMarkerId();
                int i6 = quickEventImplA09.A04;
                C1JT c1jt = (C1JT) interfaceC25060zl2;
                int[] iArr = c1jt.A04;
                if (iArr != null) {
                    boolean z5 = Arrays.binarySearch(iArr, markerId) >= 0;
                    C1JQ c1jq = c1jt.A02;
                    QuickEventImpl quickEventImplA02 = C1JQ.A02(c1jq, timeUnit2, 27787271, 0L, z5);
                    if (quickEventImplA02 != null) {
                        quickEventImplA02.A04("tracked_marker_id", markerId);
                        quickEventImplA02.A04 = i6;
                        if (((int) ((quickEventImplA02.A09 >> 48) & 255)) != 11 || c1jt.A01.Bls(27787271)) {
                            c1jq.A00.execute(quickEventImplA02);
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        quickEventImplA09.A0S = z3;
                    }
                }
                return quickEventImplA09;
            }
            if (c0feBjh != null) {
                c0feBjh.A0J = this.A0F.nowNanos();
            }
            if (quickEventImplA09 == null) {
                A0S(this, "markerNotStarted", null, null, c063105oA06 == null ? i : c063105oA06.A01);
                int iNextInt = this.A0A.nextInt(Integer.MAX_VALUE);
                C28941Gz c28941Gz2 = this.A08;
                C0L7 c0l7 = this.A0c;
                int i7 = c063105oA06 == null ? i : c063105oA06.A01;
                long jA002 = C28941Gz.A00(i, i2);
                if (c1hq.A03(c063105oA06, i7, i3) || z2) {
                    if (c0l7.BZ6(i7)) {
                        c28941Gz2.A0J(c1hq, i7);
                    } else {
                        if (c1hq.A02(c063105oA06, i7)) {
                            jB0H = c0l7.B0H(i7);
                            c1lpA01 = C28941Gz.A01(c0feBjh, c28941Gz2, i, i2, jB0H);
                        } else {
                            jB0H = 0;
                        }
                        if (c0feBjh != null) {
                            c0feBjh.A09 = c28941Gz2.A02.nowNanos();
                        }
                        C1H1 c1h12 = c28941Gz2.A03;
                        quickEventImplA01 = c1h12.A01(jA002);
                        try {
                            try {
                                if (quickEventImplA01 == null) {
                                    quickEventImplA01 = QuickEventImpl.A00(c28941Gz2.A02, timeUnit2, i7, i2, iNextInt, i3, jA01, z4, !z);
                                    quickEventImplA01.A0X.A00(c0feBjh);
                                    c1h12.A03(quickEventImplA01, jA002);
                                } else {
                                    quickEventImplA01.A0X.A00(c0feBjh);
                                    quickEventImplA01.A08 = timeUnit2.toNanos(jA01);
                                    quickEventImplA01.A0T = z4;
                                }
                                quickEventImplA01.A06 = jB0H;
                                quickEventImplA01.A0G = c1lpA01;
                                quickEventImplA01.A0E = c063105oA06;
                                C1HR c1hr2 = c1hq.A04;
                                if (c1hr2 != null) {
                                    C1HR.A00(c0feBjh, quickEventImplA01, c1hr2, 1);
                                }
                                c29961Lp = quickEventImplA01.A0X;
                                if (c0feBjh != null) {
                                    c0feBjh.A05 = c28941Gz2.A02.nowNanos();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            quickEventImplA01.A0X.A01(c0feBjh);
                            throw th3;
                        }
                    }
                }
                if (this.A0b != null && c0feBjh != null) {
                    long jNowNanos = this.A0F.nowNanos();
                    c0feBjh.A08 = quickEventImplA09 != null ? this.A0c.BBe(i) : quickEventImplA09.A09;
                    c0feBjh.A0N = AnonymousClass001.A1S(quickEventImplA09);
                    this.A0b.Cqw(c0feBjh, jNowNanos);
                }
                return quickEventImplA09;
            }
            A0S(this, "onMarkerStart", null, null, quickEventImplA09.getMarkerId());
            InterfaceC14350dS interfaceC14350dSA032 = A03(interfaceC14350dS);
            quickEventImplA09.A0C = interfaceC14350dSA032;
            if (interfaceC14350dSA032 != null) {
                quickEventImplA09.A06 |= 6442451728L;
            }
            quickEventImplA09.A0E = c063105oA06;
            if (this.A09.setLoggerOnMarkerStart() && this.A0X == 3) {
                quickEventImplA09.A0F = (C1RR) this.A0C.get();
            }
            C28941Gz c28941Gz3 = this.A08;
            int i8 = c063105oA06 == null ? quickEventImplA09.mMarkerId : c063105oA06.A00;
            int i9 = quickEventImplA09.A02;
            long jA003 = C28941Gz.A00(i8, i9);
            C1LP c1lpA012 = C28941Gz.A01(c0feBjh, c28941Gz3, i8, i9, quickEventImplA09.A06);
            if (c0feBjh != null) {
                AwakeTimeSinceBootClock awakeTimeSinceBootClock = c28941Gz3.A02;
                c0feBjh.A09 = awakeTimeSinceBootClock.nowNanos();
                c0feBjh.A06 = awakeTimeSinceBootClock.nowNanos();
            }
            quickEventImplA09.A0G = c1lpA012;
            c28941Gz3.A04.set(quickEventImplA09);
            c29961Lp = quickEventImplA09.A0X;
            c29961Lp.A00(c0feBjh);
            try {
                c28941Gz3.A03.A03(quickEventImplA09, jA003);
                if (c0feBjh != null) {
                    c0feBjh.A0I = c28941Gz3.A02.nowNanos();
                }
                C1HR c1hr3 = c1hq.A04;
                if (c1hr3 != null) {
                    C1HR.A00(c0feBjh, quickEventImplA09, c1hr3, 1);
                }
                c29961Lp.A01(c0feBjh);
                if (c0feBjh != null) {
                    AwakeTimeSinceBootClock awakeTimeSinceBootClock2 = c28941Gz3.A02;
                    c0feBjh.A05 = awakeTimeSinceBootClock2.nowNanos();
                    c0feBjh.A07 = awakeTimeSinceBootClock2.nowNanos();
                }
                quickEventImplA01 = quickEventImplA09;
            } catch (Throwable th4) {
                throw th4;
            }
            if (c063105oA06 != null) {
                A0c(quickEventImplA01, "qpl_pivot_name", c063105oA06.A02);
                A0b(quickEventImplA01, "qpl_pivot_host", c063105oA06.A00);
            }
            if (this.A0b != null) {
                long jNowNanos2 = this.A0F.nowNanos();
                c0feBjh.A08 = quickEventImplA09 != null ? this.A0c.BBe(i) : quickEventImplA09.A09;
                c0feBjh.A0N = AnonymousClass001.A1S(quickEventImplA09);
                this.A0b.Cqw(c0feBjh, jNowNanos2);
            }
            return quickEventImplA09;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private QuickEventImpl A09(C0FE c0fe, C063105o c063105o, String str, String str2, TimeUnit timeUnit, int i, int i2, int i3, int i4, long j, boolean z, boolean z2) {
        int i5;
        long jBBe;
        boolean z3;
        AbstractC28911Gu.A04("qpl.maybeStartTrace", Integer.valueOf(i));
        if (c063105o == null) {
            i5 = i;
        } else {
            try {
                i5 = c063105o.A01;
            } finally {
                AbstractC28911Gu.A00();
            }
        }
        boolean z4 = false;
        if (i4 == -1) {
            AnonymousClass455 anonymousClass455 = this.A01;
            jBBe = this.A0c.BBe(i5);
            z3 = ((int) jBBe) == -1;
            boolean zA0V = A0V();
            if ((A0X(this) || zA0V || (anonymousClass455 != null && anonymousClass455.Bag())) && (!this.A0c.BZ6(i) || zA0V)) {
                z4 = true;
            }
        } else {
            jBBe = AbstractC063205p.A00(i4, 4, 1);
            z3 = false;
        }
        long jA02 = A02(str, str2, i5, jBBe, z4, z3);
        if (c0fe != null) {
            c0fe.A0F = this.A0F.nowNanos();
        }
        if (((int) jA02) == Integer.MAX_VALUE) {
            AbstractC28911Gu.A00();
            return null;
        }
        long jB0H = (i3 & 8) == 8 ? 0L : this.A0c.B0H(i5);
        int iNextInt = this.A0A.nextInt(Integer.MAX_VALUE);
        InterfaceC89454Ff interfaceC89454Ff = this.A05;
        if (interfaceC89454Ff != null) {
            interfaceC89454Ff.BT4(i5);
        }
        long jNow = this.A07.now();
        InterfaceC89454Ff interfaceC89454Ff2 = this.A05;
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = this.A0F;
        AbstractC28911Gu.A02("qpl.QuickEvent.allocateActiveEvent");
        QuickEventImpl quickEventImpl = new QuickEventImpl(awakeTimeSinceBootClock, interfaceC89454Ff2);
        quickEventImpl.mMarkerId = i5;
        quickEventImpl.A09 = jA02;
        quickEventImpl.A06 = jB0H;
        quickEventImpl.A0O = z4;
        quickEventImpl.A0P = z3;
        quickEventImpl.A08 = timeUnit.toNanos(j);
        quickEventImpl.A0T = z;
        quickEventImpl.A07 = timeUnit.toNanos(j);
        quickEventImpl.A0A = jNow;
        quickEventImpl.A02 = i2;
        quickEventImpl.A04 = iNextInt;
        quickEventImpl.A0M = (short) 1;
        quickEventImpl.A01 = i3;
        quickEventImpl.A0N = true;
        quickEventImpl.A0Q = !z2;
        quickEventImpl.A05 = 0L;
        quickEventImpl.A0I = str;
        quickEventImpl.A0J = str2;
        AbstractC28911Gu.A00();
        return quickEventImpl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0069, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x006d, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0A(int i, int i2, int i3, int i4, String str) {
        int i5 = i;
        AbstractC28911Gu.A04("qpl.markerAnnotate(int)", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                this.A08.A0H(c0feBjh, A07(this), str, i5, i2, i3);
                AbstractC28911Gu.A02("qpl.crashResiliency.annotate(int)");
                InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                if (interfaceC09760Mm != null) {
                    C063105o c063105oA06 = A06(i, i2);
                    if (c063105oA06 != null) {
                        i5 = c063105oA06.A01;
                    }
                    if ((i4 & 2) != 0 || this.A0c.Agw().AUF(i5, str) != -1) {
                        interfaceC09760Mm.Cn7(i5, i2, str, i3);
                    }
                }
                AbstractC28911Gu.A00();
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "int", false);
                }
            }
        } finally {
        }
    }

    private void A0B(int i, int i2, long j) {
        C28941Gz c28941Gz = this.A08;
        if (j != -1) {
            QuickEventImpl quickEventImplA01 = c28941Gz.A03.A01(C28941Gz.A00(i, i2));
            if (quickEventImplA01 != null) {
                C29961Lp c29961Lp = quickEventImplA01.A0X;
                c29961Lp.A00(null);
                try {
                    quickEventImplA01.A0B = j;
                } finally {
                    c29961Lp.A01(null);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x004d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0051, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0C(int i, int i2, long j, TimeUnit timeUnit, int i3) {
        AbstractC28911Gu.A04("qpl.markerDrop", Integer.valueOf(i));
        try {
            InterfaceC89454Ff interfaceC89454Ff = this.A05;
            if (interfaceC89454Ff != null) {
                interfaceC89454Ff.BT0(i);
            }
            C063105o c063105oA05 = A05(i, i2);
            int i4 = c063105oA05 == null ? i : c063105oA05.A01;
            AbstractC28911Gu.A02("qpl.crashResiliency");
            InterfaceC09760Mm interfaceC09760Mm = this.A0d;
            if ((i3 & 2) != 0 && interfaceC09760Mm != null) {
                interfaceC09760Mm.Cn9(i4, i2);
            }
            AbstractC28911Gu.A00();
            if (this.A08.A0D(A07(this), timeUnit, i, i2, j) != null) {
                A0S(this, "markerDrop", null, null, i);
            }
        } finally {
        }
    }

    private void A0D(int i, int i2, String str, double d) {
        AbstractC28911Gu.A04("qpl.markerAnnotate(double)", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (c1h1.A04(c1hqA07, jA00)) {
                    if (c0feBjh != null) {
                        C28941Gz.A02(c0feBjh, c28941Gz);
                    }
                    QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
                    if (quickEventImplA01 != null) {
                        if (c0feBjh != null) {
                            C28941Gz.A05(c0feBjh, c28941Gz);
                        }
                        C29961Lp c29961Lp = quickEventImplA01.A0X;
                        c29961Lp.A00(c0feBjh);
                        try {
                            if (C1H1.A00(c1hqA07, quickEventImplA01)) {
                                quickEventImplA01.A03(str, d);
                                if (c0feBjh != null) {
                                    C28941Gz.A04(c0feBjh, c28941Gz);
                                }
                                c1hqA07.A01(c0feBjh, quickEventImplA01);
                                if (c0feBjh != null) {
                                    C28941Gz.A03(c0feBjh, c28941Gz);
                                }
                            } else {
                                c29961Lp.A01(c0feBjh);
                            }
                        } finally {
                            c29961Lp.A01(c0feBjh);
                        }
                    } else if (c0feBjh != null) {
                        C28941Gz.A06(c0feBjh, c28941Gz);
                    }
                } else if (c0feBjh != null) {
                    C28941Gz.A07(c0feBjh, c28941Gz);
                }
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "double", false);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0069, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x006d, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0E(int i, int i2, String str, int i3, String str2) {
        int i4 = i;
        AbstractC28911Gu.A04("qpl.markerAnnotate(String)", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                this.A08.A0I(c0feBjh, A07(this), str, str2, i4, i2);
                AbstractC28911Gu.A02("qpl.crashResiliency.annotate(string)");
                InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                if (interfaceC09760Mm != null) {
                    C063105o c063105oA06 = A06(i, i2);
                    if (c063105oA06 != null) {
                        i4 = c063105oA06.A01;
                    }
                    if ((i3 & 2) != 0 || this.A0c.Agw().AUF(i4, str) != -1) {
                        interfaceC09760Mm.Cn8(i4, i2, str, str2);
                    }
                }
                AbstractC28911Gu.A00();
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "string", false);
                }
            }
        } finally {
        }
    }

    private void A0F(int i, int i2, String str, long j) {
        AbstractC28911Gu.A04("qpl.markerAnnotate(long)", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (c1h1.A04(c1hqA07, jA00)) {
                    if (c0feBjh != null) {
                        C28941Gz.A02(c0feBjh, c28941Gz);
                    }
                    QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
                    if (quickEventImplA01 != null) {
                        if (c0feBjh != null) {
                            C28941Gz.A05(c0feBjh, c28941Gz);
                        }
                        C29961Lp c29961Lp = quickEventImplA01.A0X;
                        c29961Lp.A00(c0feBjh);
                        try {
                            if (C1H1.A00(c1hqA07, quickEventImplA01)) {
                                quickEventImplA01.A8V(str, j);
                                if (c0feBjh != null) {
                                    C28941Gz.A04(c0feBjh, c28941Gz);
                                }
                                c1hqA07.A01(c0feBjh, quickEventImplA01);
                                if (c0feBjh != null) {
                                    C28941Gz.A03(c0feBjh, c28941Gz);
                                }
                            } else {
                                c29961Lp.A01(c0feBjh);
                            }
                        } finally {
                            c29961Lp.A01(c0feBjh);
                        }
                    } else if (c0feBjh != null) {
                        C28941Gz.A06(c0feBjh, c28941Gz);
                    }
                } else if (c0feBjh != null) {
                    C28941Gz.A07(c0feBjh, c28941Gz);
                }
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "long", false);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private void A0G(int i, int i2, String str, boolean z) {
        AbstractC28911Gu.A04("qpl.markerAnnotate(boolean)", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (c1h1.A04(c1hqA07, jA00)) {
                    if (c0feBjh != null) {
                        C28941Gz.A02(c0feBjh, c28941Gz);
                    }
                    QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
                    if (quickEventImplA01 != null) {
                        if (c0feBjh != null) {
                            C28941Gz.A05(c0feBjh, c28941Gz);
                        }
                        C29961Lp c29961Lp = quickEventImplA01.A0X;
                        c29961Lp.A00(c0feBjh);
                        try {
                            if (C1H1.A00(c1hqA07, quickEventImplA01)) {
                                quickEventImplA01.A05(str, z);
                                if (c0feBjh != null) {
                                    C28941Gz.A04(c0feBjh, c28941Gz);
                                }
                                c1hqA07.A01(c0feBjh, quickEventImplA01);
                                if (c0feBjh != null) {
                                    C28941Gz.A03(c0feBjh, c28941Gz);
                                }
                            } else {
                                c29961Lp.A01(c0feBjh);
                            }
                        } finally {
                            c29961Lp.A01(c0feBjh);
                        }
                    } else if (c0feBjh != null) {
                        C28941Gz.A06(c0feBjh, c28941Gz);
                    }
                } else if (c0feBjh != null) {
                    C28941Gz.A07(c0feBjh, c28941Gz);
                }
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "boolean", false);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private void A0H(int i, int i2, String str, boolean z, long j, TimeUnit timeUnit) {
        QuickEventImpl quickEventImplA08;
        if (str == null || (quickEventImplA08 = A08(null, A07(this), str, null, timeUnit, i, i2, 0, -1, j, z)) == null) {
            return;
        }
        C28941Gz.A08(null, A07(this), quickEventImplA08, "join_id", str);
        C28941Gz.A08(null, A07(this), quickEventImplA08, Property.SYMBOL_Z_ORDER_SOURCE, "client");
    }

    private void A0I(int i, int i2, String str, double[] dArr) {
        AbstractC28911Gu.A04("qpl.markerAnnotate(double[])", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (c1h1.A04(c1hqA07, jA00)) {
                    if (c0feBjh != null) {
                        C28941Gz.A02(c0feBjh, c28941Gz);
                    }
                    QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
                    if (quickEventImplA01 != null) {
                        if (c0feBjh != null) {
                            C28941Gz.A05(c0feBjh, c28941Gz);
                        }
                        C29961Lp c29961Lp = quickEventImplA01.A0X;
                        c29961Lp.A00(c0feBjh);
                        try {
                            if (C1H1.A00(c1hqA07, quickEventImplA01)) {
                                quickEventImplA01.A06(str, dArr);
                                if (c0feBjh != null) {
                                    C28941Gz.A04(c0feBjh, c28941Gz);
                                }
                                c1hqA07.A01(c0feBjh, quickEventImplA01);
                                if (c0feBjh != null) {
                                    C28941Gz.A03(c0feBjh, c28941Gz);
                                }
                            } else {
                                c29961Lp.A01(c0feBjh);
                            }
                        } finally {
                            c29961Lp.A01(c0feBjh);
                        }
                    } else if (c0feBjh != null) {
                        C28941Gz.A06(c0feBjh, c28941Gz);
                    }
                } else if (c0feBjh != null) {
                    C28941Gz.A07(c0feBjh, c28941Gz);
                }
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "double_array", false);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private void A0J(int i, int i2, String str, int[] iArr) {
        AbstractC28911Gu.A04("qpl.markerAnnotate(int[])", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (c1h1.A04(c1hqA07, jA00)) {
                    QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
                    if (quickEventImplA01 != null) {
                        if (c0feBjh != null) {
                            C28941Gz.A05(c0feBjh, c28941Gz);
                        }
                        C29961Lp c29961Lp = quickEventImplA01.A0X;
                        c29961Lp.A00(c0feBjh);
                        try {
                            if (C1H1.A00(c1hqA07, quickEventImplA01)) {
                                quickEventImplA01.A07(str, iArr);
                                if (c0feBjh != null) {
                                    C28941Gz.A04(c0feBjh, c28941Gz);
                                }
                                c1hqA07.A01(c0feBjh, quickEventImplA01);
                                if (c0feBjh != null) {
                                    C28941Gz.A03(c0feBjh, c28941Gz);
                                }
                            } else {
                                c29961Lp.A01(c0feBjh);
                            }
                        } finally {
                            c29961Lp.A01(c0feBjh);
                        }
                    } else if (c0feBjh != null) {
                        C28941Gz.A06(c0feBjh, c28941Gz);
                    }
                } else if (c0feBjh != null) {
                    C28941Gz.A07(c0feBjh, c28941Gz);
                }
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "int_array", false);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private void A0K(int i, int i2, String str, long[] jArr) {
        AbstractC28911Gu.A04("qpl.markerAnnotate(long[])", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (c1h1.A04(c1hqA07, jA00)) {
                    if (c0feBjh != null) {
                        C28941Gz.A02(c0feBjh, c28941Gz);
                    }
                    QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
                    if (quickEventImplA01 != null) {
                        if (c0feBjh != null) {
                            C28941Gz.A05(c0feBjh, c28941Gz);
                        }
                        C29961Lp c29961Lp = quickEventImplA01.A0X;
                        c29961Lp.A00(c0feBjh);
                        try {
                            if (C1H1.A00(c1hqA07, quickEventImplA01)) {
                                quickEventImplA01.A08(str, jArr);
                                if (c0feBjh != null) {
                                    C28941Gz.A04(c0feBjh, c28941Gz);
                                }
                                c1hqA07.A01(c0feBjh, quickEventImplA01);
                                if (c0feBjh != null) {
                                    C28941Gz.A03(c0feBjh, c28941Gz);
                                }
                            } else {
                                c29961Lp.A01(c0feBjh);
                            }
                        } finally {
                            c29961Lp.A01(c0feBjh);
                        }
                    } else if (c0feBjh != null) {
                        C28941Gz.A06(c0feBjh, c28941Gz);
                    }
                } else if (c0feBjh != null) {
                    C28941Gz.A07(c0feBjh, c28941Gz);
                }
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "long_array", false);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private void A0L(int i, int i2, String str, String[] strArr) {
        AbstractC28911Gu.A04("qpl.markerAnnotate(String[])", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (c1h1.A04(c1hqA07, jA00)) {
                    QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
                    if (quickEventImplA01 != null) {
                        if (c0feBjh != null) {
                            C28941Gz.A05(c0feBjh, c28941Gz);
                        }
                        C29961Lp c29961Lp = quickEventImplA01.A0X;
                        c29961Lp.A00(c0feBjh);
                        try {
                            if (C1H1.A00(c1hqA07, quickEventImplA01)) {
                                quickEventImplA01.A8X(str, strArr);
                                if (c0feBjh != null) {
                                    C28941Gz.A04(c0feBjh, c28941Gz);
                                }
                                c1hqA07.A01(c0feBjh, quickEventImplA01);
                                if (c0feBjh != null) {
                                    C28941Gz.A03(c0feBjh, c28941Gz);
                                }
                            } else {
                                c29961Lp.A01(c0feBjh);
                            }
                        } finally {
                            c29961Lp.A01(c0feBjh);
                        }
                    } else if (c0feBjh != null) {
                        C28941Gz.A06(c0feBjh, c28941Gz);
                    }
                } else if (c0feBjh != null) {
                    C28941Gz.A07(c0feBjh, c28941Gz);
                }
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "string_array", false);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private void A0M(int i, int i2, String str, boolean[] zArr) {
        QuickEventImpl quickEventImplA01;
        AbstractC28911Gu.A04("qpl.markerAnnotate(boolean[])", Integer.valueOf(i));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(i) : null;
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                long jA00 = C28941Gz.A00(i, i2);
                C1H1 c1h1 = c28941Gz.A03;
                if (c1h1.A04(c1hqA07, jA00) && (quickEventImplA01 = c1h1.A01(jA00)) != null) {
                    C29961Lp c29961Lp = quickEventImplA01.A0X;
                    c29961Lp.A00(c0feBjh);
                    try {
                        if (C1H1.A00(c1hqA07, quickEventImplA01)) {
                            quickEventImplA01.A09(str, zArr);
                            c1hqA07.A01(c0feBjh, quickEventImplA01);
                            c29961Lp.A01(c0feBjh);
                            if (c0feBjh != null) {
                                c0feBjh.A0N = true;
                            }
                        }
                    } finally {
                        c29961Lp.A01(c0feBjh);
                    }
                }
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "boolean_array", false);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private void A0N(C1HQ c1hq) {
        C1H1 c1h1 = this.A08.A03;
        AbstractC28911Gu.A02("qpl.activeTraces.forEachOpenTrace");
        try {
            for (QuickEventImpl quickEventImpl : c1h1.A00.A00.values()) {
                try {
                    C29961Lp c29961Lp = quickEventImpl.A0X;
                    c29961Lp.A00(null);
                    A0O(c1hq, quickEventImpl, false);
                    c29961Lp.A01(null);
                } finally {
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    public static void A0O(C1HQ c1hq, InterfaceC09780Mr interfaceC09780Mr, boolean z) {
        if (c1hq.A03(interfaceC09780Mr.B5l(), interfaceC09780Mr.getMarkerId(), interfaceC09780Mr.getFlags())) {
            if (interfaceC09780Mr.BGr() != null) {
                C1HR c1hr = c1hq.A04;
                if (c1hr != null) {
                    C1HR.A00(null, interfaceC09780Mr, c1hr, 6);
                    return;
                }
                return;
            }
            C77043ht c77043ht = new C77043ht(interfaceC09780Mr);
            c77043ht.A00 = interfaceC09780Mr.B11();
            C1HR c1hr2 = c1hq.A04;
            if (c1hr2 != null) {
                C1HR.A00(null, c77043ht, c1hr2, 1);
            }
            Iterator it = interfaceC09780Mr.AZC().A02().iterator();
            String str = null;
            int i = 0;
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (i % 2 == 0) {
                    str = strA0h;
                } else {
                    c77043ht.A01 = str;
                    c77043ht.A02 = strA0h;
                    c1hq.A01(null, c77043ht);
                }
                i++;
            }
            C06R c06rB6V = interfaceC09780Mr.B6V();
            if (c06rB6V != null) {
                int i2 = c06rB6V.A01;
                for (int i3 = 0; i3 < i2; i3++) {
                    String str2 = c06rB6V.A06[i3];
                    C06S c06s = c06rB6V.A04[i3];
                    long millis = TimeUnit.NANOSECONDS.toMillis(c06rB6V.A03[i3]);
                    long j = c06rB6V.A03[i3];
                    int i4 = c06rB6V.A02[i3];
                    c77043ht.A00 = j;
                    c1hq.A00(null, c06s, c77043ht, str2, i4, millis, j, false);
                }
            }
            if (z) {
                c77043ht.A00 = interfaceC09780Mr.B11() + interfaceC09780Mr.Akn();
                if (c1hr2 != null) {
                    C1HR.A00(null, c77043ht, c1hr2, 2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0116 A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:129:0x000f, B:131:0x0015, B:132:0x001b, B:138:0x002f, B:140:0x0033, B:144:0x0042, B:146:0x004c, B:154:0x006a, B:156:0x006f, B:218:0x0188, B:158:0x0076, B:160:0x007c, B:161:0x0084, B:163:0x0098, B:165:0x009d, B:187:0x00fe, B:191:0x0108, B:193:0x0116, B:194:0x011e, B:196:0x0125, B:215:0x0180, B:223:0x0190, B:226:0x01a0, B:228:0x01a8, B:229:0x01b0, B:233:0x01b9, B:235:0x01c3, B:237:0x01c9, B:239:0x01da, B:230:0x01b3, B:217:0x0185, B:137:0x002d, B:166:0x00a2, B:170:0x00b1, B:172:0x00b5, B:177:0x00c5, B:197:0x012a, B:199:0x0139, B:204:0x014e, B:207:0x0163, B:209:0x0169, B:210:0x016c, B:212:0x0172, B:214:0x0178, B:201:0x0146, B:203:0x014b, B:175:0x00c0, B:178:0x00d1, B:182:0x00e7, B:184:0x00f7, B:185:0x00fb, B:181:0x00dd, B:147:0x0051, B:149:0x0055, B:151:0x0059, B:153:0x0065), top: B:246:0x000f, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0125 A[Catch: all -> 0x01e4, TRY_LEAVE, TryCatch #1 {all -> 0x01e4, blocks: (B:129:0x000f, B:131:0x0015, B:132:0x001b, B:138:0x002f, B:140:0x0033, B:144:0x0042, B:146:0x004c, B:154:0x006a, B:156:0x006f, B:218:0x0188, B:158:0x0076, B:160:0x007c, B:161:0x0084, B:163:0x0098, B:165:0x009d, B:187:0x00fe, B:191:0x0108, B:193:0x0116, B:194:0x011e, B:196:0x0125, B:215:0x0180, B:223:0x0190, B:226:0x01a0, B:228:0x01a8, B:229:0x01b0, B:233:0x01b9, B:235:0x01c3, B:237:0x01c9, B:239:0x01da, B:230:0x01b3, B:217:0x0185, B:137:0x002d, B:166:0x00a2, B:170:0x00b1, B:172:0x00b5, B:177:0x00c5, B:197:0x012a, B:199:0x0139, B:204:0x014e, B:207:0x0163, B:209:0x0169, B:210:0x016c, B:212:0x0172, B:214:0x0178, B:201:0x0146, B:203:0x014b, B:175:0x00c0, B:178:0x00d1, B:182:0x00e7, B:184:0x00f7, B:185:0x00fb, B:181:0x00dd, B:147:0x0051, B:149:0x0055, B:151:0x0059, B:153:0x0065), top: B:246:0x000f, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0146 A[Catch: all -> 0x0184, TryCatch #0 {all -> 0x0184, blocks: (B:166:0x00a2, B:170:0x00b1, B:172:0x00b5, B:177:0x00c5, B:197:0x012a, B:199:0x0139, B:204:0x014e, B:207:0x0163, B:209:0x0169, B:210:0x016c, B:212:0x0172, B:214:0x0178, B:201:0x0146, B:203:0x014b, B:175:0x00c0, B:178:0x00d1, B:182:0x00e7, B:184:0x00f7, B:185:0x00fb, B:181:0x00dd), top: B:245:0x00a2, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0190 A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:129:0x000f, B:131:0x0015, B:132:0x001b, B:138:0x002f, B:140:0x0033, B:144:0x0042, B:146:0x004c, B:154:0x006a, B:156:0x006f, B:218:0x0188, B:158:0x0076, B:160:0x007c, B:161:0x0084, B:163:0x0098, B:165:0x009d, B:187:0x00fe, B:191:0x0108, B:193:0x0116, B:194:0x011e, B:196:0x0125, B:215:0x0180, B:223:0x0190, B:226:0x01a0, B:228:0x01a8, B:229:0x01b0, B:233:0x01b9, B:235:0x01c3, B:237:0x01c9, B:239:0x01da, B:230:0x01b3, B:217:0x0185, B:137:0x002d, B:166:0x00a2, B:170:0x00b1, B:172:0x00b5, B:177:0x00c5, B:197:0x012a, B:199:0x0139, B:204:0x014e, B:207:0x0163, B:209:0x0169, B:210:0x016c, B:212:0x0172, B:214:0x0178, B:201:0x0146, B:203:0x014b, B:175:0x00c0, B:178:0x00d1, B:182:0x00e7, B:184:0x00f7, B:185:0x00fb, B:181:0x00dd, B:147:0x0051, B:149:0x0055, B:151:0x0059, B:153:0x0065), top: B:246:0x000f, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x01a8 A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:129:0x000f, B:131:0x0015, B:132:0x001b, B:138:0x002f, B:140:0x0033, B:144:0x0042, B:146:0x004c, B:154:0x006a, B:156:0x006f, B:218:0x0188, B:158:0x0076, B:160:0x007c, B:161:0x0084, B:163:0x0098, B:165:0x009d, B:187:0x00fe, B:191:0x0108, B:193:0x0116, B:194:0x011e, B:196:0x0125, B:215:0x0180, B:223:0x0190, B:226:0x01a0, B:228:0x01a8, B:229:0x01b0, B:233:0x01b9, B:235:0x01c3, B:237:0x01c9, B:239:0x01da, B:230:0x01b3, B:217:0x0185, B:137:0x002d, B:166:0x00a2, B:170:0x00b1, B:172:0x00b5, B:177:0x00c5, B:197:0x012a, B:199:0x0139, B:204:0x014e, B:207:0x0163, B:209:0x0169, B:210:0x016c, B:212:0x0172, B:214:0x0178, B:201:0x0146, B:203:0x014b, B:175:0x00c0, B:178:0x00d1, B:182:0x00e7, B:184:0x00f7, B:185:0x00fb, B:181:0x00dd, B:147:0x0051, B:149:0x0055, B:151:0x0059, B:153:0x0065), top: B:246:0x000f, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01b3 A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:129:0x000f, B:131:0x0015, B:132:0x001b, B:138:0x002f, B:140:0x0033, B:144:0x0042, B:146:0x004c, B:154:0x006a, B:156:0x006f, B:218:0x0188, B:158:0x0076, B:160:0x007c, B:161:0x0084, B:163:0x0098, B:165:0x009d, B:187:0x00fe, B:191:0x0108, B:193:0x0116, B:194:0x011e, B:196:0x0125, B:215:0x0180, B:223:0x0190, B:226:0x01a0, B:228:0x01a8, B:229:0x01b0, B:233:0x01b9, B:235:0x01c3, B:237:0x01c9, B:239:0x01da, B:230:0x01b3, B:217:0x0185, B:137:0x002d, B:166:0x00a2, B:170:0x00b1, B:172:0x00b5, B:177:0x00c5, B:197:0x012a, B:199:0x0139, B:204:0x014e, B:207:0x0163, B:209:0x0169, B:210:0x016c, B:212:0x0172, B:214:0x0178, B:201:0x0146, B:203:0x014b, B:175:0x00c0, B:178:0x00d1, B:182:0x00e7, B:184:0x00f7, B:185:0x00fb, B:181:0x00dd, B:147:0x0051, B:149:0x0055, B:151:0x0059, B:153:0x0065), top: B:246:0x000f, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01da A[Catch: all -> 0x01e4, TRY_LEAVE, TryCatch #1 {all -> 0x01e4, blocks: (B:129:0x000f, B:131:0x0015, B:132:0x001b, B:138:0x002f, B:140:0x0033, B:144:0x0042, B:146:0x004c, B:154:0x006a, B:156:0x006f, B:218:0x0188, B:158:0x0076, B:160:0x007c, B:161:0x0084, B:163:0x0098, B:165:0x009d, B:187:0x00fe, B:191:0x0108, B:193:0x0116, B:194:0x011e, B:196:0x0125, B:215:0x0180, B:223:0x0190, B:226:0x01a0, B:228:0x01a8, B:229:0x01b0, B:233:0x01b9, B:235:0x01c3, B:237:0x01c9, B:239:0x01da, B:230:0x01b3, B:217:0x0185, B:137:0x002d, B:166:0x00a2, B:170:0x00b1, B:172:0x00b5, B:177:0x00c5, B:197:0x012a, B:199:0x0139, B:204:0x014e, B:207:0x0163, B:209:0x0169, B:210:0x016c, B:212:0x0172, B:214:0x0178, B:201:0x0146, B:203:0x014b, B:175:0x00c0, B:178:0x00d1, B:182:0x00e7, B:184:0x00f7, B:185:0x00fb, B:181:0x00dd, B:147:0x0051, B:149:0x0055, B:151:0x0059, B:153:0x0065), top: B:246:0x000f, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0P(C1HQ c1hq, String str, TimeUnit timeUnit, int i, int i2, int i3, long j, short s) {
        long j2;
        InterfaceC08480Fn interfaceC08480Fn;
        InterfaceC08480Fn interfaceC08480FnA0E;
        long jNowNanos;
        C1JT c1jt;
        C1JQ c1jq;
        String[] strArr;
        C1HQ c1hqA07 = c1hq;
        AbstractC28911Gu.A04("qpl.markerEnd", Integer.valueOf(i));
        try {
            InterfaceC25060zl interfaceC25060zl = this.A0b;
            C0FE c0feBjh = interfaceC25060zl != null ? interfaceC25060zl.Bjh(i) : null;
            C063105o c063105oA05 = A05(i, i2);
            int i4 = c063105oA05 == null ? i : c063105oA05.A01;
            InterfaceC89454Ff interfaceC89454Ff = this.A05;
            if (interfaceC89454Ff != null) {
                interfaceC89454Ff.BT1(i4);
            }
            boolean z = j == -1;
            long jA01 = A01(this, timeUnit, j);
            if ((i3 & 16) == 0) {
                AbstractC28911Gu.A02("qpl.crashResiliency");
                try {
                    InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                    if (interfaceC09760Mm != null && ((i3 & 2) != 0 || this.A0c.Agw().BZ7(i4))) {
                        interfaceC09760Mm.CnA(i4, i2);
                    }
                } finally {
                    AbstractC28911Gu.A00();
                }
            }
            if (c1hq == null) {
                c1hqA07 = A07(this);
            }
            if (c0feBjh != null) {
                c0feBjh.A0D = this.A0F.nowNanos();
            }
            C28941Gz c28941Gz = this.A08;
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            QuickEventImpl quickEventImplA02 = c28941Gz.A03.A02(C28941Gz.A00(i, i2));
            if (c0feBjh != null) {
                C28941Gz.A02(c0feBjh, c28941Gz);
            }
            if (quickEventImplA02 != null) {
                C29961Lp c29961Lp = quickEventImplA02.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    interfaceC08480Fn = quickEventImplA02.A0G;
                    j2 = quickEventImplA02.A06;
                    C06R c06r = quickEventImplA02.A0D;
                    if (str == null) {
                        interfaceC08480FnA0E = null;
                        c29961Lp.A01(c0feBjh);
                        if (interfaceC08480FnA0E == null) {
                        }
                    } else {
                        if (c06r != null) {
                            int i5 = 0;
                            while (true) {
                                if (i5 >= c06r.A01) {
                                    break;
                                }
                                if (!str.equals(c06r.A06[i5])) {
                                    i5++;
                                } else if (i5 >= 0) {
                                    interfaceC08480FnA0E = c06r.A05[i5];
                                    jA01 = quickEventImplA02.A08 + c06r.A03[i5];
                                }
                            }
                        }
                        String strA0k = AbstractC10760Rg.A0k("Point ", str, " is not found. You should endOnPoint only when point been reported");
                        if (c06r == null) {
                            strArr = null;
                        } else {
                            int i6 = c06r.A01;
                            strArr = new String[i6];
                            System.arraycopy(c06r.A06, 0, strArr, 0, i6);
                        }
                        C155247Mx c155247Mx = new C155247Mx(quickEventImplA02.mMarkerId, quickEventImplA02.A02, strA0k, strArr);
                        InterfaceC25060zl interfaceC25060zl2 = c28941Gz.A00;
                        if (interfaceC25060zl2 == null) {
                            throw c155247Mx;
                        }
                        interfaceC25060zl2.DBP(c155247Mx);
                        interfaceC08480FnA0E = null;
                        c29961Lp.A01(c0feBjh);
                        if (interfaceC08480FnA0E == null) {
                        }
                    }
                    if (c0feBjh != null) {
                        c0feBjh.A09 = c28941Gz.A02.nowNanos();
                    }
                    C28941Gz.A09(c28941Gz, interfaceC08480Fn, j2);
                    if (quickEventImplA02 == null) {
                        C29961Lp c29961Lp2 = quickEventImplA02.A0X;
                        c29961Lp2.A00(c0feBjh);
                        long nanos = timeUnit2.toNanos(jA01) - quickEventImplA02.A08;
                        quickEventImplA02.A0H = interfaceC08480FnA0E;
                        C063105o c063105o = quickEventImplA02.A0E;
                        if (!quickEventImplA02.A0N) {
                            boolean zA02 = c1hqA07.A02(c063105o, quickEventImplA02.getMarkerId());
                            boolean z2 = false;
                            if (zA02) {
                                z2 = true;
                                InterfaceC14350dS interfaceC14350dS = quickEventImplA02.A0C;
                                if (interfaceC14350dS != null) {
                                    interfaceC14350dS.AVn();
                                }
                            }
                            C28941Gz.A0A(quickEventImplA02, timeUnit2, jA01, s);
                            quickEventImplA02.A07 = timeUnit2.toNanos(jA01);
                            quickEventImplA02.A0M = s;
                            quickEventImplA02.A05 = nanos;
                            if (!quickEventImplA02.A0T) {
                                z = false;
                            }
                            quickEventImplA02.A0T = z;
                            if (c0feBjh != null) {
                                C28941Gz.A05(c0feBjh, c28941Gz);
                            }
                            C1HR c1hr = c1hqA07.A04;
                            if (c1hr != null) {
                                C1HR.A00(c0feBjh, quickEventImplA02, c1hr, 2);
                            }
                            if (c0feBjh != null) {
                                c0feBjh.A05 = c28941Gz.A02.nowNanos();
                            }
                            c29961Lp2.A01(c0feBjh);
                            if (!z2) {
                                quickEventImplA02 = null;
                            }
                        }
                    }
                    if (quickEventImplA02 != null) {
                        A0S(this, "markerEnd", null, null, i);
                        A0Q(quickEventImplA02, true);
                    }
                    if (interfaceC25060zl != null && c0feBjh != null) {
                        jNowNanos = this.A0F.nowNanos();
                        c0feBjh.A08 = quickEventImplA02 != null ? this.A0c.BBe(i) : quickEventImplA02.A09;
                        c0feBjh.A0N = quickEventImplA02 != null;
                        c1jt = (C1JT) interfaceC25060zl;
                        if (!C1JT.A00(c0feBjh, c1jt) && C1JT.A01(c0feBjh, c1jt)) {
                            long j3 = jNowNanos - c0feBjh.A0H;
                            c1jq = c1jt.A02;
                            QuickEventImpl quickEventImplA00 = C1JQ.A00(c0feBjh, c1jq, "MARKER_END_TIME", j3);
                            if (C1JQ.A06(c1jq)) {
                                C1JQ.A03(c0feBjh, c1jq, quickEventImplA00);
                                C1JQ.A05(c1jq, quickEventImplA00);
                            }
                        }
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            j2 = 0;
            interfaceC08480Fn = null;
            interfaceC08480FnA0E = c28941Gz.A0E(c0feBjh, i, i2, j2);
            if (c0feBjh != null) {
            }
            C28941Gz.A09(c28941Gz, interfaceC08480Fn, j2);
            if (quickEventImplA02 == null) {
            }
            if (quickEventImplA02 != null) {
            }
            if (interfaceC25060zl != null) {
                jNowNanos = this.A0F.nowNanos();
                c0feBjh.A08 = quickEventImplA02 != null ? this.A0c.BBe(i) : quickEventImplA02.A09;
                c0feBjh.A0N = quickEventImplA02 != null;
                c1jt = (C1JT) interfaceC25060zl;
                if (!C1JT.A00(c0feBjh, c1jt)) {
                    long j32 = jNowNanos - c0feBjh.A0H;
                    c1jq = c1jt.A02;
                    QuickEventImpl quickEventImplA002 = C1JQ.A00(c0feBjh, c1jq, "MARKER_END_TIME", j32);
                    if (C1JQ.A06(c1jq)) {
                    }
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    private void A0Q(QuickEventImpl quickEventImpl, boolean z) {
        String str;
        String str2;
        if (!z) {
            C0K3 c0k3 = this.A00;
            if (c0k3 != null) {
                c0k3.execute(new Runnable() { // from class: X.1Qt
                    public static final String __redex_internal_original_name = "QuickPerformanceLoggerImpl$$ExternalSyntheticLambda0";
                    public final /* synthetic */ C0K3 A00;
                    public final /* synthetic */ QuickEventImpl A01;
                    public final /* synthetic */ C28781Gf A02;

                    public /* synthetic */ RunnableC31001Qt(C0K3 c0k32, QuickEventImpl quickEventImpl2, C28781Gf this) {
                        c28781Gf = this;
                        quickEventImpl = quickEventImpl2;
                        c0k3 = c0k32;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C28781Gf c28781Gf = c28781Gf;
                        final QuickEventImpl quickEventImpl2 = quickEventImpl;
                        C0K3 c0k32 = c0k3;
                        SettableFuture settableFuture = new SettableFuture();
                        final C0K3 c0k33 = c28781Gf.A00;
                        C28781Gf.A0T(c0k33, "BackgroundExecution", "mature");
                        InterfaceC12750aj interfaceC12750aj = c28781Gf.A0D;
                        if (quickEventImpl2.BRB()) {
                            c28781Gf.A09.getMetadataGKs();
                            for (InterfaceC76333f4 interfaceC76333f4 : (Collection) interfaceC12750aj.get()) {
                                if (quickEventImpl2.BZG(interfaceC76333f4.BkF())) {
                                    C0EF c0efB04 = quickEventImpl2.B04();
                                    String strANL = interfaceC76333f4.ANL();
                                    C0EF.A00(c0efB04);
                                    c0efB04.A01.add(strANL);
                                    interfaceC76333f4.CLx(quickEventImpl2);
                                }
                            }
                        }
                        ListenableFuture listenableFuture = C1FJ.A01;
                        final C1JX c1jx = c28781Gf.A03;
                        if (c1jx != null && quickEventImpl2.BRB()) {
                            final C31081Rc metadataGKs = c28781Gf.A09.getMetadataGKs();
                            int[] iArr = C1JX.A0T;
                            int i = 0;
                            do {
                                final int i2 = iArr[i];
                                if ((quickEventImpl2.A06 & (1 << (i2 - 1))) != 0) {
                                    final SettableFuture settableFuture2 = new SettableFuture();
                                    C1E6.A05(listenableFuture).A00(new Runnable() { // from class: X.3iY
                                        public static final String __redex_internal_original_name = "QuickPerformanceLoggerImpl$$ExternalSyntheticLambda15";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C28781Gf c28781Gf2 = c28781Gf;
                                            C1JX c1jx2 = c1jx;
                                            int i3 = i2;
                                            C31081Rc c31081Rc = metadataGKs;
                                            final SettableFuture settableFuture3 = settableFuture2;
                                            QuickEventImpl quickEventImpl3 = quickEventImpl2;
                                            C0K3 c0k34 = c0k33;
                                            try {
                                                C4J1 c4j1A00 = c1jx2.A00(i3);
                                                if (c31081Rc != null && !c4j1A00.BWv(c31081Rc)) {
                                                    settableFuture3.set(null);
                                                    return;
                                                }
                                                int iB85 = c4j1A00.B85();
                                                InterfaceC08480Fn interfaceC08480Fn = quickEventImpl3.A0G;
                                                Object obj = interfaceC08480Fn == null ? null : interfaceC08480Fn.get(iB85);
                                                InterfaceC08480Fn interfaceC08480Fn2 = quickEventImpl3.A0H;
                                                Object obj2 = interfaceC08480Fn2 == null ? null : interfaceC08480Fn2.get(iB85);
                                                C0EF c0efB042 = quickEventImpl3.B04();
                                                String strB84 = c4j1A00.B84();
                                                C0EF.A00(c0efB042);
                                                c0efB042.A01.add(strB84);
                                                c4j1A00.ANI(quickEventImpl3, c4j1A00.BFH().cast(obj), c4j1A00.BEY().cast(obj2)).addListener(new Runnable() { // from class: X.3iZ
                                                    public static final String __redex_internal_original_name = "QuickPerformanceLoggerImpl$$ExternalSyntheticLambda17";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        settableFuture3.set(null);
                                                    }
                                                }, c0k34);
                                            } catch (Exception unused) {
                                                if (c28781Gf2.A09.isMetadataProvidersFixEnabled()) {
                                                    settableFuture3.set(null);
                                                }
                                            }
                                        }
                                    }, c0k33);
                                    listenableFuture = settableFuture2;
                                }
                                i++;
                            } while (i < 28);
                        }
                        C1E6.A0E(new C62922t0(c28781Gf, 7), C1E6.A05(listenableFuture).A00(new Runnable() { // from class: X.1Qy
                            public static final String __redex_internal_original_name = "QuickPerformanceLoggerImpl$$ExternalSyntheticLambda4";
                            public final /* synthetic */ QuickEventImpl A00;
                            public final /* synthetic */ C28781Gf A01;
                            public final /* synthetic */ SettableFuture A02;

                            public /* synthetic */ RunnableC31051Qy(final QuickEventImpl quickEventImpl22, final C28781Gf c28781Gf2, SettableFuture settableFuture3) {
                                c28781Gf = c28781Gf2;
                                quickEventImpl = quickEventImpl22;
                                settableFuture = settableFuture3;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC09520Lc[] interfaceC09520LcArr;
                                C28781Gf c28781Gf2 = c28781Gf;
                                QuickEventImpl quickEventImpl3 = quickEventImpl;
                                SettableFuture settableFuture3 = settableFuture;
                                try {
                                    C1HS c1hs = C28781Gf.A07(c28781Gf2).A03;
                                    if (c1hs != null) {
                                        C063105o c063105o = quickEventImpl3.A0E;
                                        if ((c063105o == null ? c1hs.A02(quickEventImpl3.getMarkerId(), 0) : c1hs.A02(c063105o.A00, 0) | c1hs.A02(c063105o.A01, 0)) != 0 && (interfaceC09520LcArr = c1hs.A02) != null) {
                                            for (int i3 = 0; i3 < interfaceC09520LcArr.length; i3++) {
                                            }
                                        }
                                    }
                                    InterfaceC30961Qp[] interfaceC30961QpArr = c28781Gf2.A04;
                                    if (interfaceC30961QpArr != null) {
                                        for (InterfaceC30961Qp interfaceC30961Qp : interfaceC30961QpArr) {
                                            interfaceC30961Qp.DKy(quickEventImpl3);
                                        }
                                    }
                                } finally {
                                    settableFuture3.set(quickEventImpl3);
                                }
                            }
                        }, c0k32), c0k32);
                        C1E6.A05(settableFuture3).A00(new Runnable() { // from class: X.1RL
                            public static final String __redex_internal_original_name = "QuickPerformanceLoggerImpl$$ExternalSyntheticLambda16";
                            public final /* synthetic */ QuickEventImpl A00;
                            public final /* synthetic */ C28781Gf A01;

                            public /* synthetic */ C1RL(final QuickEventImpl quickEventImpl22, final C28781Gf c28781Gf2) {
                                c28781Gf = c28781Gf2;
                                quickEventImpl = quickEventImpl22;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:138:0x00d1 A[PHI: r6
                              0x00d1: PHI (r6v1 int A[IMMUTABLE_TYPE]) = (r6v0 int), (r6v2 int) binds: [B:114:0x0064, B:116:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:97:0x0019  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                boolean z2;
                                C28781Gf c28781Gf2 = c28781Gf;
                                QuickEventImpl quickEventImpl3 = quickEventImpl;
                                C0K3 c0k34 = c28781Gf2.A00;
                                if (c0k34 == null) {
                                    C28781Gf.A0T(c0k34, "BackgroundExecution", "MATURE");
                                    throw C0RU.createAndThrow();
                                }
                                AnonymousClass455 anonymousClass455 = c28781Gf2.A01;
                                if (anonymousClass455 != null) {
                                    z2 = anonymousClass455.BVD();
                                }
                                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = c28781Gf2.A09;
                                if (quickPerformanceLoggerGKs.isAppIdBasedConfigWithSamplingFallbackEnabled() && quickPerformanceLoggerGKs.isSamplingFallbackEnabled() && C18P.A1Z(C77953jk.A01)) {
                                    if (((int) ((quickEventImpl3.A09 >> 48) & 255)) == 11 && !c28781Gf2.A0c.Bls(quickEventImpl3.mMarkerId)) {
                                        return;
                                    }
                                } else if (!quickPerformanceLoggerGKs.isAppIdBasedConfigWithSamplingFallbackEnabled() && C18P.A1Z(AbstractC33632Fsr.A00)) {
                                    C0K4 c0k4 = AbstractC33632Fsr.A01;
                                    int size = ((AbstractCollection) c0k4.getValue()).size();
                                    int i3 = 10;
                                    if (10 > size) {
                                        i3 = size;
                                        if (size != 0) {
                                            int[] iArr2 = new int[i3];
                                            for (int i4 = 0; i4 < i3; i4++) {
                                                Number number = (Number) ((ConcurrentLinkedQueue) c0k4.getValue()).poll();
                                                iArr2[i4] = number != null ? number.intValue() : -1;
                                            }
                                            quickEventImpl3.A07("qpl_internal__missing_config_marker_ids", iArr2);
                                        }
                                    }
                                }
                                if (!quickEventImpl3.A0N || z2) {
                                    return;
                                }
                                if (!quickPerformanceLoggerGKs.setLoggerOnMarkerStart() || (quickPerformanceLoggerGKs.setLoggerOnMarkerStart() && quickEventImpl3.A0F == null)) {
                                    quickEventImpl3.A0F = (C1RR) c28781Gf2.A0C.get();
                                }
                                if (C28781Gf.A0Y(c28781Gf2)) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    C06R c06r = quickEventImpl3.A0D;
                                    if (c06r != null) {
                                        for (int i5 = 0; i5 < c06r.A01; i5++) {
                                            long millis = TimeUnit.NANOSECONDS.toMillis(c06r.A03[i5]);
                                            String str3 = c06r.A06[i5];
                                            C06S c06s = c06r.A04[i5];
                                            sbA0k.append("<p:");
                                            sbA0k.append(str3);
                                            if (c06s != null) {
                                                sbA0k.append('=');
                                                sbA0k.append(c06s);
                                            }
                                            sbA0k.append(' ');
                                            sbA0k.append(millis);
                                            sbA0k.append("[ms]>");
                                        }
                                        sbA0k.append(' ');
                                    }
                                    AnonymousClass064 anonymousClass064 = quickEventImpl3.A0W;
                                    if (!anonymousClass064.A02().isEmpty()) {
                                        Iterator it = anonymousClass064.A02().iterator();
                                        String str4 = null;
                                        int i6 = 0;
                                        while (it.hasNext()) {
                                            String strA0h = AnonymousClass001.A0h(it);
                                            i6++;
                                            if (i6 % 2 == 0) {
                                                AnonymousClass001.A1G(sbA0k);
                                                sbA0k.append(str4);
                                                sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                                                sbA0k.append(strA0h);
                                            } else {
                                                str4 = strA0h;
                                            }
                                        }
                                    }
                                    if (!quickEventImpl3.A0Y.isEmpty()) {
                                        sbA0k.append(" ");
                                        sbA0k.append(quickEventImpl3.A01());
                                    }
                                    quickEventImpl3.B04();
                                    sbA0k.append(" metadata=");
                                    sbA0k.append(quickEventImpl3.B04().A01());
                                    Locale locale = Locale.US;
                                    InterfaceC12750aj interfaceC12750aj2 = c28781Gf2.A0E;
                                    interfaceC12750aj2.get();
                                    String strA00 = AbstractC105524xO.A00(quickEventImpl3.mMarkerId);
                                    interfaceC12750aj2.get();
                                    String strA002 = AbstractC065906w.A00(quickEventImpl3.A0L);
                                    Integer numValueOf = Integer.valueOf(quickEventImpl3.Akm());
                                    boolean z3 = quickEventImpl3.A0P;
                                    boolean z4 = quickEventImpl3.A0O;
                                    int i7 = (int) ((quickEventImpl3.A09 >> 32) & 255);
                                    C28781Gf.A0R(c28781Gf2, String.format(locale, "%s %s %s %d[ms]%s %s (1:%d) %s", "QPLSent - ", strA00, strA002, numValueOf, "", C1SD.A00(i7, z3, z4), Integer.valueOf(i7), sbA0k.toString()), 4);
                                }
                                c0k34.execute(quickEventImpl3);
                                c28781Gf2.A02 = quickEventImpl3;
                            }
                        }, c0k32);
                    }
                });
                return;
            } else {
                A0T(c0k32, "BackgroundExecution", "MATURE");
                throw C0RU.createAndThrow();
            }
        }
        if (this.A0X == 3) {
            while (quickEventImpl2 != null) {
                A0Q(quickEventImpl2, false);
                quickEventImpl2 = (QuickEventImpl) this.A0J.poll();
            }
            return;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A0J;
        if (concurrentLinkedQueue.size() < 15000) {
            concurrentLinkedQueue.add(quickEventImpl2);
            return;
        }
        concurrentLinkedQueue.clear();
        RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("Postponed events queue is full");
        if (this.A0b == null) {
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.A0B;
            if (concurrentLinkedQueue2.size() < 10) {
                concurrentLinkedQueue2.add(runtimeExceptionA0T);
                return;
            } else {
                str = "QuickPerformanceLoggerImpl";
                str2 = "SoftError occurred, but was not reported: error queue is full";
            }
        } else {
            InterfaceC25060zl interfaceC25060zl = this.A0b;
            if (interfaceC25060zl != null) {
                interfaceC25060zl.Cqb(runtimeExceptionA0T);
                return;
            } else {
                str = "QuickPerformanceLoggerImpl";
                str2 = "SoftError occurred, but was not reported: health monitor is off";
            }
        }
        C18960nH.A0H(str, str2, runtimeExceptionA0T);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.1Gf) */
    public static synchronized void A0R(C28781Gf c28781Gf, String str, int i) {
        synchronized (c28781Gf) {
            int length = str.length();
            int i2 = ((length + SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) - 1) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            int i3 = 0;
            while (i3 < i2) {
                String strA0Z = AbstractC10760Rg.A0Z(i3 > 0 ? "..." : "", str.substring(i3 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, Math.min((i3 + 1) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, length)));
                if (i != 2) {
                    C18960nH.A0F("QuickPerformanceLoggerImpl", strA0Z);
                }
                i3++;
            }
        }
    }

    public static void A0S(C28781Gf c28781Gf, String str, String str2, String str3, int i) {
        if (A0X(c28781Gf)) {
            StringBuilder sbA0n = AnonymousClass001.A0n(str);
            sbA0n.append(": ");
            c28781Gf.A0E.get();
            sbA0n.append(AbstractC105524xO.A00(i));
            sbA0n.append(" (");
            sbA0n.append(i);
            sbA0n.append(") ");
            if (str2 == null) {
                str2 = "";
            }
            sbA0n.append(str2);
            sbA0n.append(str3 == null ? "" : ":");
            if (str3 == null) {
                str3 = "";
            }
            A0R(c28781Gf, AnonymousClass001.A0e(str3, sbA0n), 2);
        }
    }

    public static void A0T(Object obj, String str, String str2) {
        if (obj == null) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A12("Component ", str, " should already be resolved, but was not. Check if the ", str2, " is a correct stage, or a stack trace: why it is called earlier then expected?"));
        }
    }

    private void A0U(Map map, int i, long j, short s) {
        QuickEventImpl quickEventImplA09 = A09(null, A06(i, 0), null, null, TimeUnit.NANOSECONDS, i, 0, 0, -1, -1L, true, true);
        if (quickEventImplA09 != null) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    quickEventImplA09.A8W((String) entry.getKey(), (String) entry.getValue());
                }
            }
            quickEventImplA09.A05 = j;
            quickEventImplA09.A0L = s;
            quickEventImplA09.A0A = this.A07.now();
            quickEventImplA09.A08 = this.A0F.nowNanos();
            quickEventImplA09.A0M = (short) 1;
            A0Q(quickEventImplA09, true);
        }
    }

    private boolean A0V() {
        AnonymousClass455 anonymousClass455 = this.A01;
        if (anonymousClass455 == null) {
            return false;
        }
        if (this.A0a == TriState.UNSET) {
            this.A0a = anonymousClass455.Bb8();
        }
        return this.A0a.asBoolean(false);
    }

    private boolean A0W(C0L7 c0l7, QuickEventImpl quickEventImpl) {
        long jA02 = quickEventImpl.A09;
        int i = (int) ((jA02 >> 48) & 255);
        if (i != 4) {
            if (i != 10) {
                return quickEventImpl.A0N;
            }
            AnonymousClass455 anonymousClass455 = this.A01;
            C063105o c063105o = quickEventImpl.A0E;
            int i2 = c063105o != null ? c063105o.A01 : quickEventImpl.mMarkerId;
            long jBBe = c0l7.BBe(i2);
            boolean z = ((int) jBBe) == -1;
            boolean zA0V = A0V();
            jA02 = A02(quickEventImpl.A0I, quickEventImpl.A0J, i2, jBBe, (A0X(this) || zA0V || (anonymousClass455 != null && anonymousClass455.Bag())) && (!this.A0c.BZ6(i2) || zA0V), z);
            quickEventImpl.A09 = jA02;
        }
        int i3 = (int) jA02;
        boolean z2 = (i3 == Integer.MAX_VALUE || i3 == 0) ? false : true;
        quickEventImpl.A0N = z2;
        return z2;
    }

    public static boolean A0X(C28781Gf c28781Gf) {
        if (!A0Y(c28781Gf)) {
            AnonymousClass455 anonymousClass455 = c28781Gf.A01;
            if (anonymousClass455 == null) {
                return false;
            }
            if (c28781Gf.A0Z == TriState.UNSET) {
                c28781Gf.A0Z = anonymousClass455.BZl();
            }
            if (!c28781Gf.A0Z.asBoolean(false)) {
                return false;
            }
        }
        return true;
    }

    public static boolean A0Y(C28781Gf c28781Gf) {
        AnonymousClass455 anonymousClass455 = c28781Gf.A01;
        if (anonymousClass455 == null) {
            return false;
        }
        if (c28781Gf.A0Y == TriState.UNSET) {
            c28781Gf.A0Y = anonymousClass455.BZk();
        }
        return c28781Gf.A0Y.asBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0Z(C28781Gf c28781Gf, String str) {
        boolean z;
        if (str != null) {
            z = str.isEmpty();
        }
        InterfaceC25060zl interfaceC25060zl = c28781Gf.A0b;
        if (z && interfaceC25060zl != null) {
            interfaceC25060zl.DBP(new NullPointerException());
        }
        return !z;
    }

    public void A0a() {
        int i;
        QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = this.A09;
        if (quickPerformanceLoggerGKs.enableHealthCounters()) {
            InterfaceC12750aj interfaceC12750aj = this.A06;
            if (quickPerformanceLoggerGKs.getHealthCountersBufferSize() == 1) {
                i = 100;
            } else if (quickPerformanceLoggerGKs.getHealthCountersBufferSize() == 2) {
                i = 200;
            } else {
                if (quickPerformanceLoggerGKs.getHealthCountersBufferSize() != 3) {
                    InterfaceC25060zl interfaceC25060zl = this.A0b;
                    if (interfaceC25060zl != null) {
                        interfaceC25060zl.Cqb(AnonymousClass001.A0L("Invalid health counters buffer size. Buffer size must be an enum 1, 2 or 3"));
                        return;
                    }
                    return;
                }
                i = 400;
            }
            InterfaceC89454Ff interfaceC89454Ff = (InterfaceC89454Ff) interfaceC12750aj.get();
            this.A05 = interfaceC89454Ff;
            if (interfaceC89454Ff != null) {
                interfaceC89454Ff.BTC(i);
            }
        }
    }

    public void A0b(QuickEventImpl quickEventImpl, String str, int i) {
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(int)", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(quickEventImpl.mMarkerId) : null;
                C1HQ c1hqA07 = A07(this);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A04(str, i);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    AbstractC28911Gu.A02("qpl.crashResiliency.annotate(int)");
                    try {
                        InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                        if (interfaceC09760Mm != null && this.A0c.Agw().AUF(quickEventImpl.getMarkerId(), str) != -1) {
                            interfaceC09760Mm.Cn7(quickEventImpl.getMarkerId(), quickEventImpl.A02, str, i);
                        }
                        AbstractC28911Gu.A00();
                        if (this.A0b != null && c0feBjh != null) {
                            this.A0b.Cqu(c0feBjh, "int", true);
                        }
                    } catch (Throwable th) {
                        AbstractC28911Gu.A00();
                        throw th;
                    }
                } catch (Throwable th2) {
                    c29961Lp.A01(c0feBjh);
                    throw th2;
                }
            }
            AbstractC28911Gu.A00();
        } catch (Throwable th3) {
            AbstractC28911Gu.A00();
            throw th3;
        }
    }

    public void A0c(QuickEventImpl quickEventImpl, String str, String str2) {
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(String)", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(quickEventImpl.mMarkerId) : null;
                C28941Gz.A08(c0feBjh, A07(this), quickEventImpl, str, str2);
                AbstractC28911Gu.A02("qpl.crashResiliency.annotate(string)");
                InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                if (interfaceC09760Mm != null && this.A0c.Agw().AUF(quickEventImpl.getMarkerId(), str) != -1) {
                    interfaceC09760Mm.Cn8(quickEventImpl.getMarkerId(), quickEventImpl.A02, str, str2);
                }
                AbstractC28911Gu.A00();
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqu(c0feBjh, "string", true);
                }
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    public void A0d(QuickEventImpl quickEventImpl, String str, String str2, TimeUnit timeUnit, int i, int i2, long j) {
        C06S c06s;
        AbstractC28911Gu.A04("qpl.markerPointEvent", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (A0Z(this, str)) {
                C0FE c0feBjh = this.A0b != null ? this.A0b.Bjh(quickEventImpl.mMarkerId) : null;
                boolean z = j == -1;
                long jA01 = A01(this, timeUnit, j);
                C28941Gz c28941Gz = this.A08;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                boolean z2 = !z;
                C1HQ c1hqA07 = A07(this);
                if (str2 != null) {
                    c06s = new C06S();
                    c06s.A00("__key", str2);
                    c06s.A03 = true;
                } else {
                    c06s = null;
                }
                c28941Gz.A0G(c0feBjh, c06s, c1hqA07, quickEventImpl, str, timeUnit2, i, i2, jA01, z2);
                A0S(this, "markerPoint", str, str2, quickEventImpl.mMarkerId);
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqv(c0feBjh);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // p000X.C0N2
    public void Bih(int i, int i2, String str, int i3) {
        if (A0Z(this, str)) {
            this.A08.A0H(null, C1HQ.A08, str, i, i2, i3);
        }
    }

    @Override // p000X.C0N2
    public void Bii(int i, int i2, String str, String str2) {
        if (A0Z(this, str)) {
            this.A08.A0I(null, C1HQ.A08, str, str2, i, i2);
        }
    }

    @Override // p000X.C0N2
    public void Bil(int i, int i2, short s, long j, TimeUnit timeUnit) {
        A0P(A07(this), null, timeUnit, i, i2, (this.A09.aggregateCrashEvents() ? 128 : 32) | 16 | 64, j, s);
    }

    @Override // p000X.C0N2
    public void Biq(int i, int i2, String str, long j) {
        if (A0Z(this, str)) {
            this.A08.A0C(null, null, C1HQ.A08, str, TimeUnit.NANOSECONDS, i, i2, 7, 0, j, true);
        }
    }

    @Override // p000X.C0N2
    public void Bis(int i, int i2, long j, TimeUnit timeUnit, int i3) {
        if (((int) this.A0c.BBe(i)) != 0) {
            A08(null, A07(this), null, null, timeUnit, i, i2, (this.A09.aggregateCrashEvents() ? 128 : 32) | 24 | 64, i3, j, false);
        }
    }

    @Override // p000X.C4ET
    public void Cv5(C0FE c0fe, QuickEventImpl quickEventImpl) {
        AbstractC28911Gu.A04("qpl.sendMarkEvent", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (this.A0b != null && c0fe != null) {
                c0fe.A0H = currentMonotonicTimestampNanos();
            }
            if (this.A0c.BZ6(quickEventImpl.mMarkerId)) {
                this.A08.A0J(A07(this), quickEventImpl.mMarkerId);
            } else {
                C1HR c1hr = A07(this).A04;
                if (c1hr != null) {
                    C1HR.A00(c0fe, quickEventImpl, c1hr, 6);
                }
                A0Q(quickEventImpl, true);
                if (this.A0b != null && c0fe != null) {
                    this.A0b.Cqt(c0fe);
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // p000X.C47F
    public void DFn() {
        AbstractC28911Gu.A02("qpl.transitToEarlyStage");
        try {
            ReentrantLock reentrantLock = this.A0K;
            reentrantLock.lock();
            try {
                if (this.A0X != 0) {
                    throw AnonymousClass001.A0P("transitToEarlyStage can be done as first transition");
                }
                this.A0X = 1;
                if (this.A09.getHealthCountersInitStage() == 0) {
                    A0a();
                }
            } finally {
                reentrantLock.unlock();
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // p000X.C47F
    public void DFo() {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock;
        C1FT c1ft;
        C1FT c1ft2;
        InterfaceC09520Lc[] interfaceC09520LcArr;
        InterfaceC09520Lc[] interfaceC09520LcArr2;
        long jBBe;
        int iBBe;
        AbstractC28911Gu.A02("qpl.transitToMatureStage");
        try {
            ReentrantLock reentrantLock = this.A0K;
            reentrantLock.lock();
            try {
                if (this.A0X != 2) {
                    throw AnonymousClass001.A0P("transitToMatureStage can be done only after warm stage");
                }
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = this.A09;
                if (quickPerformanceLoggerGKs.getHealthCountersInitStage() == 2) {
                    A0a();
                }
                C0L7 c0l7 = (C0L7) this.A0M.get();
                if (c0l7 == null) {
                    throw AnonymousClass001.A0R(AbstractC10760Rg.A0Z("QPLConfiguration", " must not be null"));
                }
                this.A0c = c0l7;
                InterfaceC12750aj interfaceC12750aj = this.A0R;
                this.A0b = (InterfaceC25060zl) (interfaceC12750aj == null ? null : interfaceC12750aj.get());
                C1HO c1ho = this.A0e;
                if (c1ho == null) {
                    A0T(c1ho, "QPLListenerListHolder", "Mature");
                    throw C0RU.createAndThrow();
                }
                C1HQ c1hq = c1ho.A04;
                InterfaceC25060zl interfaceC25060zl = this.A0b;
                C1HN c1hn = (C1HN) this.A0T.get();
                synchronized (c1ho) {
                    try {
                        C1HQ c1hq2 = c1ho.A04;
                        if ((c1hq2.A02 != interfaceC25060zl || c1hq2.A01 != c1hn) && (awakeTimeSinceBootClock = c1hq2.A00) != null && (c1ft = c1hq2.A06) != null) {
                            c1hq2 = new C1HQ(awakeTimeSinceBootClock, c1hn, interfaceC25060zl, c1hq2.A05, c1ft, c1hq2.A07);
                        }
                        c1ho.A04 = c1hq2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.A03 = (C1JX) this.A0N.get();
                C28941Gz c28941Gz = this.A08;
                InterfaceC25060zl interfaceC25060zl2 = this.A0b;
                C1JX c1jx = this.A03;
                c28941Gz.A00 = interfaceC25060zl2;
                C1H1 c1h1 = c28941Gz.A03;
                if (interfaceC25060zl2 != null && (iBBe = (int) (jBBe = c0l7.BBe(27791726))) > 0 && iBBe != Integer.MAX_VALUE) {
                    c1h1.A01 = new C3IE(interfaceC25060zl2, iBBe, new Random().nextInt(iBBe), jBBe);
                }
                c28941Gz.A01 = c1jx;
                c1ho.A00((Collection) this.A0S.get());
                this.A00 = (C0K3) this.A0L.get();
                InterfaceC09760Mm interfaceC09760Mm = (InterfaceC09760Mm) this.A0U.get();
                if (interfaceC09760Mm != null) {
                    interfaceC09760Mm.D3k(this);
                }
                this.A0d = interfaceC09760Mm;
                C1HQ c1hq3 = c1ho.A04;
                AwakeTimeSinceBootClock awakeTimeSinceBootClock2 = c1hq3.A00;
                if (awakeTimeSinceBootClock2 != null && (c1ft2 = c1hq3.A06) != null && (interfaceC09520LcArr = c1hq3.A07) != null && (interfaceC09520LcArr2 = c1hq.A07) != null && interfaceC09520LcArr2.length != 0) {
                    HashSet hashSet = new HashSet(Arrays.asList(interfaceC09520LcArr2));
                    ArrayList arrayList = new ArrayList();
                    for (InterfaceC09520Lc interfaceC09520Lc : interfaceC09520LcArr) {
                        if (!hashSet.contains(interfaceC09520Lc)) {
                            arrayList.add(interfaceC09520Lc);
                        }
                    }
                    c1hq3 = new C1HQ(awakeTimeSinceBootClock2, c1hq3.A01, c1hq3.A02, c1hq3.A05, c1ft2, (InterfaceC09520Lc[]) arrayList.toArray(new InterfaceC09520Lc[0]));
                }
                InterfaceC30961Qp[] interfaceC30961QpArr = (InterfaceC30961Qp[]) ((Collection) this.A0W.get()).toArray(new InterfaceC30961Qp[0]);
                this.A04 = interfaceC30961QpArr;
                Arrays.sort(interfaceC30961QpArr, InterfaceC30961Qp.A00);
                while (true) {
                    QuickEventImpl quickEventImpl = (QuickEventImpl) this.A0J.poll();
                    if (quickEventImpl == null) {
                        break;
                    }
                    if (!c0l7.BZ6(quickEventImpl.mMarkerId)) {
                        A0O(c1hq3, quickEventImpl, true);
                        if (A0W(c0l7, quickEventImpl)) {
                            A0Q(quickEventImpl, false);
                        }
                    }
                }
                A0N(c1hq3);
                if (quickPerformanceLoggerGKs.replayEarlyEventsToCrashResiliency()) {
                    C0LQ c0lqAgw = c0l7.Agw();
                    if (interfaceC09760Mm != null) {
                        AbstractC28911Gu.A02("qpl.activeTraces.forEachOpenTrace");
                        try {
                            Iterator itA11 = AnonymousClass001.A11(c1h1.A00.A00);
                            while (itA11.hasNext()) {
                                QuickEventImpl quickEventImpl2 = (QuickEventImpl) itA11.next();
                                try {
                                    C29961Lp c29961Lp = quickEventImpl2.A0X;
                                    c29961Lp.A00(null);
                                    int markerId = quickEventImpl2.getMarkerId();
                                    int i = quickEventImpl2.A02;
                                    if (quickEventImpl2.BcL() || c0lqAgw.BZ7(markerId)) {
                                        interfaceC09760Mm.CnC(markerId, i, !quickEventImpl2.A0Q);
                                        Iterator it = quickEventImpl2.A0W.A02().iterator();
                                        String str = null;
                                        int i2 = 0;
                                        while (it.hasNext()) {
                                            String strA0h = AnonymousClass001.A0h(it);
                                            if (i2 % 2 == 0) {
                                                str = strA0h;
                                            } else if (c0lqAgw.AUF(markerId, str) != -1) {
                                                interfaceC09760Mm.Cn8(markerId, i, str, strA0h);
                                            }
                                            i2++;
                                        }
                                        C06R c06r = quickEventImpl2.A0D;
                                        if (c06r != null) {
                                            int i3 = c06r.A01;
                                            for (int i4 = 0; i4 < i3; i4++) {
                                                String str2 = c06r.A06[i4];
                                                long j = c06r.A03[i4];
                                                if (c0lqAgw.AUG(markerId, str2) != -1) {
                                                    interfaceC09760Mm.CnB(markerId, i, str2, j - quickEventImpl2.A08);
                                                }
                                            }
                                        }
                                    }
                                    c29961Lp.A01(null);
                                } catch (Throwable th2) {
                                    quickEventImpl2.A0X.A01(null);
                                    throw th2;
                                }
                            }
                            AbstractC28911Gu.A00();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                AbstractC28911Gu.A02("qpl.activeTraces.forEachOpenTrace");
                for (QuickEventImpl quickEventImpl3 : c1h1.A00.A00.values()) {
                    try {
                        C29961Lp c29961Lp2 = quickEventImpl3.A0X;
                        c29961Lp2.A00(null);
                        A0W(c0l7, quickEventImpl3);
                        c29961Lp2.A01(null);
                    } catch (Throwable th4) {
                        quickEventImpl3.A0X.A01(null);
                        throw th4;
                    }
                }
                AbstractC28911Gu.A00();
                this.A0X = 3;
                InterfaceC25060zl interfaceC25060zl3 = this.A0b;
                ConcurrentLinkedQueue concurrentLinkedQueue = this.A0B;
                Iterator it2 = concurrentLinkedQueue.iterator();
                while (it2.hasNext()) {
                    Throwable th5 = (Throwable) it2.next();
                    if (interfaceC25060zl3 != null) {
                        interfaceC25060zl3.Cqb(th5);
                    } else {
                        C18960nH.A0H("QuickPerformanceLoggerImpl", "SoftError occurred, but was not reported: health monitor is off", th5);
                    }
                }
                concurrentLinkedQueue.clear();
                boolean z = quickPerformanceLoggerGKs.isAppIdBasedConfigWithSamplingFallbackEnabled() ? false : true;
                EventBuilder eventBuilderAnnotate = markEventBuilder(27792138, "app_init").setLevel(7).annotate("qpl_internal__missing_config_tracker_enabled", z);
                if (z) {
                    eventBuilderAnnotate.annotate("qpl_internal__missing_config_tracker_within_ttl", C18P.A1Z(AbstractC33632Fsr.A00));
                }
                eventBuilderAnnotate.report();
            } finally {
                reentrantLock.unlock();
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // p000X.C47F
    public void DFp() {
        AbstractC28911Gu.A02("qpl.transitToWarmStage");
        try {
            ReentrantLock reentrantLock = this.A0K;
            reentrantLock.lock();
            try {
                if (this.A0X != 1) {
                    throw AnonymousClass001.A0P("transitToWarmStage can be done only after early stage");
                }
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = this.A09;
                if (quickPerformanceLoggerGKs.getHealthCountersInitStage() == 1) {
                    A0a();
                }
                C1HO c1ho = (C1HO) this.A0Q.get();
                if (c1ho == null) {
                    throw AnonymousClass001.A0R(AbstractC10760Rg.A0Z("QPLListenersHolder", " must not be null"));
                }
                this.A0e = c1ho;
                AwakeTimeSinceBootClock awakeTimeSinceBootClock = this.A0F;
                C1FT c1ft = this.A0I;
                synchronized (c1ho) {
                    try {
                        if (c1ho.A01 != null) {
                            throw AnonymousClass001.A0P("QPL listeners were already created");
                        }
                        InterfaceC09520Lc[] interfaceC09520LcArr = (InterfaceC09520Lc[]) c1ho.A02.toArray(new InterfaceC09520Lc[0]);
                        if (interfaceC09520LcArr.length == 0) {
                            interfaceC09520LcArr = null;
                        }
                        C1HQ c1hq = new C1HQ(awakeTimeSinceBootClock, null, null, quickPerformanceLoggerGKs, c1ft, interfaceC09520LcArr);
                        c1ho.A04 = c1hq;
                        InterfaceC09520Lc[] interfaceC09520LcArr2 = c1hq.A07;
                        if (interfaceC09520LcArr2 != null) {
                            for (InterfaceC09520Lc interfaceC09520Lc : interfaceC09520LcArr2) {
                                interfaceC09520Lc.setQuickPerformanceLogger(this);
                            }
                        }
                        c1ho.A01 = this;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c1ho.A00((Collection) this.A0V.get());
                Iterator it = this.A0J.iterator();
                while (it.hasNext()) {
                    A0O(c1ho.A04, (QuickEventImpl) it.next(), true);
                }
                A0N(c1ho.A04);
                InterfaceC12750aj interfaceC12750aj = this.A0P;
                if (interfaceC12750aj != null) {
                    this.A0c = (C0L7) interfaceC12750aj.get();
                }
                AnonymousClass455 anonymousClass455 = (AnonymousClass455) this.A0O.get();
                this.A01 = anonymousClass455;
                if (anonymousClass455 != null) {
                    anonymousClass455.D5v(new Runnable() { // from class: X.1HZ
                        public static final String __redex_internal_original_name = "QuickPerformanceLoggerImpl$$ExternalSyntheticLambda1";

                        public /* synthetic */ C1HZ() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C28781Gf c28781Gf = this.A00;
                            TriState triState = TriState.UNSET;
                            c28781Gf.A0Y = triState;
                            c28781Gf.A0Z = triState;
                            c28781Gf.A0a = triState;
                        }
                    });
                }
                this.A0X = 2;
            } finally {
                reentrantLock.unlock();
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public long currentMonotonicTimestamp() {
        return this.A0F.now();
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public long currentMonotonicTimestampNanos() {
        return this.A0F.nowNanos();
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void dropAllInstancesOfMarker(int i) {
        long jCurrentMonotonicTimestampNanos = currentMonotonicTimestampNanos();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        Iterator it = this.A08.A0F(i).iterator();
        while (it.hasNext()) {
            A0C(i, ((Number) it.next()).intValue(), jCurrentMonotonicTimestampNanos, timeUnit, 0);
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void endAllInstancesOfMarker(int i, short s) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        AbstractC28911Gu.A02("qpl.endAllInstancesOfMarker");
        try {
            Iterator it = this.A08.A0F(i).iterator();
            while (it.hasNext()) {
                A0P(A07(this), null, timeUnit, i, ((Integer) it.next()).intValue(), 0, -1L, s);
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0067 A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:107:0x005d, B:112:0x0067, B:114:0x006f, B:110:0x0063), top: B:156:0x005d, outer: #0 }] */
    @Override // com.facebook.quicklog.QuickPerformanceLogger
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void endAllMarkers(short s, boolean z) {
        long jCurrentMonotonicTimestampNanos = currentMonotonicTimestampNanos();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        AbstractC28911Gu.A02("qpl.endAllMarkersInternal");
        try {
            if (A0Y(this)) {
                A0R(this, "endAllMarkers", 2);
            }
            AbstractC28911Gu.A02("qpl.crashResiliency");
            try {
                InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                if (interfaceC09760Mm != null) {
                    interfaceC09760Mm.CnD();
                }
                AbstractC28911Gu.A00();
                C28941Gz c28941Gz = this.A08;
                C1HQ c1hqA07 = A07(this);
                AbstractC28911Gu.A02("qpl.markersManager.removeAllMarkers");
                boolean zA1P = AnonymousClass001.A1P(s, 4340);
                try {
                    C28931Gy c28931Gy = c28941Gz.A03.A00;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator itA11 = AnonymousClass001.A11(c28931Gy.A00);
                    while (itA11.hasNext()) {
                        QuickEventImpl quickEventImpl = (QuickEventImpl) itA11.next();
                        C29961Lp c29961Lp = quickEventImpl.A0X;
                        c29961Lp.A00(null);
                        if (z) {
                            try {
                                if (!quickEventImpl.A0Q) {
                                    if (zA1P && quickEventImpl.A0R) {
                                        if (quickEventImpl.A0B == -1 || !C28941Gz.A0B(quickEventImpl, timeUnit.toMillis(jCurrentMonotonicTimestampNanos))) {
                                        }
                                    }
                                    c29961Lp.A01(null);
                                    itA11.remove();
                                    arrayListA0t.add(quickEventImpl);
                                }
                            } finally {
                                c29961Lp.A01(null);
                            }
                        }
                    }
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        QuickEventImpl quickEventImpl2 = (QuickEventImpl) it.next();
                        C29961Lp c29961Lp2 = quickEventImpl2.A0X;
                        c29961Lp2.A00(null);
                        try {
                            quickEventImpl2.A0H = c28941Gz.A0E(null, quickEventImpl2.mMarkerId, quickEventImpl2.A02, quickEventImpl2.A06);
                            C28941Gz.A09(c28941Gz, quickEventImpl2.A0G, quickEventImpl2.A06);
                            C28941Gz.A0A(quickEventImpl2, timeUnit, jCurrentMonotonicTimestampNanos, s);
                            if (quickEventImpl2.A0B == -1 || !C28941Gz.A0B(quickEventImpl2, timeUnit.toMillis(jCurrentMonotonicTimestampNanos))) {
                                quickEventImpl2.A0M = s;
                            } else {
                                quickEventImpl2.A0L = (short) 113;
                            }
                            quickEventImpl2.A07 = timeUnit.toNanos(jCurrentMonotonicTimestampNanos);
                            C1HR c1hr = c1hqA07.A04;
                            if (c1hr != null) {
                                C1HR.A00(null, quickEventImpl2, c1hr, 2);
                            }
                            c29961Lp2.A01(null);
                        } catch (Throwable th) {
                            c29961Lp2.A01(null);
                            throw th;
                        }
                    }
                    AbstractC28911Gu.A00();
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        QuickEventImpl quickEventImpl3 = (QuickEventImpl) it2.next();
                        A0S(this, "markerEnd", null, null, quickEventImpl3.getMarkerId());
                        C063105o c063105o = quickEventImpl3.A0E;
                        if (c063105o != null) {
                            A05(c063105o.A00, quickEventImpl3.A02);
                        }
                        A0Q(quickEventImpl3, true);
                    }
                    AbstractC28911Gu.A00();
                } catch (Throwable th2) {
                    AbstractC28911Gu.A00();
                    throw th2;
                }
            } catch (Throwable th3) {
                AbstractC28911Gu.A00();
                throw th3;
            }
        } catch (Throwable th4) {
            AbstractC28911Gu.A00();
            throw th4;
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public boolean isMarkerOn(int i) {
        return isMarkerOn(i, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markEvent(int i, String str, int i2) {
        AbstractC28911Gu.A04("qpl.markEvent", Integer.valueOf(i));
        try {
            markEventBuilder(i, str).setLevel(i2).report();
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public EventBuilder markEventBuilder(int i, String str) {
        return A04(null, str, i);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markJoinRequestForE2E(int i, int i2, String str, long j, TimeUnit timeUnit) {
        markerPoint(i, i2, AbstractC10760Rg.A0Z("join_request_", str), j, timeUnit);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markJoinResponseForE2E(int i, int i2, String str, long j, TimeUnit timeUnit) {
        markerPoint(i, i2, AbstractC10760Rg.A0Z("join_response_", str), j, timeUnit);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotateCrucialForUserFlow(int i, int i2, String str, int i3) {
        A0A(i, i2, i3, 2, str);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerDrop(int i) {
        markerDrop(i, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerDropForUserFlow(int i, int i2) {
        A0C(i, i2, currentMonotonicTimestampNanos(), TimeUnit.NANOSECONDS, 2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEnd(int i, short s, long j, TimeUnit timeUnit) {
        markerEnd(i, 0, s, j, timeUnit);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerEndAtPoint(int i, int i2, short s, String str) {
        A0P(null, str, TimeUnit.NANOSECONDS, i, i2, 0, -1L, s);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEndAtPointForUserFlow(int i, int i2, short s, String str) {
        A0P(null, str, TimeUnit.NANOSECONDS, i, i2, 2, -1L, s);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEndForUserFlow(int i, String str, int i2, short s) {
        markerEndForUserFlow(i, str, i2, s, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerGenerate(int i, short s, long j, TimeUnit timeUnit) {
        long nanos = j;
        if (j > 0) {
            nanos = timeUnit.toNanos(j);
        }
        A0U(null, i, nanos, s);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerGenerateWithAnnotations(int i, short s, long j, TimeUnit timeUnit, Map map) {
        long nanos = j;
        if (j > 0) {
            nanos = timeUnit.toNanos(j);
        }
        A0U(map, i, nanos, s);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerLinkPivot(int i, int i2, String str) {
        AbstractC28911Gu.A04("qpl.markerLinkPivot", Integer.valueOf(i));
        try {
            this.A0G.A00.put(Long.valueOf(C28941Gz.A00(i, i2)), new C063105o(i, this.A0c.CsL(i, str), str));
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerStartForE2E(int i, int i2, String str) {
        A0H(i, i2, str, true, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerStartForLegacy(int i, long j, TimeUnit timeUnit, InterfaceC14350dS interfaceC14350dS) {
        markerStartForLegacy(i, 0, j, timeUnit, interfaceC14350dS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, boolean z, long j) {
        A08(null, A07(this), null, null, TimeUnit.NANOSECONDS, i, i2, 2, -1, -1L, z);
        A0B(i, i2, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartWithCancelPolicy(int i, boolean z) {
        markerStartWithCancelPolicy(i, z, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerTag(int i, String str) {
        AbstractC28911Gu.A04("qpl.markerTag", Integer.valueOf(i));
        try {
            this.A08.A0K(A07(this), str, i, 0);
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public int sampleRateForMarker(int i) {
        AbstractC28911Gu.A04("qpl.sampleRateForMarker", Integer.valueOf(i));
        try {
            AnonymousClass455 anonymousClass455 = this.A01;
            int iBBe = (int) this.A0c.BBe(i);
            int iA00 = 1;
            boolean z = iBBe == -1;
            if (!A0X(this) && !A0V() && (anonymousClass455 == null || !anonymousClass455.Bag())) {
                if (!z) {
                    return iBBe;
                }
                iA00 = (int) A00(i);
            }
            return iA00;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void updateListenerMarkers() {
        C1FT c1ft;
        AbstractC28911Gu.A02("qpl.updateListenersMarkers");
        try {
            C1HO c1ho = this.A0e;
            if (c1ho != null) {
                synchronized (c1ho) {
                    C1HQ c1hq = c1ho.A04;
                    AwakeTimeSinceBootClock awakeTimeSinceBootClock = c1hq.A00;
                    if (awakeTimeSinceBootClock != null && (c1ft = c1hq.A06) != null) {
                        c1hq = new C1HQ(awakeTimeSinceBootClock, c1hq.A01, c1hq.A02, c1hq.A05, c1ft, c1hq.A07);
                    }
                    c1ho.A04 = c1hq;
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public MarkerEditor withMarker(int i) {
        return withMarker(i, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2, long j, TimeUnit timeUnit, int i3) {
        A08(null, A07(this), null, null, timeUnit, i, i2, i3, -1, j, true);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i) {
        markerStart(i, 0, -1L, TimeUnit.NANOSECONDS, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str, String str2, long j, TimeUnit timeUnit) {
        markerPoint(i, i2, str, str2, j, timeUnit, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str, String str2, long j, TimeUnit timeUnit, int i3) {
        C0FE c0feBjh;
        C06S c06s;
        int i4 = i;
        AbstractC28911Gu.A04("qpl.markerPoint", Integer.valueOf(i4));
        try {
            if (A0Z(this, str)) {
                if (this.A0b != null) {
                    c0feBjh = this.A0b.Bjh(i4);
                } else {
                    c0feBjh = null;
                }
                A0S(this, "markerPoint", str, str2, i4);
                boolean z = j == -1;
                long jA01 = A01(this, timeUnit, j);
                C28941Gz c28941Gz = this.A08;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                boolean z2 = !z;
                C1HQ c1hqA07 = A07(this);
                if (str2 == null) {
                    c06s = null;
                } else {
                    c06s = new C06S();
                    c06s.A00("__key", str2);
                    c06s.A03 = true;
                }
                long jA0C = c28941Gz.A0C(c0feBjh, c06s, c1hqA07, str, timeUnit2, i4, i2, 7, i3, jA01, z2);
                AbstractC28911Gu.A02("qpl.crashResiliency");
                InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                if (interfaceC09760Mm != null) {
                    C063105o c063105oA06 = A06(i4, i2);
                    if (c063105oA06 != null) {
                        i4 = c063105oA06.A01;
                    }
                    if (this.A0c.Agw().AUG(i4, str) != -1) {
                        interfaceC09760Mm.CnB(i4, i2, str, jA0C);
                    }
                }
                AbstractC28911Gu.A00();
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqv(c0feBjh);
                }
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, String str) {
        markerPoint(i, 0, str, null, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2, long j, TimeUnit timeUnit) {
        markerStart(i, i2, j, timeUnit, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str, long j, TimeUnit timeUnit) {
        markerPoint(i, i2, str, null, j, timeUnit);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, boolean z) {
        A0G(i, i2, str, z);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, String str2) {
        A0E(i, i2, str, 0, str2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, int i3) {
        A0A(i, i2, i3, 0, str);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, String[] strArr) {
        A0L(i, i2, str, strArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, long j) {
        A0F(i, 0, str, j);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, String str, String str2) {
        markerPoint(i, 0, str, str2, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, boolean z) {
        A0G(i, 0, str, z);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2) {
        markerStart(i, i2, -1L, TimeUnit.NANOSECONDS, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, String str2) {
        A0E(i, 0, str, 0, str2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, String str, long j, TimeUnit timeUnit) {
        markerPoint(i, 0, str, null, j, timeUnit);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, int i2) {
        A0A(i, 0, i2, 0, str);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str) {
        markerPoint(i, i2, str, null, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerStart(int i, boolean z) {
        markerStartWithCancelPolicy(i, z);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2, String str, String str2) {
        markerStart(i, i2);
        markerAnnotate(i, i2, str, str2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, long j) {
        A0F(i, i2, str, j);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, double d) {
        A0D(i, 0, str, d);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, long[] jArr) {
        A0K(i, i2, str, jArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, double d) {
        A0D(i, i2, str, d);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerStart(int i, int i2, boolean z) {
        markerStartWithCancelPolicy(i, z, i2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str, String str2) {
        markerPoint(i, i2, str, str2, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2, String str, String str2, long j, TimeUnit timeUnit) {
        markerStart(i, i2, j, timeUnit);
        markerAnnotate(i, i2, str, str2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, String str, String str2) {
        markerStart(i);
        markerAnnotate(i, str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x009d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00a1, code lost:
    
        throw r0;
     */
    @Override // com.facebook.quicklog.QuickPerformanceLogger
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void markerPoint(int i, int i2, int i3, String str, C06S c06s, long j, TimeUnit timeUnit, int i4) {
        C0FE c0feBjh;
        int i5 = i;
        C06S c06s2 = c06s;
        if (c06s == null) {
            c06s2 = null;
        } else {
            c06s2.A03 = true;
        }
        AbstractC28911Gu.A04("qpl.markerPoint", Integer.valueOf(i5));
        try {
            if (A0Z(this, str)) {
                if (this.A0b != null) {
                    c0feBjh = this.A0b.Bjh(i5);
                } else {
                    c0feBjh = null;
                }
                if (A0X(this)) {
                    A0S(this, "markerPoint", str, c06s2 == null ? null : c06s2.toString(), i5);
                }
                long jA0C = this.A08.A0C(c0feBjh, c06s2, A07(this), str, TimeUnit.NANOSECONDS, i5, i2, i3, i4, A01(this, timeUnit, j), !(j == -1));
                AbstractC28911Gu.A02("qpl.crashResiliency");
                InterfaceC09760Mm interfaceC09760Mm = this.A0d;
                if (interfaceC09760Mm != null) {
                    C063105o c063105oA06 = A06(i5, i2);
                    if (c063105oA06 != null) {
                        i5 = c063105oA06.A01;
                    }
                    if (this.A0c.Agw().AUG(i5, str) != -1) {
                        interfaceC09760Mm.CnB(i5, i2, str, jA0C);
                    }
                }
                AbstractC28911Gu.A00();
                if (this.A0b != null && c0feBjh != null) {
                    this.A0b.Cqv(c0feBjh);
                }
            }
        } finally {
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, double[] dArr) {
        A0I(i, i2, str, dArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, int[] iArr) {
        A0J(i, i2, str, iArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, boolean[] zArr) {
        A0M(i, i2, str, zArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, double[] dArr) {
        A0I(i, 0, str, dArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, int[] iArr) {
        A0J(i, 0, str, iArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, long[] jArr) {
        A0K(i, 0, str, jArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, String[] strArr) {
        A0L(i, 0, str, strArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, boolean[] zArr) {
        A0M(i, 0, str, zArr);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, String str, String str2, long j, TimeUnit timeUnit) {
        markerPoint(i, 0, str, str2, j, timeUnit);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, String str, String str2, long j, TimeUnit timeUnit) {
        markerStart(i, 0, j, timeUnit);
        markerAnnotate(i, str, str2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public boolean isMarkerOn(int i, int i2) {
        C28941Gz c28941Gz = this.A08;
        return c28941Gz.A03.A04(A07(this), C28941Gz.A00(i, i2));
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public EventBuilder markEventBuilder(int i, int i2, String str) {
        AbstractC28911Gu.A04("qpl.markEventBuilder", Integer.valueOf(i));
        try {
            C063105o c063105oA05 = A05(i, i2);
            if (c063105oA05 != null) {
                i = c063105oA05.A01;
            }
            EventBuilder eventBuilderA04 = A04(c063105oA05, str, i);
            if (c063105oA05 != null) {
                eventBuilderA04.annotate("qpl_pivot_name", c063105oA05.A02);
                eventBuilderA04.annotate("qpl_pivot_host", c063105oA05.A00);
            }
            return eventBuilderA04;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotateCrucialForUserFlow(int i, int i2, String str, String str2) {
        A0E(i, i2, str, 2, str2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerDrop(int i, int i2) {
        A0C(i, i2, currentMonotonicTimestampNanos(), TimeUnit.NANOSECONDS, 0);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEnd(int i, short s) {
        markerEnd(i, 0, s, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerEndAtPoint(int i, short s, String str) {
        markerEndAtPoint(i, 0, s, str);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEndForUserFlow(int i, int i2, short s) {
        markerEndForUserFlow(i, null, i2, s);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerStartForE2E(int i, int i2, String str, boolean z, long j, TimeUnit timeUnit) {
        A0H(i, i2, str, z, j, timeUnit);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerStartForLegacy(int i, int i2, long j, TimeUnit timeUnit, InterfaceC14350dS interfaceC14350dS) {
        A08(interfaceC14350dS, A07(this), null, null, timeUnit, i, i2, 0, -1, j, false);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, String str, boolean z, long j, long j2, TimeUnit timeUnit) {
        QuickEventImpl quickEventImplA08 = A08(null, A07(this), null, str, timeUnit, i, i2, 2, -1, j2, z);
        A0B(i, i2, j);
        if (quickEventImplA08 != null) {
            C28941Gz.A08(null, A07(this), quickEventImplA08, "sampling_basis", str);
        }
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartWithCancelPolicy(int i, boolean z, int i2) {
        markerStartWithCancelPolicy(i, z, i2, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerTag(int i, int i2, String str) {
        AbstractC28911Gu.A04("qpl.markerTag", Integer.valueOf(i));
        try {
            this.A08.A0K(A07(this), str, i, i2);
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public MarkerEditor withMarker(int i, int i2) {
        MarkerEditor c1sh;
        AbstractC28911Gu.A04("qpl.withMarker", Integer.valueOf(i));
        try {
            InterfaceC25060zl interfaceC25060zl = this.A0b;
            if (interfaceC25060zl != null) {
                interfaceC25060zl.Bjh(i);
            }
            QuickEventImpl quickEventImplA01 = this.A08.A03.A01(C28941Gz.A00(i, i2));
            if (quickEventImplA01 == null) {
                c1sh = C06x.A00;
            } else {
                c1sh = new C1SH(interfaceC25060zl, quickEventImplA01, this);
            }
            return c1sh;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public boolean isMarkerOn(int i, boolean z) {
        return isMarkerOn(i);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEnd(int i, int i2, short s) {
        markerEnd(i, i2, s, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerEndForUserFlow(int i, String str, int i2, short s, long j, TimeUnit timeUnit) {
        A0P(null, str, timeUnit, i, i2, 2, j, s);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, boolean z, long j, long j2, TimeUnit timeUnit) {
        A08(null, A07(this), null, null, timeUnit, i, i2, 2, -1, j2, z);
        A0B(i, i2, j);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger
    public void markerStartWithCancelPolicy(int i, boolean z, int i2, long j, TimeUnit timeUnit, String str) {
        QuickEventImpl quickEventImplA08 = A08(null, A07(this), null, str, timeUnit, i, i2, 0, -1, j, z);
        if (quickEventImplA08 != null) {
            C28941Gz.A08(null, A07(this), quickEventImplA08, "sampling_basis", str);
        }
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public boolean isMarkerOn(int i, int i2, boolean z) {
        return isMarkerOn(i, i2);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEnd(int i, int i2, short s, long j, TimeUnit timeUnit) {
        A0P(null, null, timeUnit, i, i2, 0, j, s);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, long j, TimeUnit timeUnit, boolean z) {
        A08(null, A07(this), null, null, timeUnit, i, i2, 2, -1, j, z);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartWithCancelPolicy(int i, boolean z, int i2, long j, TimeUnit timeUnit) {
        A08(null, A07(this), null, null, timeUnit, i, i2, 0, -1, j, z);
    }

    @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, String str, boolean z, long j) {
        QuickEventImpl quickEventImplA08 = A08(null, A07(this), null, str, TimeUnit.NANOSECONDS, i, i2, 2, -1, -1L, z);
        A0B(i, i2, j);
        if (quickEventImplA08 != null) {
            C28941Gz.A08(null, A07(this), quickEventImplA08, "sampling_basis", str);
        }
    }
}
