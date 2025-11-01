package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.messagingclient.componentslogger.MCIComponentAttributionLoggerAndroidBridge;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;

/* renamed from: X.RzR */
/* loaded from: classes11.dex */
public abstract class AbstractC56275RzR implements FOAMessagingPerformanceLogger {
    public LightweightQuickPerformanceLogger A00;
    public FOAMessagingPerformanceLoggerImplInterface A01;
    public final AbstractC56274RzQ A02;
    public final AbstractC57229SjG A03;
    public final Object A04;
    public final Map A05;

    public /* synthetic */ AbstractC56275RzR(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, AbstractC56274RzQ abstractC56274RzQ, final Object obj, final Map map, int i, boolean z) {
        FOAMessagingPerformanceLoggerImplInterface rGt;
        final C142256l6 c142256l6 = new C142256l6(obj);
        z = (i & 64) != 0 ? false : z;
        this.A04 = obj;
        this.A00 = lightweightQuickPerformanceLogger;
        this.A05 = map;
        this.A03 = c142256l6;
        this.A02 = abstractC56274RzQ;
        if (!c142256l6.A00() || z) {
            final LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.A00;
            rGt = new FOAMessagingPerformanceLoggerImplInterface(lightweightQuickPerformanceLogger2, c142256l6, obj, map) { // from class: X.6l7
                public LightweightQuickPerformanceLogger A00;
                public final AbstractC57229SjG A01;
                public final Object A02;
                public final Map A03;

                {
                    this.A02 = obj;
                    this.A00 = lightweightQuickPerformanceLogger2;
                    this.A03 = map;
                    this.A01 = c142256l6;
                }

                public static LightweightQuickPerformanceLogger A00(AbstractC56275RzR abstractC56275RzR, C142266l7 c142266l7, C142236l4 c142236l4, String str, boolean z2) {
                    c142266l7.onFinishLogging(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), str, z2, null, abstractC56275RzR);
                    return c142266l7.A00;
                }

                public static void A01(AbstractC56275RzR abstractC56275RzR, C142266l7 c142266l7, C142236l4 c142236l4, long j) {
                    C94234b2 c94234b2 = C94234b2.A03;
                    c142266l7.addMarkerPointsForStart(c142236l4, C94234b2.A00(c94234b2, c94234b2.A00.now()), j);
                    c142266l7.componentAttributionLoggerStart(c142236l4, abstractC56275RzR);
                }

                public static void A02(C142266l7 c142266l7, C142236l4 c142236l4, String str) {
                    c142266l7.logWarningActionNotAvailable(str, "marker is not active", c142236l4);
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private final void A03(C142236l4 c142236l4, long j) {
                    int iOrdinal = c142236l4.A00.ordinal();
                    if (iOrdinal != 0) {
                        try {
                            if (iOrdinal == 1) {
                                Object obj2 = c142236l4.A03.get("app_start_time");
                                if (obj2 instanceof Long) {
                                    Number number = (Number) obj2;
                                    if (number.longValue() > 0 && number.longValue() < j) {
                                        j = number.longValue();
                                    }
                                }
                            } else if (iOrdinal == 2) {
                                Object obj3 = c142236l4.A03.get("swipe_timestamp");
                                if (obj3 instanceof Long) {
                                    Number number2 = (Number) obj3;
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

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void addMarkerPointsForStart(C142236l4 c142236l4, long j, long j2) {
                    Long l;
                    C24750yX.A0G(c142236l4, 0);
                    PeX peX = c142236l4.A00;
                    if (peX == PeX.A05) {
                        if (isTouchUpTimestampValid(j, j2)) {
                            markerPointStart(c142236l4, j, AbstractC142276l8.A00(C0RG.A01), null);
                            markerAnnotate(c142236l4, "back_start_on_touch_up", true);
                        } else {
                            logWarning(AbstractC10760Rg.A0j("Skipped logging invalid touchUp timestamp: touchUpTimestamp - ", ", timestamp - ", j, j2));
                            markerAnnotate(c142236l4, "back_start_on_touch_up", false);
                            StringBuilder sb = new StringBuilder();
                            sb.append(j);
                            sb.append(':');
                            sb.append(j2);
                            markerAnnotate(c142236l4, "invalid_touch_up", sb.toString());
                        }
                    } else if (peX == PeX.A02 && (l = c142236l4.A02) != null) {
                        markerPointStart(c142236l4, l.longValue(), AbstractC142276l8.A00(C0RG.A0C), null);
                    }
                    markerPointStart(c142236l4, j2, AbstractC142276l8.A00(C0RG.A00), null);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void annotateRepeatablePoints(C142236l4 c142236l4, String str) {
                    Map map2;
                    C142286l9 c142286l9;
                    int iMax;
                    C24750yX.A0G(c142236l4, 0);
                    C24750yX.A0G(str, 1);
                    if (!isMarkerOn(c142236l4) || (map2 = this.A03) == null || (c142286l9 = (C142286l9) map2.get(str)) == null || (iMax = Math.max(c142286l9.A02.get(), c142286l9.A03.get())) <= 0) {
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
                    cancelInternal(c142236l4, (short) 4340, null, AwakeTimeSinceBootClock.INSTANCE.now(), abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void cancelBackground(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR) {
                    AbstractC93754aD.A1L(c142236l4, abstractC56275RzR);
                    cancelInternal(c142236l4, (short) 630, str, j, abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void cancelBackgroundForUserFlow(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR) {
                    QuickPerformanceLogger quickPerformanceLogger;
                    C18O.A1L(c142236l4, 0, abstractC56275RzR);
                    if (isMarkerOn(c142236l4)) {
                        onFinishLogging(c142236l4, j, str, false, null, abstractC56275RzR);
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A00;
                        if ((lightweightQuickPerformanceLogger3 instanceof QuickPerformanceLogger) && (quickPerformanceLogger = (QuickPerformanceLogger) lightweightQuickPerformanceLogger3) != null) {
                            quickPerformanceLogger.markerEndForUserFlow(c142236l4.A08.A00, null, c142236l4.A06, (short) 630, j, TimeUnit.MILLISECONDS);
                            c142236l4.A01 = EnumC142226l3.A04;
                        }
                    } else {
                        A02(this, c142236l4, "cancel_background");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void cancelForUserFlow(C142236l4 c142236l4, long j, String str, AbstractC56275RzR abstractC56275RzR) {
                    QuickPerformanceLogger quickPerformanceLogger;
                    C18O.A1L(c142236l4, 0, abstractC56275RzR);
                    if (isMarkerOn(c142236l4)) {
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A00;
                        if ((lightweightQuickPerformanceLogger3 instanceof QuickPerformanceLogger) && (quickPerformanceLogger = (QuickPerformanceLogger) lightweightQuickPerformanceLogger3) != null) {
                            onFinishLogging(c142236l4, j, str, false, null, abstractC56275RzR);
                            quickPerformanceLogger.markerEndForUserFlow(c142236l4.A08.A00, null, c142236l4.A06, (short) 4, j, TimeUnit.MILLISECONDS);
                            c142236l4.A01 = EnumC142226l3.A04;
                        }
                    } else {
                        A02(this, c142236l4, "cancel");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void cancelInternal(C142236l4 c142236l4, short s, String str, long j, AbstractC56275RzR abstractC56275RzR) {
                    C18O.A1M(c142236l4, 0, abstractC56275RzR);
                    if (isMarkerOn(c142236l4)) {
                        onFinishLogging(c142236l4, j, str, false, null, abstractC56275RzR);
                        this.A00.markerEnd(c142236l4.A08.A00, c142236l4.A06, s, j, TimeUnit.MILLISECONDS);
                        c142236l4.A01 = EnumC142226l3.A04;
                    } else {
                        A02(this, c142236l4, "cancel");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void cancelNavigation(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
                    AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
                    cancelInternal(c142236l4, (short) 615, str, AwakeTimeSinceBootClock.INSTANCE.now(), abstractC56275RzR);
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
                    C24750yX.A0G(c142236l4, 0);
                    C24750yX.A0G(abstractC56275RzR, 1);
                    if (c142236l4.A04) {
                        C142196ky c142196ky = c142236l4.A08;
                        C0CT.A01(32L, "US2S.startComponentAttributionLogger", 488410152);
                        C142206l1 c142206l1 = c142236l4.A07;
                        if (c142206l1 != null) {
                            MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerStartWithContext(c142196ky.A00, c142236l4.A06, c142206l1.A00, "", 1, abstractC56275RzR);
                        } else {
                            MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerStartWithFlags(c142196ky.A00, c142236l4.A06, Integer.MAX_VALUE, null, 1);
                        }
                        C0CT.A00(32L, 1840470975);
                        C0CT.A01(32L, "US2S.componentAttributionLoggerSetContext", -1086289404);
                        C0CT.A00(32L, -949480462);
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void crucialMarkerAnnotate(C142236l4 c142236l4, String str, int i2) {
                    C24750yX.A0I(c142236l4, str);
                    if (isMarkerOn(c142236l4)) {
                        this.A00.markerAnnotateCrucialForUserFlow(c142236l4.A08.A00, c142236l4.A06, str, i2);
                    } else {
                        A02(this, c142236l4, AbstractC10760Rg.A0J(i2, "Crucial annotate [", str, " : ", "] to"));
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void drop(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR) {
                    boolean zA0V = C24750yX.A0V(c142236l4, abstractC56275RzR);
                    if (c142236l4.A0B || isMarkerOn(c142236l4)) {
                        onFinishLogging(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), null, zA0V, null, abstractC56275RzR);
                        this.A00.markerDrop(c142236l4.A08.A00, c142236l4.A06);
                    } else {
                        A02(this, c142236l4, "drop");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void dropForUserFlow(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR) {
                    boolean zA0V = C24750yX.A0V(c142236l4, abstractC56275RzR);
                    if (c142236l4.A0B || isMarkerOn(c142236l4)) {
                        onFinishLogging(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), null, zA0V, null, abstractC56275RzR);
                        this.A00.markerDropForUserFlow(c142236l4.A08.A00, c142236l4.A06);
                    } else {
                        A02(this, c142236l4, "drop");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void fail(C142236l4 c142236l4, String str, long j, AbstractC56275RzR abstractC56275RzR) {
                    boolean zA0U = C24750yX.A0U(c142236l4, str);
                    C24750yX.A0G(abstractC56275RzR, 3);
                    if (!isMarkerOn(c142236l4)) {
                        A02(this, c142236l4, "fail");
                    } else {
                        A00(abstractC56275RzR, this, c142236l4, str, zA0U).markerEnd(c142236l4.A08.A00, c142236l4.A06, (short) 3, j, TimeUnit.MILLISECONDS);
                        c142236l4.A01 = EnumC142226l3.A04;
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void failForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
                    C24750yX.A0G(c142236l4, 0);
                    C18P.A1I(str, abstractC56275RzR);
                    if (c142236l4.A0B || isMarkerOn(c142236l4)) {
                        A00(abstractC56275RzR, this, c142236l4, str, false).markerEndForUserFlow(c142236l4.A08.A00, c142236l4.A06, (short) 3);
                        c142236l4.A01 = EnumC142226l3.A04;
                    } else {
                        A02(this, c142236l4, "fail");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public String getIndexPostfix(String str, Boolean bool, long j) {
                    C142286l9 c142286l9;
                    int iIncrementAndGet;
                    AtomicLong atomicLong;
                    C24750yX.A0G(str, 0);
                    Map map2 = this.A03;
                    if (map2 == null || (c142286l9 = (C142286l9) map2.get(str)) == null) {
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
                public synchronized void getMarkerEditorAndExecute(C142236l4 c142236l4, Function1 function1) {
                    C24750yX.A0I(c142236l4, function1);
                    function1.invoke(this.A00.withMarker(c142236l4.A08.A00, c142236l4.A06));
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public EnumC142226l3 getMarkerStatus(C142236l4 c142236l4) {
                    C24750yX.A0G(c142236l4, 0);
                    return c142236l4.A01;
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public long getStartTimestamp(long j, long j2, boolean z2) {
                    return (z2 && isTouchUpTimestampValid(j, j2) && j <= j2) ? j : j2;
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void idle(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
                    C24750yX.A0H(c142236l4, 0, abstractC56275RzR);
                    if (isMarkerOn(c142236l4)) {
                        A00(abstractC56275RzR, this, c142236l4, str, false).markerEnd(c142236l4.A08.A00, c142236l4.A06, (short) 12);
                        c142236l4.A01 = EnumC142226l3.A04;
                    } else {
                        A02(this, c142236l4, "idle");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized boolean isMarkerOn(C142236l4 c142236l4) {
                    boolean zIsMarkerOn;
                    zIsMarkerOn = false;
                    C24750yX.A0G(c142236l4, 0);
                    if (c142236l4.A01 != EnumC142226l3.A06) {
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A00;
                        int i2 = c142236l4.A08.A00;
                        int i3 = c142236l4.A06;
                        if (lightweightQuickPerformanceLogger3.isMarkerOn(i2, i3, false)) {
                            this.A00.markerAnnotate(i2, i3, "marker_fails_to_end", true);
                        }
                    } else {
                        zIsMarkerOn = this.A00.isMarkerOn(c142236l4.A08.A00, c142236l4.A06, true);
                    }
                    return zIsMarkerOn;
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public boolean isTouchUpTimestampValid(long j, long j2) {
                    return 1 <= j && j < j2;
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void logAggregatedSubspan(C142236l4 c142236l4) {
                    C24750yX.A0G(c142236l4, 0);
                    Map map2 = this.A03;
                    if (map2 != null) {
                        Iterator itA12 = AnonymousClass001.A12(map2);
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
                    C24750yX.A0G(c142236l4, 0);
                    markerPointEnd(c142236l4, AbstractC142276l8.A00(C0RG.A01), null);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void logError(String str) {
                    C24750yX.A0G(str, 0);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void logExtraAnnotations(C142236l4 c142236l4) {
                    int i2;
                    C24750yX.A0G(c142236l4, 0);
                    if (isMarkerOn(c142236l4)) {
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
                                markerAnnotate(c142236l4, strA0j, ((Number) value).doubleValue());
                            } else if (value instanceof Boolean) {
                                markerAnnotate(c142236l4, strA0j, AnonymousClass001.A1U(value));
                            } else if (value instanceof Object[]) {
                                Object[] objArr = (Object[]) value;
                                int length = objArr.length;
                                while (true) {
                                    if (i2 >= length) {
                                        C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                                        markerAnnotate(c142236l4, strA0j, (String[]) value);
                                        break;
                                    }
                                    i2 = objArr[i2] instanceof String ? i2 + 1 : 0;
                                }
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
                    C24750yX.A0G(str, 0);
                    C24750yX.A0G(str2, 1);
                    C24750yX.A0G(c142236l4, 2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Cannot ");
                    sb.append(str);
                    sb.append(" marker because ");
                    sb.append(str2);
                    sb.append(". [markerName = ");
                    sb.append(c142236l4.A08.A01);
                    sb.append(", instanceKey = ");
                    sb.append(c142236l4.A06);
                    sb.append(']');
                    logWarning(sb.toString());
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void markerAnnotate(C142236l4 c142236l4, String str, double d) {
                    C24750yX.A0I(c142236l4, str);
                    if (isMarkerOn(c142236l4)) {
                        this.A00.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, str, d);
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("annotate [");
                        sbA0k.append(str);
                        sbA0k.append(" : ");
                        sbA0k.append(d);
                        A02(this, c142236l4, AnonymousClass001.A0e("] to", sbA0k));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0045 A[Catch: all -> 0x007d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x001a, B:9:0x0025, B:10:0x0027, B:11:0x002b, B:13:0x0045, B:18:0x005c, B:20:0x0064, B:14:0x004c, B:16:0x0056, B:21:0x006b), top: B:27:0x0001 }] */
                /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[Catch: all -> 0x007d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x001a, B:9:0x0025, B:10:0x0027, B:11:0x002b, B:13:0x0045, B:18:0x005c, B:20:0x0064, B:14:0x004c, B:16:0x0056, B:21:0x006b), top: B:27:0x0001 }] */
                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public synchronized void markerPoint(C142236l4 c142236l4, long j, String str, String str2, Boolean bool) {
                    String strA00;
                    Integer num;
                    Long l;
                    C24750yX.A0G(c142236l4, 0);
                    C24750yX.A0G(str, 2);
                    if (isMarkerOn(c142236l4)) {
                        String indexPostfix = getIndexPostfix(str, bool, j);
                        if (indexPostfix != null) {
                            if (C24750yX.areEqual(bool, true)) {
                                num = C0RG.A00;
                            } else if (C24750yX.areEqual(bool, false)) {
                                num = C0RG.A01;
                            } else {
                                strA00 = "";
                                this.A00.markerPoint(c142236l4.A08.A00, c142236l4.A06, AbstractC10760Rg.A0k(str, indexPostfix, strA00), str2, j, TimeUnit.MILLISECONDS);
                                annotateRepeatablePoints(c142236l4, str);
                                l = c142236l4.A02;
                                if (l != null) {
                                    markerAnnotate(c142236l4, "missing_start_timestamp", true);
                                } else if (j < l.longValue()) {
                                    markerAnnotate(c142236l4, "negative_marker_timestamp", true);
                                }
                            }
                            strA00 = AbstractC142296lA.A00(num);
                            this.A00.markerPoint(c142236l4.A08.A00, c142236l4.A06, AbstractC10760Rg.A0k(str, indexPostfix, strA00), str2, j, TimeUnit.MILLISECONDS);
                            annotateRepeatablePoints(c142236l4, str);
                            l = c142236l4.A02;
                            if (l != null) {
                            }
                        }
                    } else {
                        logWarningActionNotAvailable(AbstractC10760Rg.A0k("add point [", str, "] to"), "marker is not active", c142236l4);
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void markerPointEnd(C142236l4 c142236l4, long j, String str, String str2) {
                    C24750yX.A0H(c142236l4, 0, str);
                    markerPoint(c142236l4, j, str, str2, false);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void markerPointStart(C142236l4 c142236l4, long j, String str, String str2) {
                    C24750yX.A0G(c142236l4, 0);
                    C24750yX.A0G(str, 2);
                    markerPoint(c142236l4, j, str, str2, true);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void onFinishLogging(C142236l4 c142236l4, long j, String str, boolean z2, String str2, AbstractC56275RzR abstractC56275RzR) {
                    C18O.A1N(c142236l4, 0, abstractC56275RzR);
                    if (z2) {
                        componentAttributionLoggerDrop(c142236l4);
                    } else {
                        markerPointEnd(c142236l4, j, AbstractC142276l8.A00(C0RG.A00), str2);
                        if (str != null) {
                            markerAnnotate(c142236l4, "end_reason", str);
                        }
                        logExtraAnnotations(c142236l4);
                        componentAttributionLoggerEnd(c142236l4);
                        markerAnnotate(c142236l4, "end_by_base_logger", true);
                        this.A00.withMarker(c142236l4.A08.A00, c142236l4.A06).markerEditingCompleted();
                    }
                    if (c142236l4.A09 == EnumC142216l2.A02) {
                        abstractC56275RzR.A08();
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void restartComponentAttribution(C142236l4 c142236l4) {
                    C24750yX.A0G(c142236l4, 0);
                    C142196ky c142196ky = c142236l4.A08;
                    C142306lC c142306lC = MCIComponentAttributionLoggerAndroidBridge.Companion;
                    MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerAddAttributionTracking(c142196ky.A00, c142236l4.A06);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void start(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR) {
                    C24750yX.A0I(c142236l4, abstractC56275RzR);
                    start(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void startForUserFlow(C142236l4 c142236l4, long j, long j2, AbstractC56275RzR abstractC56275RzR, String str) {
                    AbstractC93754aD.A1L(c142236l4, abstractC56275RzR);
                    if (isMarkerOn(c142236l4)) {
                        logWarningActionNotAvailable("start", "marker is active", c142236l4);
                    } else {
                        c142236l4.A01 = EnumC142226l3.A06;
                        A03(c142236l4, j);
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A00;
                        int i2 = c142236l4.A08.A00;
                        int i3 = c142236l4.A06;
                        Long l = c142236l4.A02;
                        lightweightQuickPerformanceLogger3.markerStartForUserFlow(i2, i3, str, false, j2, l != null ? l.longValue() : j, TimeUnit.MILLISECONDS);
                        this.A00.withMarker(i2, i3).setSurviveUserSwitch(false);
                        A01(abstractC56275RzR, this, c142236l4, j);
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void startWithQPLJoin(C142236l4 c142236l4, long j, C85633yo c85633yo, AbstractC56275RzR abstractC56275RzR) {
                    QuickPerformanceLogger quickPerformanceLogger;
                    AbstractC93764aE.A0j(0, c142236l4, c85633yo, abstractC56275RzR);
                    if (isMarkerOn(c142236l4)) {
                        logWarningActionNotAvailable("start", "marker is active", c142236l4);
                    } else {
                        c142236l4.A01 = EnumC142226l3.A06;
                        A03(c142236l4, j);
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A00;
                        if ((lightweightQuickPerformanceLogger3 instanceof QuickPerformanceLogger) && (quickPerformanceLogger = (QuickPerformanceLogger) lightweightQuickPerformanceLogger3) != null) {
                            int i2 = c142236l4.A08.A00;
                            int i3 = c142236l4.A06;
                            Long l = c142236l4.A02;
                            quickPerformanceLogger.markerStartWithCancelPolicy(i2, false, i3, l != null ? l.longValue() : j, TimeUnit.MILLISECONDS, c85633yo.A01);
                            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i2, i3);
                            C24750yX.A0C(markerEditorWithMarker);
                            AbstractC85653yq.A00(markerEditorWithMarker, c85633yo);
                            markerEditorWithMarker.setSurviveUserSwitch(false);
                            A01(abstractC56275RzR, this, c142236l4, j);
                        }
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void stopComponentAttribution(C142236l4 c142236l4) {
                    C24750yX.A0G(c142236l4, 0);
                    C142196ky c142196ky = c142236l4.A08;
                    C142306lC c142306lC = MCIComponentAttributionLoggerAndroidBridge.Companion;
                    MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerResetAttributionTracking(c142196ky.A00, c142236l4.A06);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void succeed(C142236l4 c142236l4, String str, String str2, AbstractC56275RzR abstractC56275RzR) {
                    AbstractC93754aD.A1L(c142236l4, abstractC56275RzR);
                    succeed(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), str, str2, abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void succeedForUserFlow(C142236l4 c142236l4, AbstractC56275RzR abstractC56275RzR, Long l) {
                    QuickPerformanceLogger quickPerformanceLogger;
                    boolean zA0U = C24750yX.A0U(c142236l4, abstractC56275RzR);
                    if (c142236l4.A0B || isMarkerOn(c142236l4)) {
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A00;
                        if ((lightweightQuickPerformanceLogger3 instanceof QuickPerformanceLogger) && (quickPerformanceLogger = (QuickPerformanceLogger) lightweightQuickPerformanceLogger3) != null) {
                            long jLongValue = l != null ? l.longValue() : AwakeTimeSinceBootClock.INSTANCE.now();
                            onFinishLogging(c142236l4, jLongValue, null, zA0U, null, abstractC56275RzR);
                            quickPerformanceLogger.markerEndForUserFlow(c142236l4.A08.A00, null, c142236l4.A06, (short) 2, jLongValue, TimeUnit.MILLISECONDS);
                            c142236l4.A01 = EnumC142226l3.A04;
                        }
                    } else {
                        A02(this, c142236l4, "succeed");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void timeout(C142236l4 c142236l4, String str, long j, AbstractC56275RzR abstractC56275RzR) {
                    C24750yX.A0G(c142236l4, 0);
                    C18P.A1J(str, abstractC56275RzR);
                    if (isMarkerOn(c142236l4)) {
                        A00(abstractC56275RzR, this, c142236l4, str, false).markerEnd(c142236l4.A08.A00, c142236l4.A06, (short) 113, j, TimeUnit.MILLISECONDS);
                        c142236l4.A01 = EnumC142226l3.A04;
                    } else {
                        A02(this, c142236l4, "timeout");
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void timeoutForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
                    C24750yX.A0G(c142236l4, 0);
                    C18P.A1I(str, abstractC56275RzR);
                    if (isMarkerOn(c142236l4)) {
                        A00(abstractC56275RzR, this, c142236l4, str, false).markerEndForUserFlow(c142236l4.A08.A00, c142236l4.A06, (short) 113);
                        c142236l4.A01 = EnumC142226l3.A04;
                    } else {
                        A02(this, c142236l4, "timeout");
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
                    cancel(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), str, abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void cancelForUserFlow(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
                    AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
                    cancelForUserFlow(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), str, abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void crucialMarkerAnnotate(C142236l4 c142236l4, String str, String str2) {
                    AbstractC93764aE.A13(c142236l4, str, str2);
                    if (isMarkerOn(c142236l4)) {
                        this.A00.markerAnnotateCrucialForUserFlow(c142236l4.A08.A00, c142236l4.A06, str, str2);
                    } else {
                        A02(this, c142236l4, AbstractC10760Rg.A12("Crucial annotate [", str, " : ", str2, "] to"));
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void fail(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
                    AbstractC93764aE.A13(c142236l4, str, abstractC56275RzR);
                    fail(c142236l4, str, AwakeTimeSinceBootClock.INSTANCE.now(), abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void markerAnnotate(C142236l4 c142236l4, String str, String[] strArr) {
                    AbstractC93764aE.A13(c142236l4, str, strArr);
                    if (isMarkerOn(c142236l4)) {
                        this.A00.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, str, strArr);
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("annotate [");
                        sbA0k.append(str);
                        sbA0k.append(" : ");
                        sbA0k.append(strArr);
                        A02(this, c142236l4, AnonymousClass001.A0e("] to", sbA0k));
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void markerPoint(C142236l4 c142236l4, String str, String str2) {
                    C24750yX.A0G(c142236l4, 0);
                    C24750yX.A0G(str, 1);
                    markerPoint(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), str, str2, null);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void markerPointEnd(C142236l4 c142236l4, String str, String str2) {
                    C24750yX.A0I(c142236l4, str);
                    markerPointEnd(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), str, str2);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void markerPointStart(C142236l4 c142236l4, String str, String str2) {
                    C24750yX.A0I(c142236l4, str);
                    markerPointStart(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), str, str2);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void start(C142236l4 c142236l4, long j, AbstractC56275RzR abstractC56275RzR) {
                    long jLongValue;
                    AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
                    if (!isMarkerOn(c142236l4)) {
                        c142236l4.A01 = EnumC142226l3.A06;
                        A03(c142236l4, j);
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A00;
                        int i2 = c142236l4.A08.A00;
                        int i3 = c142236l4.A06;
                        Long l = c142236l4.A02;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = j;
                        }
                        lightweightQuickPerformanceLogger3.markerStartWithCancelPolicy(i2, false, i3, jLongValue, TimeUnit.MILLISECONDS);
                        this.A00.withMarker(i2, i3).setSurviveUserSwitch(false);
                        A01(abstractC56275RzR, this, c142236l4, j);
                    } else {
                        logWarningActionNotAvailable("start", "marker is active", c142236l4);
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void startForUserFlow(C142236l4 c142236l4, long j, AbstractC56275RzR abstractC56275RzR) {
                    AbstractC93754aD.A1K(c142236l4, abstractC56275RzR);
                    startForUserFlow(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), j, abstractC56275RzR, null);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void startWithQPLJoin(C142236l4 c142236l4, C85633yo c85633yo, AbstractC56275RzR abstractC56275RzR) {
                    AbstractC93764aE.A13(c142236l4, c85633yo, abstractC56275RzR);
                    startWithQPLJoin(c142236l4, AwakeTimeSinceBootClock.INSTANCE.now(), c85633yo, abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void succeed(C142236l4 c142236l4, long j, String str, String str2, AbstractC56275RzR abstractC56275RzR) {
                    C18O.A1M(c142236l4, 0, abstractC56275RzR);
                    if (!c142236l4.A0B && !isMarkerOn(c142236l4)) {
                        A02(this, c142236l4, "succeed");
                        return;
                    }
                    onFinishLogging(c142236l4, j, str2, false, str, abstractC56275RzR);
                    this.A00.markerEnd(c142236l4.A08.A00, c142236l4.A06, (short) 2, j, TimeUnit.MILLISECONDS);
                    c142236l4.A01 = EnumC142226l3.A04;
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public void timeout(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
                    AbstractC93764aE.A13(c142236l4, str, abstractC56275RzR);
                    timeout(c142236l4, str, AwakeTimeSinceBootClock.INSTANCE.now(), abstractC56275RzR);
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void markerAnnotate(C142236l4 c142236l4, String str, long j) {
                    C24750yX.A0I(c142236l4, str);
                    if (isMarkerOn(c142236l4)) {
                        this.A00.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, str, j);
                    } else {
                        A02(this, c142236l4, AbstractC10760Rg.A11("annotate [", str, " : ", "] to", j));
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void markerAnnotate(C142236l4 c142236l4, String str, boolean z2) {
                    C24750yX.A0G(c142236l4, 0);
                    C24750yX.A0G(str, 1);
                    if (isMarkerOn(c142236l4)) {
                        this.A00.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, str, z2);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("annotate [");
                        sb.append(str);
                        sb.append(" : ");
                        sb.append(z2);
                        sb.append("] to");
                        logWarningActionNotAvailable(sb.toString(), "marker is not active", c142236l4);
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void markerAnnotate(C142236l4 c142236l4, String str, int i2) {
                    C24750yX.A0G(c142236l4, 0);
                    C24750yX.A0G(str, 1);
                    if (isMarkerOn(c142236l4)) {
                        this.A00.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, str, i2);
                    } else {
                        logWarningActionNotAvailable(AbstractC10760Rg.A0J(i2, "annotate [", str, " : ", "] to"), "marker is not active", c142236l4);
                    }
                }

                @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface
                public synchronized void markerAnnotate(C142236l4 c142236l4, String str, String str2) {
                    C24750yX.A0G(c142236l4, 0);
                    C24750yX.A0G(str, 1);
                    if (isMarkerOn(c142236l4)) {
                        this.A00.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, str, str2);
                    } else {
                        logWarningActionNotAvailable(AbstractC10760Rg.A12("annotate [", str, " : ", str2, "] to"), "marker is not active", c142236l4);
                    }
                }
            };
        } else {
            rGt = new RGt(this.A00, abstractC56274RzQ, c142256l6, map);
        }
        this.A01 = rGt;
    }

    @NeverInline
    public static FOAMessagingPerformanceLoggerImplInterface A02(AbstractC56275RzR abstractC56275RzR, Object obj) {
        C24750yX.A0G(obj, 0);
        return abstractC56275RzR.A01;
    }

    public static final void A03(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        A02(abstractC56275RzR, c142236l4).markerPoint(c142236l4, str, null);
    }

    public static final void A04(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        A02(abstractC56275RzR, c142236l4).markerPointEnd(c142236l4, str, null);
    }

    public static final void A05(C142236l4 c142236l4, String str, AbstractC56275RzR abstractC56275RzR) {
        A02(abstractC56275RzR, c142236l4).markerPointStart(c142236l4, str, null);
    }

    public void A08() {
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void crucialMarkerAnnotate(C142236l4 c142236l4, String str, int i) {
        C24750yX.A0I(c142236l4, str);
        this.A01.crucialMarkerAnnotate(c142236l4, str, i);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerAnnotate(C142236l4 c142236l4, String str, double d) {
        C24750yX.A0I(c142236l4, str);
        this.A01.markerAnnotate(c142236l4, str, d);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerPoint(C142236l4 c142236l4, long j, String str, String str2, Boolean bool) {
        AbstractC93754aD.A1K(c142236l4, str);
        this.A01.markerPoint(c142236l4, j, str, str2, bool);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerPointEnd(C142236l4 c142236l4, long j, String str, String str2) {
        AbstractC93754aD.A1K(c142236l4, str);
        this.A01.markerPointEnd(c142236l4, j, str, str2);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerPointStart(C142236l4 c142236l4, long j, String str, String str2) {
        AbstractC93754aD.A1K(c142236l4, str);
        this.A01.markerPointStart(c142236l4, j, str, str2);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onAppForegrounded() {
        if (this instanceof AbstractC56276RzS) {
            AbstractC56276RzS abstractC56276RzS = (AbstractC56276RzS) this;
            Iterator itA12 = AnonymousClass001.A12(abstractC56276RzS.A03);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                entryA13.getKey();
                A03((C142236l4) entryA13.getValue(), AbstractC142276l8.A00(C0RG.A0N), abstractC56276RzS);
            }
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void crucialMarkerAnnotate(C142236l4 c142236l4, String str, String str2) {
        AbstractC93764aE.A13(c142236l4, str, str2);
        this.A01.crucialMarkerAnnotate(c142236l4, str, str2);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerAnnotate(C142236l4 c142236l4, String str, int i) {
        C24750yX.A0I(c142236l4, str);
        this.A01.markerAnnotate(c142236l4, str, i);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerAnnotate(C142236l4 c142236l4, String str, long j) {
        C24750yX.A0I(c142236l4, str);
        this.A01.markerAnnotate(c142236l4, str, j);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerAnnotate(C142236l4 c142236l4, String str, String str2) {
        C24750yX.A0I(c142236l4, str);
        this.A01.markerAnnotate(c142236l4, str, str2);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerAnnotate(C142236l4 c142236l4, String str, boolean z) {
        C24750yX.A0I(c142236l4, str);
        this.A01.markerAnnotate(c142236l4, str, z);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void markerAnnotate(C142236l4 c142236l4, String str, String[] strArr) {
        AbstractC93764aE.A13(c142236l4, str, strArr);
        this.A01.markerAnnotate(c142236l4, str, strArr);
    }
}
