package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.messagingclient.componentslogger.MCIComponentAttributionLoggerAndroidBridge;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RGt implements FOAMessagingPerformanceLoggerImplInterface {
    public LightweightQuickPerformanceLogger A00;
    public AbstractC56274RzQ A01;
    public final AbstractC57229SjG A06;
    public final Map A07;
    public final LinkedBlockingQueue A04 = new LinkedBlockingQueue(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
    public final ReadWriteLock A08 = new ReentrantReadWriteLock();
    public final C0K4 A09 = AnonymousClass016.A01(C55307Rf6.A00);
    public final AtomicBoolean A05 = AbstractC93744aC.A10();
    public final Set A03 = ECH.A16();
    public final C55195RcH A02 = new C55195RcH(this);

    public RGt(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, AbstractC56274RzQ abstractC56274RzQ, AbstractC57229SjG abstractC57229SjG, Map map) {
        this.A01 = abstractC56274RzQ;
        this.A00 = lightweightQuickPerformanceLogger;
        this.A07 = map;
        this.A06 = abstractC57229SjG;
    }

    public static long A00() {
        return AwakeTimeSinceBootClock.INSTANCE.now();
    }

    public static void A01(RGt rGt, C142236l4 c142236l4) {
        rGt.logWarning(AbstractC10760Rg.A0Z("Failed to update marker status to ABOUT_TO_END for marker ", c142236l4.A08.A01));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(C142236l4 c142236l4, long j) {
        int iOrdinal = c142236l4.A00.ordinal();
        if (iOrdinal != 0) {
            try {
                if (iOrdinal == 1) {
                    Object obj = c142236l4.A03.get(AbstractC93724aA.A00(957));
                    if (obj instanceof Long) {
                        Number number = (Number) obj;
                        if (number.longValue() > 0 && number.longValue() < j) {
                            j = number.longValue();
                        }
                    }
                } else if (iOrdinal != 2) {
                    j = A00();
                } else {
                    Object obj2 = c142236l4.A03.get(AbstractC93724aA.A00(1626));
                    if (obj2 instanceof Long) {
                        Number number2 = (Number) obj2;
                        if (number2.longValue() > 0 && number2.longValue() < j) {
                            j = number2.longValue();
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            C94234b2 c94234b2 = C94234b2.A03;
            long jA00 = C94234b2.A00(c94234b2, c94234b2.A00.now());
            if (isTouchUpTimestampValid(jA00, j)) {
                j = jA00;
            }
        }
        Long lValueOf = c142236l4.A02;
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue >= j || j - jLongValue > 0) {
                lValueOf = Long.valueOf(j);
            }
        }
        c142236l4.A02 = lValueOf;
    }

    private final void A03(C142236l4 c142236l4, Function0 function0) {
        if (this.A05.get()) {
            throw new RejectedExecutionException("Logger is shutdown");
        }
        AwakeTimeSinceBootClock.INSTANCE.now();
        if (this.A00.isMarkerOn(c142236l4.A08.A00, c142236l4.A06, false)) {
            if (C24750yX.areEqual(Thread.currentThread(), this.A02)) {
                function0.invoke();
                return;
            }
        }
        C52487PoE c52487PoE = new C52487PoE();
        c52487PoE.A01 = function0;
        c52487PoE.A00 = c142236l4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (this.A04.offer(c52487PoE)) {
            return;
        }
        logWarning("Queue full, dropping operation");
    }

    public static final boolean A04(EnumC142226l3 enumC142226l3, EnumC142226l3 enumC142226l32) {
        if (enumC142226l3 == EnumC142226l3.A05 && enumC142226l32 == EnumC142226l3.A03) {
            return true;
        }
        if (enumC142226l3 == EnumC142226l3.A03 && (enumC142226l32 == EnumC142226l3.A06 || enumC142226l32 == EnumC142226l3.A02)) {
            return true;
        }
        if (enumC142226l3 == EnumC142226l3.A06 && enumC142226l32 == EnumC142226l3.A02) {
            return true;
        }
        return enumC142226l3 == EnumC142226l3.A02 && enumC142226l32 == EnumC142226l3.A04;
    }

    private final boolean A05(C142236l4 c142236l4) {
        if (C18P.A1Z(this.A09)) {
            Lock lock = this.A08.readLock();
            lock.lock();
            try {
                EnumC142226l3 enumC142226l3 = c142236l4.A01;
                if (enumC142226l3 != EnumC142226l3.A03 && enumC142226l3 != EnumC142226l3.A06) {
                    z = enumC142226l3 == EnumC142226l3.A02;
                }
            } finally {
                lock.unlock();
            }
        } else {
            EnumC142226l3 enumC142226l32 = c142236l4.A01;
            if (enumC142226l32 == EnumC142226l3.A03 || enumC142226l32 == EnumC142226l3.A06 || enumC142226l32 == EnumC142226l3.A02) {
                return true;
            }
        }
        return z;
    }

    public final boolean A06(EnumC142226l3 enumC142226l3, C142236l4 c142236l4) {
        C24750yX.A0G(c142236l4, 0);
        boolean z = true;
        if (!C18P.A1Z(this.A09)) {
            if (!A04(c142236l4.A01, enumC142226l3)) {
                return false;
            }
            c142236l4.A01 = enumC142226l3;
            return true;
        }
        Lock lockWriteLock = this.A08.writeLock();
        lockWriteLock.lock();
        try {
            if (A04(c142236l4.A01, enumC142226l3)) {
                c142236l4.A01 = enumC142226l3;
            } else {
                z = false;
            }
            return z;
        } finally {
            lockWriteLock.unlock();
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void addMarkerPointsForStart(C142236l4 c142236l4, long j, long j2) {
        C24750yX.A0G(c142236l4, 0);
        if (c142236l4.A00 == PeX.A05) {
            if (isTouchUpTimestampValid(j, j2)) {
                markerPointStart(c142236l4, j, AbstractC142276l8.A00(C0RG.A01), null);
                markerAnnotate(c142236l4, "back_start_on_touch_up", true);
            } else {
                logWarning(AbstractC10760Rg.A0j("Skipped logging invalid touchUp timestamp: touchUpTimestamp - ", ", timestamp - ", j, j2));
                markerAnnotate(c142236l4, "back_start_on_touch_up", false);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(j);
                sbA0k.append(':');
                markerAnnotate(c142236l4, "invalid_touch_up", AbstractC50863Ofy.A0u(sbA0k, j2));
            }
        }
        markerPointStart(c142236l4, j2, AbstractC142276l8.A00(C0RG.A00), null);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void annotateRepeatablePoints(C142236l4 c142236l4, String str) {
        C142286l9 c142286l9;
        int iMax;
        C24750yX.A0I(c142236l4, str);
        Map map = this.A07;
        if (map == null || (c142286l9 = (C142286l9) map.get(str)) == null || (iMax = Math.max(c142286l9.A02.get(), c142286l9.A03.get())) <= 0) {
            return;
        }
        markerAnnotate(c142236l4, AbstractC10760Rg.A0Z(str, AbstractC142296lA.A00(C0RG.A0C)), iMax);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancel(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1L(c142236l4, abstractC56275RzR);
        cancelInternal(c142236l4, (short) 4, str, j, abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancelAccountSwitch(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR) {
        C24750yX.A0I(c142236l4, abstractC56275RzR);
        cancelInternal(c142236l4, (short) 4340, null, A00(), abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancelBackground(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1L(c142236l4, abstractC56275RzR);
        cancelInternal(c142236l4, (short) 630, str, j, abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancelBackgroundForUserFlow(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR) {
        C18O.A1L(c142236l4, 0, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55322RfL(abstractC56275RzR, this, c142236l4, str, 0, j));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancelForUserFlow(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1L(c142236l4, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55322RfL(abstractC56275RzR, this, c142236l4, str, 1, j));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancelInternal(C142236l4 c142236l4, short s, String str, long j, AbstractC56275RzR abstractC56275RzR) {
        C18O.A1M(c142236l4, 0, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55266ReI(abstractC56275RzR, this, c142236l4, str, j, s));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancelNavigation(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
        cancelInternal(c142236l4, (short) 615, str, A00(), abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void componentAttributionLoggerDrop(C142236l4 c142236l4) {
        C24750yX.A0G(c142236l4, 0);
        if (c142236l4.A04) {
            MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerEnd(c142236l4.A08.A00, c142236l4.A06);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void componentAttributionLoggerEnd(C142236l4 c142236l4) {
        C24750yX.A0G(c142236l4, 0);
        if (c142236l4.A04) {
            MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerEndAndFlush(c142236l4.A08.A00, c142236l4.A06);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void componentAttributionLoggerStart(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR) {
        boolean zA0V = C24750yX.A0V(c142236l4, abstractC56275RzR);
        if (c142236l4.A04) {
            C142206l1 c142206l1 = c142236l4.A07;
            if (c142206l1 != null) {
                MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerStartWithContext(c142236l4.A08.A00, c142236l4.A06, c142206l1.A00, "", zA0V ? 1 : 0, abstractC56275RzR);
            } else {
                MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerStartWithFlags(c142236l4.A08.A00, c142236l4.A06, Integer.MAX_VALUE, null, zA0V ? 1 : 0);
            }
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void crucialMarkerAnnotate(C142236l4 c142236l4, String str, String str2) {
        C24750yX.A0G(c142236l4, 0);
        C18P.A1I(str, str2);
        if (A05(c142236l4)) {
            A03(c142236l4, new C55265ReH(this, c142236l4, str, str2, 0));
        } else {
            logWarningActionNotAvailable(AbstractC10760Rg.A12("Crucial annotate [", str, " : ", str2, "] to"), "marker is not active", c142236l4);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void drop(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR) {
        C24750yX.A0I(c142236l4, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        long jA00 = A00();
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else if (c142236l4.A0B || A05(c142236l4)) {
            componentAttributionLoggerDrop(c142236l4);
            A03(c142236l4, new C55263ReF(3, jA00, abstractC56275RzR, this, c142236l4));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void dropForUserFlow(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR) {
        C24750yX.A0I(c142236l4, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        long jA00 = A00();
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else if (c142236l4.A0B || A05(c142236l4)) {
            componentAttributionLoggerDrop(c142236l4);
            A03(c142236l4, new C55263ReF(4, jA00, abstractC56275RzR, this, c142236l4));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void fail(C142236l4 c142236l4, String str, long j, AbstractC56275RzR abstractC56275RzR) {
        C24750yX.A0I(c142236l4, str);
        C24750yX.A0G(abstractC56275RzR, 3);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55322RfL(abstractC56275RzR, this, c142236l4, str, 2, j));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void failForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93764aE.A13(c142236l4, str, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        long jA00 = A00();
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else if (c142236l4.A0B || A05(c142236l4)) {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55322RfL(abstractC56275RzR, this, c142236l4, str, 3, jA00));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public String getIndexPostfix(String str, Boolean bool, long j) {
        C142286l9 c142286l9;
        int iIncrementAndGet;
        AtomicLong atomicLong;
        C24750yX.A0G(str, 0);
        Map map = this.A07;
        if (map == null || (c142286l9 = (C142286l9) map.get(str)) == null) {
            return "";
        }
        if (C18O.A1Y(bool, true)) {
            iIncrementAndGet = c142286l9.A04.incrementAndGet();
            c142286l9.A06.compareAndSet(0L, j);
        } else {
            if (C18O.A1Y(bool, false)) {
                iIncrementAndGet = c142286l9.A03.incrementAndGet();
            } else {
                iIncrementAndGet = c142286l9.A02.incrementAndGet();
                if (iIncrementAndGet <= 1) {
                    atomicLong = c142286l9.A06;
                }
                atomicLong.set(j);
            }
            atomicLong = c142286l9.A05;
            atomicLong.set(j);
        }
        if (iIncrementAndGet <= c142286l9.A00) {
            return C18N.A0x(Locale.US, "_%d", Arrays.copyOf(AnonymousClass001.A1Z(iIncrementAndGet), 1));
        }
        return null;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void getMarkerEditorAndExecute(C142236l4 c142236l4, Function1 function1) {
        C24750yX.A0I(c142236l4, function1);
        if (A05(c142236l4)) {
            A03(c142236l4, new HU8(40, function1, c142236l4, this));
        } else {
            function1.invoke(null);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public EnumC142226l3 getMarkerStatus(C142236l4 c142236l4) {
        C24750yX.A0G(c142236l4, 0);
        if (!C18P.A1Z(this.A09)) {
            return c142236l4.A01;
        }
        Lock lock = this.A08.readLock();
        lock.lock();
        try {
            return c142236l4.A01;
        } finally {
            lock.unlock();
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public long getStartTimestamp(long j, long j2, boolean z) {
        return (z && isTouchUpTimestampValid(j, j2) && j <= j2) ? j : j2;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void idle(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        long jA00 = A00();
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55322RfL(abstractC56275RzR, this, c142236l4, str, 4, jA00));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public boolean isMarkerOn(C142236l4 c142236l4) {
        C24750yX.A0G(c142236l4, 0);
        return this.A00.isMarkerOn(c142236l4.A08.A00, c142236l4.A06, false);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public boolean isTouchUpTimestampValid(long j, long j2) {
        return 1 <= j && j < j2;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void logAggregatedSubspan(C142236l4 c142236l4) {
        C24750yX.A0G(c142236l4, 0);
        Map map = this.A07;
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String str = (String) entryA13.getKey();
                C142286l9 c142286l9 = (C142286l9) entryA13.getValue();
                long j = c142286l9.A06.get();
                long j2 = c142286l9.A05.get();
                if (1 <= j && j < j2) {
                    String strA00 = AbstractC142296lA.A00(C0RG.A0N);
                    markerPoint(c142236l4, j, AbstractC10760Rg.A0k(str, strA00, AbstractC142296lA.A00(C0RG.A00)), null, null);
                    markerPoint(c142236l4, j2, AbstractC10760Rg.A0k(str, strA00, AbstractC142296lA.A00(C0RG.A01)), null, null);
                }
            }
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void logClickEnd(C142236l4 c142236l4) {
        markerPointEnd(c142236l4, AbstractC142276l8.A00(AbstractC50866Og1.A0m(c142236l4)), null);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void logError(String str) {
        C24750yX.A0G(str, 0);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void logExtraAnnotations(C142236l4 c142236l4) {
        int i;
        C24750yX.A0G(c142236l4, 0);
        logAggregatedSubspan(c142236l4);
        Iterator itA12 = AnonymousClass001.A12(c142236l4.A03);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            if (value instanceof String) {
                markerAnnotate(c142236l4, strA0j, (String) value);
            } else if (value instanceof Integer) {
                markerAnnotate(c142236l4, strA0j, AnonymousClass001.A01(value));
            } else if (value instanceof Long) {
                markerAnnotate(c142236l4, strA0j, AnonymousClass001.A07(value));
            } else if (value instanceof Double) {
                markerAnnotate(c142236l4, strA0j, AbstractC50863Ofy.A01(value));
            } else if (value instanceof Boolean) {
                markerAnnotate(c142236l4, strA0j, AnonymousClass001.A1U(value));
            } else if (value instanceof Object[]) {
                Object[] objArr = (Object[]) value;
                int length = objArr.length;
                while (true) {
                    if (i >= length) {
                        C24750yX.A0K(value, AbstractC93724aA.A00(1448));
                        markerAnnotate(c142236l4, strA0j, (String[]) value);
                        break;
                    }
                    i = objArr[i] instanceof String ? i + 1 : 0;
                }
            }
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void logWarning(String str) {
        C24750yX.A0G(str, 0);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void logWarningActionNotAvailable(String str, String str2, C142236l4 c142236l4) {
        AbstractC93764aE.A13(str, str2, c142236l4);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cannot ");
        sbA0k.append(str);
        sbA0k.append(" marker because ");
        sbA0k.append(str2);
        sbA0k.append(". [markerName = ");
        sbA0k.append(c142236l4.A08.A01);
        sbA0k.append(", instanceKey = ");
        sbA0k.append(c142236l4.A06);
        logWarning(C18P.A0p(sbA0k));
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerAnnotate(C142236l4 c142236l4, String str, boolean z) {
        C24750yX.A0I(c142236l4, str);
        if (A05(c142236l4)) {
            A03(c142236l4, new C29114DnN(c142236l4, this, str, 5, z));
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("annotate [");
        sbA0k.append(str);
        sbA0k.append(" : ");
        sbA0k.append(z);
        logWarningActionNotAvailable(AnonymousClass001.A0e("] to", sbA0k), "marker is not active", c142236l4);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerPoint(C142236l4 c142236l4, String str, String str2) {
        C24750yX.A0I(c142236l4, str);
        markerPoint(c142236l4, A00(), str, str2, null);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerPointEnd(C142236l4 c142236l4, long j, String str, String str2) {
        C24750yX.A0H(c142236l4, 0, str);
        markerPoint(c142236l4, j, str, str2, false);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerPointStart(C142236l4 c142236l4, long j, String str, String str2) {
        AbstractC93754aD.A1K(c142236l4, str);
        markerPoint(c142236l4, j, str, str2, AnonymousClass001.A0K());
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void onFinishLogging(C142236l4 c142236l4, long j, String str, boolean z, String str2, AbstractC56275RzR abstractC56275RzR) {
        C18O.A1N(c142236l4, 0, abstractC56275RzR);
        markerPointEnd(c142236l4, j, AbstractC142276l8.A00(C0RG.A00), str2);
        if (str != null) {
            markerAnnotate(c142236l4, "end_reason", str);
        }
        logExtraAnnotations(c142236l4);
        markerAnnotate(c142236l4, AbstractC93724aA.A00(1125), true);
        this.A00.withMarker(c142236l4.A08.A00, c142236l4.A06).markerEditingCompleted();
        if (c142236l4.A09 == EnumC142216l2.A02) {
            abstractC56275RzR.A08();
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void restartComponentAttribution(C142236l4 c142236l4) {
        C24750yX.A0G(c142236l4, 0);
        if (A05(c142236l4)) {
            MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerAddAttributionTracking(c142236l4.A08.A00, c142236l4.A06);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void start(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR) {
        C24750yX.A0I(c142236l4, abstractC56275RzR);
        start(c142236l4, A00(), abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void startForUserFlow(C142236l4 c142236l4, long j, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
        startForUserFlow(c142236l4, A00(), j, abstractC56275RzR, null);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void startWithQPLJoin(C142236l4 c142236l4, long j, C85633yo c85633yo, AbstractC56275RzR abstractC56275RzR) {
        C24750yX.A0G(c142236l4, 0);
        C18O.A1L(c85633yo, 2, abstractC56275RzR);
        if (!A06(EnumC142226l3.A03, c142236l4)) {
            logWarningActionNotAvailable("start", "marker is active", c142236l4);
            return;
        }
        C94234b2 c94234b2 = C94234b2.A03;
        long jA00 = C94234b2.A00(c94234b2, c94234b2.A00.now());
        A02(c142236l4, j);
        if (A05(c142236l4)) {
            A03(c142236l4, new C43388Kea(2, j, jA00, this, c142236l4, c85633yo));
            componentAttributionLoggerStart(c142236l4, abstractC56275RzR);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void stopComponentAttribution(C142236l4 c142236l4) {
        C24750yX.A0G(c142236l4, 0);
        if (A05(c142236l4)) {
            MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerResetAttributionTracking(c142236l4.A08.A00, c142236l4.A06);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void succeed(C142236l4 c142236l4, String str, String str2, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1L(c142236l4, abstractC56275RzR);
        succeed(c142236l4, A00(), str, str2, abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void succeedForUserFlow(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR, Long l) {
        C24750yX.A0I(c142236l4, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A00;
        if (!(lightweightQuickPerformanceLogger instanceof QuickPerformanceLogger) || lightweightQuickPerformanceLogger == null) {
            return;
        }
        long jLongValue = l != null ? l.longValue() : A00();
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else if (c142236l4.A0B || A05(c142236l4)) {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55269ReL(2, jLongValue, this, lightweightQuickPerformanceLogger, abstractC56275RzR, c142236l4));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void timeout(C142236l4 c142236l4, String str, long j, AbstractC56275RzR abstractC56275RzR) {
        C24750yX.A0I(c142236l4, str);
        C24750yX.A0G(abstractC56275RzR, 3);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55322RfL(abstractC56275RzR, this, c142236l4, str, 6, j));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void timeoutForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93764aE.A13(c142236l4, str, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 == enumC142226l32 || enumC142226l3 == EnumC142226l3.A04) {
            return;
        }
        long jA00 = A00();
        if (!A06(enumC142226l32, c142236l4)) {
            A01(this, c142236l4);
        } else {
            componentAttributionLoggerEnd(c142236l4);
            A03(c142236l4, new C55322RfL(abstractC56275RzR, this, c142236l4, str, 7, jA00));
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void updateQPLInstance(QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 0);
        this.A00 = quickPerformanceLogger;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancel(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
        cancel(c142236l4, A00(), str, abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void cancelForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
        cancelForUserFlow(c142236l4, A00(), str, abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void crucialMarkerAnnotate(C142236l4 c142236l4, String str, int i) {
        C24750yX.A0I(c142236l4, str);
        if (A05(c142236l4)) {
            A03(c142236l4, new C43383KeV(this, c142236l4, str, i, 3));
        } else {
            logWarningActionNotAvailable(AbstractC10760Rg.A0J(i, "Crucial annotate [", str, " : ", "] to"), "marker is not active", c142236l4);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void fail(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93764aE.A13(c142236l4, str, abstractC56275RzR);
        fail(c142236l4, str, A00(), abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerAnnotate(C142236l4 c142236l4, String str, double d) {
        C24750yX.A0I(c142236l4, str);
        if (A05(c142236l4)) {
            A03(c142236l4, new C55262ReE(this, c142236l4, str, d));
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("annotate [");
        sbA0k.append(str);
        sbA0k.append(" : ");
        sbA0k.append(d);
        logWarningActionNotAvailable(AnonymousClass001.A0e("] to", sbA0k), "marker is not active", c142236l4);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerPoint(C142236l4 c142236l4, long j, String str, String str2, Boolean bool) {
        AbstractC93754aD.A1K(c142236l4, str);
        if (A05(c142236l4)) {
            A03(c142236l4, new C55267ReJ(this, c142236l4, bool, str, str2, j));
        } else {
            logWarningActionNotAvailable(AbstractC10760Rg.A0k("add point [", str, "] to"), "marker is not active", c142236l4);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerPointEnd(C142236l4 c142236l4, String str, String str2) {
        C24750yX.A0I(c142236l4, str);
        markerPointEnd(c142236l4, A00(), str, str2);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerPointStart(C142236l4 c142236l4, String str, String str2) {
        C24750yX.A0I(c142236l4, str);
        markerPointStart(c142236l4, A00(), str, str2);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void start(C142236l4 c142236l4, long j, AbstractC56275RzR abstractC56275RzR) {
        int iA04 = AbstractC93754aD.A04(c142236l4, abstractC56275RzR, 0);
        if (!A06(EnumC142226l3.A03, c142236l4)) {
            logWarningActionNotAvailable("start", "marker is active", c142236l4);
            return;
        }
        C94234b2 c94234b2 = C94234b2.A03;
        long jA00 = C94234b2.A00(c94234b2, c94234b2.A00.now());
        A02(c142236l4, j);
        if (!A05(c142236l4)) {
            return;
        }
        A03(c142236l4, new C43380KeS(iA04, j, jA00, this, c142236l4));
        componentAttributionLoggerStart(c142236l4, abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void startForUserFlow(C142236l4 c142236l4, long j, long j2, AbstractC56275RzR abstractC56275RzR, String str) {
        AbstractC93754aD.A1L(c142236l4, abstractC56275RzR);
        if (!A06(EnumC142226l3.A03, c142236l4)) {
            logWarningActionNotAvailable("startForUserFlow", "marker is active", c142236l4);
            return;
        }
        C94234b2 c94234b2 = C94234b2.A03;
        long jA00 = C94234b2.A00(c94234b2, c94234b2.A00.now());
        A02(c142236l4, j);
        if (!A05(c142236l4)) {
            return;
        }
        A03(c142236l4, new C55268ReK(this, c142236l4, str, j2, j, jA00));
        componentAttributionLoggerStart(c142236l4, abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void startWithQPLJoin(C142236l4 c142236l4, C85633yo c85633yo, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93764aE.A13(c142236l4, c85633yo, abstractC56275RzR);
        startWithQPLJoin(c142236l4, A00(), c85633yo, abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void succeed(C142236l4 c142236l4, long j, String str, String str2, AbstractC56275RzR abstractC56275RzR) {
        C18O.A1M(c142236l4, 0, abstractC56275RzR);
        EnumC142226l3 enumC142226l3 = c142236l4.A01;
        EnumC142226l3 enumC142226l32 = EnumC142226l3.A02;
        if (enumC142226l3 != enumC142226l32 && enumC142226l3 != EnumC142226l3.A04) {
            if (!A06(enumC142226l32, c142236l4)) {
                A01(this, c142236l4);
            } else {
                if (!c142236l4.A0B && !A05(c142236l4)) {
                    return;
                }
                componentAttributionLoggerEnd(c142236l4);
                A03(c142236l4, new C55322RfL(abstractC56275RzR, this, c142236l4, str, 5, j));
            }
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void timeout(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        AbstractC93764aE.A13(c142236l4, str, abstractC56275RzR);
        timeout(c142236l4, str, A00(), abstractC56275RzR);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerAnnotate(C142236l4 c142236l4, String str, int i) {
        C24750yX.A0I(c142236l4, str);
        if (A05(c142236l4)) {
            A03(c142236l4, new C43383KeV(this, c142236l4, str, i, 4));
        } else {
            logWarningActionNotAvailable(AbstractC10760Rg.A0J(i, "annotate [", str, " : ", "] to"), "marker is not active", c142236l4);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerAnnotate(C142236l4 c142236l4, String str, String[] strArr) {
        AbstractC93764aE.A13(c142236l4, str, strArr);
        if (A05(c142236l4)) {
            A03(c142236l4, new L9D(c142236l4, this, strArr, str, 14));
            return;
        }
        String string = Arrays.toString(strArr);
        C24750yX.A0C(string);
        logWarningActionNotAvailable(AbstractC10760Rg.A12("annotate [", str, " : ", string, "] to"), "marker is not active", c142236l4);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerAnnotate(C142236l4 c142236l4, String str, String str2) {
        boolean zA0V = C24750yX.A0V(c142236l4, str);
        if (A05(c142236l4)) {
            A03(c142236l4, new C55265ReH(this, c142236l4, str, str2, zA0V ? 1 : 0));
        } else {
            logWarningActionNotAvailable(AbstractC10760Rg.A12("annotate [", str, " : ", str2, "] to"), "marker is not active", c142236l4);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
    public void markerAnnotate(C142236l4 c142236l4, String str, long j) {
        boolean zA0V = C24750yX.A0V(c142236l4, str);
        if (A05(c142236l4)) {
            A03(c142236l4, new C55264ReG(c142236l4, this, str, zA0V ? 1 : 0, j));
        } else {
            logWarningActionNotAvailable(AbstractC10760Rg.A11("annotate [", str, " : ", "] to", j), "marker is not active", c142236l4);
        }
    }
}
