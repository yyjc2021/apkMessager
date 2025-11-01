package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2sZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62652sZ implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f185$t;

    public C62652sZ(int i) {
        this.f185$t = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f185$t) {
            case 0:
                return C1AI.A00();
            case 1:
                if (C1FS.A00) {
                    C18960nH.A0F("QuickPerformanceLoggerModule", "Providing Dummy QPL...");
                    C50890OgS c50890OgS = new C50890OgS();
                    QuickPerformanceLoggerProvider.A00 = c50890OgS;
                    return c50890OgS;
                }
                C18960nH.A0F("QuickPerformanceLoggerModule", "Providing QPL... begin");
                AwakeTimeSinceBootClock awakeTimeSinceBootClock = (AwakeTimeSinceBootClock) C272118f.A01(65755);
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                C62752sj c62752sj = new C62752sj(9);
                C271818c c271818cA00 = C271818c.A00(16495);
                C271818c c271818cA002 = C271818c.A00(65889);
                C271918d c271918d = new C271918d(C18P.A0H(), 16942);
                C62752sj c62752sj2 = new C62752sj(10);
                C62752sj c62752sj3 = new C62752sj(11);
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                C0NH c0nhA0D = C18O.A0D();
                C271818c c271818cA003 = C271818c.A00(65883);
                C1FT c1ft = (C1FT) C272118f.A01(16513);
                C271818c c271818cA004 = C271818c.A00(16499);
                final Set set = (Set) AbstractC272018e.A08(null, null, 63);
                C271818c c271818cA005 = C271818c.A00(16507);
                C271918d c271918d2 = new C271918d((InterfaceC76673fl) null, 16505);
                if (C1FS.A02.getAndSet(true)) {
                    c0nhA0D.softReport("qpl_provider_reentry", "provideQuickPerformanceLogger was already called. Is there a DI cycle?", new IllegalStateException());
                }
                try {
                    C271818c c271818cA006 = quickPerformanceLoggerGKs.isHealthMonitoringEnabled() ? C271818c.A00(16501) : null;
                    final C271818c c271818cA007 = quickPerformanceLoggerGKs.enableCrashReporting() ? C271818c.A00(16508) : null;
                    InterfaceC12750aj interfaceC12750aj = new InterfaceC12750aj() { // from class: X.1GW
                        /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
                        /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
                        @Override // p000X.InterfaceC12750aj
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object get() {
                            Object objA01;
                            InterfaceC12750aj interfaceC12750aj2 = c271818cA007;
                            Set set2 = set;
                            boolean z = C1FS.A00;
                            Object obj = interfaceC12750aj2 == null ? null : interfaceC12750aj2.get();
                            QuickPerformanceLoggerGKs quickPerformanceLoggerGKs2 = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                            ArrayList arrayList = new ArrayList();
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                            if (!quickPerformanceLoggerGKs2.enableInstrumentationErrorDetection()) {
                                if (quickPerformanceLoggerGKs2.enableInstrumentationErrorDetectionV2()) {
                                    final int instrumentationMistakesStackTraceSamplingRate = quickPerformanceLoggerGKs2.getInstrumentationMistakesStackTraceSamplingRate();
                                    final Random random = new Random();
                                    objA01 = new InterfaceC09760Mm(instrumentationMistakesStackTraceSamplingRate, random) { // from class: X.3TJ
                                        public final int A00;
                                        public final Random A01;
                                        public final ConcurrentHashMap A02 = new ConcurrentHashMap();
                                        public final ConcurrentHashMap A03 = new ConcurrentHashMap();
                                        public volatile C0N2 A04;

                                        {
                                            this.A00 = instrumentationMistakesStackTraceSamplingRate;
                                            this.A01 = random;
                                        }

                                        public static final long A00(int i, int i2) {
                                            return (i & KeyPairVersion.UINT32MAX) | (i2 << 32);
                                        }

                                        public static final void A01(BTN btn, String str) {
                                            if (btn.A01) {
                                                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                                                C064105z c064105z = (C064105z) btn.A00;
                                                if (c064105z != null) {
                                                    synchronized (c064105z) {
                                                        String strA0Z = AbstractC10760Rg.A0Z("qpl_stack_trace_", str);
                                                        C24750yX.A0F(stackTrace);
                                                        c064105z.A04(strA0Z, AbstractC061004r.A05("\n", "", "", null, stackTrace));
                                                    }
                                                }
                                            }
                                        }

                                        private final void A02(C064105z c064105z) {
                                            C0N2 c0n2;
                                            Number number;
                                            List listUnmodifiableList;
                                            String strA0w;
                                            List listUnmodifiableList2;
                                            List listUnmodifiableList3;
                                            List listUnmodifiableList4;
                                            Number number2;
                                            Number number3;
                                            if (c064105z == null || (c0n2 = this.A04) == null) {
                                                return;
                                            }
                                            int i = c064105z.A07;
                                            int i2 = c064105z.A06;
                                            List list = c064105z.A02;
                                            long jCurrentMonotonicTimestampNanos = (list == null || (number3 = (Number) AbstractC12100Xa.A0a(list, 0)) == null) ? c0n2.currentMonotonicTimestampNanos() : number3.longValue();
                                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                            c0n2.Bis(i, i2, jCurrentMonotonicTimestampNanos, timeUnit, 1);
                                            List list2 = c064105z.A00;
                                            if (list2 != null && (listUnmodifiableList3 = Collections.unmodifiableList(list2)) != null) {
                                                int size = listUnmodifiableList3.size();
                                                for (int i3 = 0; i3 < size; i3++) {
                                                    String strA0w2 = C18N.A0w(listUnmodifiableList3, i3);
                                                    List list3 = c064105z.A01;
                                                    c0n2.Bih(i, i2, strA0w2, (list3 == null || (listUnmodifiableList4 = Collections.unmodifiableList(list3)) == null || (number2 = (Number) listUnmodifiableList4.get(i3)) == null) ? -1 : number2.intValue());
                                                }
                                            }
                                            List list4 = c064105z.A04;
                                            if (list4 != null && (listUnmodifiableList = Collections.unmodifiableList(list4)) != null) {
                                                int size2 = listUnmodifiableList.size();
                                                for (int i4 = 0; i4 < size2; i4++) {
                                                    String strA0w3 = C18N.A0w(listUnmodifiableList, i4);
                                                    List list5 = c064105z.A05;
                                                    if (list5 == null || (listUnmodifiableList2 = Collections.unmodifiableList(list5)) == null || (strA0w = C18N.A0w(listUnmodifiableList2, i4)) == null) {
                                                        strA0w = StrictModeDI.empty;
                                                    }
                                                    c0n2.Bii(i, i2, strA0w3, strA0w);
                                                }
                                            }
                                            List list6 = c064105z.A03;
                                            if (list6 != null) {
                                                int size3 = list6.size();
                                                for (int i5 = 0; i5 < size3; i5++) {
                                                    String str = (String) list6.get(i5);
                                                    List list7 = c064105z.A02;
                                                    c0n2.Biq(i, i2, str, (list7 == null || (number = (Number) list7.get(i5)) == null) ? 0L : number.longValue());
                                                }
                                            }
                                            c0n2.Bih(i, i2, AnonymousClass000.A00(46), i2);
                                            c0n2.Bil(i, i2, (short) 112, c0n2.currentMonotonicTimestampNanos(), timeUnit);
                                        }

                                        private final void A03(C064105z c064105z, long j) {
                                            BTN btn;
                                            int i = c064105z.A07;
                                            C0N2 c0n2 = this.A04;
                                            int iSampleRateForMarker = c0n2 != null ? c0n2.sampleRateForMarker(i) : 0;
                                            Random random2 = this.A01;
                                            if (C1KN.A00(random2, iSampleRateForMarker) == 1) {
                                                btn = new BTN(22, c064105z, C1KN.A00(random2, this.A00) == 1);
                                            } else {
                                                btn = new BTN(22, (Object) null, false);
                                            }
                                            this.A03.put(Long.valueOf(j), btn);
                                            A01(btn, "on_start");
                                        }

                                        private final void A04(C064105z c064105z, String str, int i) {
                                            String strA0a = AbstractC10760Rg.A0a("markerAnnotate(key:", str, ')');
                                            C0N2 c0n2 = this.A04;
                                            c064105z.A03(strA0a, c0n2 != null ? c0n2.currentMonotonicTimestampNanos() : 0L);
                                            if (str == null) {
                                                str = StrictModeDI.empty;
                                            }
                                            c064105z.A02(str, i);
                                        }

                                        private final void A05(C064105z c064105z, String str, String str2) {
                                            String strA0a = AbstractC10760Rg.A0a("markerAnnotate(key:", str, ')');
                                            C0N2 c0n2 = this.A04;
                                            c064105z.A03(strA0a, c0n2 != null ? c0n2.currentMonotonicTimestampNanos() : 0L);
                                            if (str == null) {
                                                str = StrictModeDI.empty;
                                            }
                                            if (str2 == null) {
                                                str2 = StrictModeDI.empty;
                                            }
                                            c064105z.A04(str, str2);
                                        }

                                        private final void A06(String str, String str2, int i, int i2, short s) {
                                            C0N2 c0n2 = this.A04;
                                            if (c0n2 != null) {
                                                EventBuilder actionId = c0n2.markEventBuilder(i, "qpl_error_detector").setActionId(s);
                                                if (str != null) {
                                                    actionId.annotate(str, str2);
                                                }
                                                actionId.annotate(AnonymousClass000.A00(46), i2);
                                                actionId.report();
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void Cn7(int i, int i2, String str, int i3) {
                                            boolean z2;
                                            BTN btn;
                                            C064105z c064105z;
                                            String str2 = str;
                                            long jA00 = A00(i, i2);
                                            ConcurrentHashMap concurrentHashMap = this.A02;
                                            Long lValueOf = Long.valueOf(jA00);
                                            if (concurrentHashMap.containsKey(lValueOf)) {
                                                return;
                                            }
                                            ConcurrentHashMap concurrentHashMap2 = this.A03;
                                            synchronized (concurrentHashMap2) {
                                                if (concurrentHashMap2.containsKey(lValueOf)) {
                                                    z2 = false;
                                                } else {
                                                    C064105z c064105z2 = new C064105z(i, i2, -1);
                                                    A04(c064105z2, str2, i3);
                                                    c064105z2.A04("qpl_start_reason", AbstractC10760Rg.A0H(i3, "markerAnnotate key:", str2, " value:"));
                                                    A03(c064105z2, jA00);
                                                    z2 = true;
                                                }
                                            }
                                            if (!z2 && (btn = (BTN) concurrentHashMap2.get(lValueOf)) != null && (c064105z = (C064105z) btn.A00) != null) {
                                                synchronized (c064105z) {
                                                    A04(c064105z, str2, i3);
                                                    A01(btn, AbstractC10760Rg.A0Z("on_marker_annotate_", str2));
                                                }
                                            }
                                            if (str == null) {
                                                str2 = StrictModeDI.empty;
                                            }
                                            A06("qpl_debug_info", str2, i, i2, (short) 10087);
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void Cn8(int i, int i2, String str, String str2) {
                                            boolean z2;
                                            BTN btn;
                                            C064105z c064105z;
                                            String str3 = str;
                                            long jA00 = A00(i, i2);
                                            ConcurrentHashMap concurrentHashMap = this.A02;
                                            Long lValueOf = Long.valueOf(jA00);
                                            if (concurrentHashMap.containsKey(lValueOf)) {
                                                return;
                                            }
                                            ConcurrentHashMap concurrentHashMap2 = this.A03;
                                            synchronized (concurrentHashMap2) {
                                                if (concurrentHashMap2.containsKey(lValueOf)) {
                                                    z2 = false;
                                                } else {
                                                    C064105z c064105z2 = new C064105z(i, i2, -1);
                                                    A05(c064105z2, str3, str2);
                                                    c064105z2.A04("qpl_start_reason", AbstractC10760Rg.A0x("markerAnnotate key:", str3, " value:", str2));
                                                    A03(c064105z2, jA00);
                                                    z2 = true;
                                                }
                                            }
                                            if (!z2 && (btn = (BTN) concurrentHashMap2.get(lValueOf)) != null && (c064105z = (C064105z) btn.A00) != null) {
                                                synchronized (c064105z) {
                                                    A05(c064105z, str3, str2);
                                                    A01(btn, AbstractC10760Rg.A0Z("on_marker_annotate_", str3));
                                                }
                                            }
                                            if (str == null) {
                                                str3 = StrictModeDI.empty;
                                            }
                                            A06("qpl_debug_info", str3, i, i2, (short) 10087);
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void Cn9(int i, int i2) {
                                            long jA00 = A00(i, i2);
                                            ConcurrentHashMap concurrentHashMap = this.A02;
                                            Long lValueOf = Long.valueOf(jA00);
                                            concurrentHashMap.remove(lValueOf);
                                            this.A03.remove(lValueOf);
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnA(int i, int i2) {
                                            long jA00 = A00(i, i2);
                                            ConcurrentHashMap concurrentHashMap = this.A02;
                                            Long lValueOf = Long.valueOf(jA00);
                                            if (concurrentHashMap.remove(lValueOf) == null) {
                                                BTN btn = (BTN) this.A03.remove(lValueOf);
                                                if (btn == null) {
                                                    C0N2 c0n2 = this.A04;
                                                    int iSampleRateForMarker = c0n2 != null ? c0n2.sampleRateForMarker(i) : 0;
                                                    Random random2 = this.A01;
                                                    if (C1KN.A00(random2, iSampleRateForMarker) != 1) {
                                                        return;
                                                    } else {
                                                        btn = new BTN(22, new C064105z(i, i2, -1), C1KN.A00(random2, this.A00) == 1);
                                                    }
                                                }
                                                C064105z c064105z = (C064105z) btn.A00;
                                                if (c064105z != null) {
                                                    c064105z.A04("qpl_end_reason", "markerEnd");
                                                }
                                                A01(btn, "on_end");
                                                A02(c064105z);
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnB(int i, int i2, String str, long j) {
                                            boolean z2;
                                            BTN btn;
                                            C064105z c064105z;
                                            long jA00 = A00(i, i2);
                                            ConcurrentHashMap concurrentHashMap = this.A02;
                                            Long lValueOf = Long.valueOf(jA00);
                                            if (concurrentHashMap.containsKey(lValueOf)) {
                                                return;
                                            }
                                            C0N2 c0n2 = this.A04;
                                            long jCurrentMonotonicTimestampNanos = c0n2 != null ? c0n2.currentMonotonicTimestampNanos() : 0L;
                                            ConcurrentHashMap concurrentHashMap2 = this.A03;
                                            synchronized (concurrentHashMap2) {
                                                if (concurrentHashMap2.containsKey(lValueOf)) {
                                                    z2 = false;
                                                } else {
                                                    C064105z c064105z2 = new C064105z(i, i2, -1);
                                                    c064105z2.A04("qpl_start_reason", AbstractC10760Rg.A0Z("markerPoint point:", str));
                                                    c064105z2.A03(str == null ? StrictModeDI.empty : str, jCurrentMonotonicTimestampNanos);
                                                    A03(c064105z2, jA00);
                                                    z2 = true;
                                                }
                                            }
                                            if (!z2 && (btn = (BTN) concurrentHashMap2.get(lValueOf)) != null && (c064105z = (C064105z) btn.A00) != null) {
                                                synchronized (c064105z) {
                                                    c064105z.A03(str == null ? StrictModeDI.empty : str, jCurrentMonotonicTimestampNanos);
                                                    A01(btn, AbstractC10760Rg.A0Z("on_marker_point_", str));
                                                }
                                            }
                                            A06("qpl_debug_info", str, i, i2, (short) 10088);
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnC(int i, int i2, boolean z2) {
                                            long jA00 = A00(i, i2);
                                            ConcurrentHashMap concurrentHashMap = this.A02;
                                            Long lValueOf = Long.valueOf(jA00);
                                            if (concurrentHashMap.containsKey(lValueOf)) {
                                                A06(null, null, i, i2, (short) 10086);
                                                return;
                                            }
                                            concurrentHashMap.put(lValueOf, Boolean.valueOf(z2));
                                            BTN btn = (BTN) this.A03.remove(lValueOf);
                                            if (btn != null) {
                                                C064105z c064105z = (C064105z) btn.A00;
                                                if (c064105z != null) {
                                                    c064105z.A04("qpl_end_reason", "markerStart");
                                                }
                                                A01(btn, "on_end");
                                                A02(c064105z);
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnD() {
                                            Iterator itA10;
                                            Iterator itA102 = AnonymousClass001.A10(this.A02);
                                            while (itA102.hasNext()) {
                                                if (AnonymousClass001.A1U(((Map.Entry) C18N.A0o(itA102)).getValue())) {
                                                    itA102.remove();
                                                }
                                            }
                                            ConcurrentHashMap concurrentHashMap = this.A03;
                                            synchronized (concurrentHashMap) {
                                                itA10 = AnonymousClass001.A10(concurrentHashMap);
                                                concurrentHashMap.clear();
                                            }
                                            while (itA10.hasNext()) {
                                                C064105z c064105z = (C064105z) ((BTN) C18P.A0g(itA10)).A00;
                                                if (c064105z != null) {
                                                    c064105z.A04("qpl_end_reason", "markerEndAll");
                                                }
                                                A02(c064105z);
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnE(int i, int i2, boolean z2) {
                                            C064105z c064105z;
                                            long jA00 = A00(i, i2);
                                            ConcurrentHashMap concurrentHashMap = this.A02;
                                            Long lValueOf = Long.valueOf(jA00);
                                            if (concurrentHashMap.containsKey(lValueOf)) {
                                                concurrentHashMap.put(lValueOf, Boolean.valueOf(z2));
                                                return;
                                            }
                                            ConcurrentHashMap concurrentHashMap2 = this.A03;
                                            synchronized (concurrentHashMap2) {
                                                if (!concurrentHashMap2.containsKey(lValueOf)) {
                                                    C064105z c064105z2 = new C064105z(i, i2, -1);
                                                    c064105z2.A04("qpl_start_reason", "updateMarkerRetainPolicy");
                                                    A03(c064105z2, jA00);
                                                }
                                            }
                                            BTN btn = (BTN) concurrentHashMap2.get(lValueOf);
                                            if (btn == null || (c064105z = (C064105z) btn.A00) == null) {
                                                return;
                                            }
                                            synchronized (c064105z) {
                                                C0N2 c0n2 = this.A04;
                                                c064105z.A03("UpdateMarkerRetainPolicy", c0n2 != null ? c0n2.currentMonotonicTimestampNanos() : 0L);
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void D3k(C0N2 c0n2) {
                                            C24750yX.A0G(c0n2, 0);
                                            this.A04 = c0n2;
                                        }
                                    };
                                }
                                if (set2 != null) {
                                    arrayList.addAll(set2);
                                }
                                if (arrayList.isEmpty()) {
                                    return arrayList.size() == 1 ? arrayList.get(0) : new InterfaceC09760Mm((InterfaceC09760Mm[]) arrayList.toArray(new InterfaceC09760Mm[0])) { // from class: X.06J
                                        public final InterfaceC09760Mm[] A00;

                                        @Override // p000X.InterfaceC09760Mm
                                        public void Cn7(int i, int i2, String str, int i3) {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.Cn7(i, i2, str, i3);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void Cn8(int i, int i2, String str, String str2) {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.Cn8(i, i2, str, str2);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void Cn9(int i, int i2) {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.Cn9(i, i2);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnA(int i, int i2) {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.CnA(i, i2);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnB(int i, int i2, String str, long j) {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.CnB(i, i2, str, j);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnC(int i, int i2, boolean z2) {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.CnC(i, i2, z2);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnD() {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.CnD();
                                                    }
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void CnE(int i, int i2, boolean z2) {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.CnE(i, i2, z2);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC09760Mm
                                        public void D3k(C0N2 c0n2) {
                                            InterfaceC09760Mm[] interfaceC09760MmArr = this.A00;
                                            if (interfaceC09760MmArr != null) {
                                                for (InterfaceC09760Mm interfaceC09760Mm : interfaceC09760MmArr) {
                                                    if (interfaceC09760Mm != null) {
                                                        interfaceC09760Mm.D3k(c0n2);
                                                    }
                                                }
                                            }
                                        }

                                        {
                                            this.A00 = interfaceC09760MmArr;
                                        }
                                    };
                                }
                                return null;
                            }
                            objA01 = C272118f.A01(16514);
                            arrayList.add(objA01);
                            if (set2 != null) {
                            }
                            if (arrayList.isEmpty()) {
                            }
                        }
                    };
                    C62752sj c62752sj4 = new C62752sj(12);
                    C62752sj c62752sj5 = new C62752sj(13);
                    C28761Gd c28761Gd = (C28761Gd) C272118f.A01(16511);
                    C271918d c271918d3 = quickPerformanceLoggerGKs.useEarlyConfiguration() ? new C271918d((InterfaceC76673fl) null, 16977) : null;
                    C62752sj c62752sj6 = new C62752sj(6);
                    boolean zUseEnhancedInit = quickPerformanceLoggerGKs.useEnhancedInit();
                    final InterfaceC872944g c28781Gf = new C28781Gf(awakeTimeSinceBootClock, interfaceC17960lNA0P, quickPerformanceLoggerGKs, c1ft, c62752sj, c271918d3, c271918d2, c271818cA002, c271818cA00, c271818cA005, c62752sj4, c62752sj5, c62752sj2, c271918d, c62752sj3, c271818cA004, c271818cA006, c271818cA003, interfaceC12750aj, c62752sj6);
                    if (quickPerformanceLoggerGKs.useSelectedMarkersHoldout()) {
                        final int[] holdoutAllowedMarkerIds = quickPerformanceLoggerGKs.getHoldoutAllowedMarkerIds();
                        c28781Gf = new InterfaceC872944g(c28781Gf, holdoutAllowedMarkerIds) { // from class: X.3TH
                            public final int[] A00;
                            public final InterfaceC872944g A01;

                            {
                                C24750yX.A0G(holdoutAllowedMarkerIds, 2);
                                this.A01 = c28781Gf;
                                this.A00 = holdoutAllowedMarkerIds;
                            }

                            public static boolean A00(C3TH c3th, int i) {
                                return AbstractC061004r.A0J(c3th.A00, i);
                            }

                            @Override // p000X.C0N2
                            public void Bih(int i, int i2, String str, int i3) {
                                C24750yX.A0G(str, 2);
                                if (A00(this, i)) {
                                    this.A01.Bih(i, i2, str, i3);
                                }
                            }

                            @Override // p000X.C0N2
                            public void Bii(int i, int i2, String str, String str2) {
                                C24750yX.A0J(str, str2);
                                if (A00(this, i)) {
                                    this.A01.Bii(i, i2, str, str2);
                                }
                            }

                            @Override // p000X.C0N2
                            public void Bil(int i, int i2, short s, long j, TimeUnit timeUnit) {
                                C24750yX.A0G(timeUnit, 4);
                                if (A00(this, i)) {
                                    this.A01.Bil(i, i2, s, j, timeUnit);
                                }
                            }

                            @Override // p000X.C0N2
                            public void Biq(int i, int i2, String str, long j) {
                                C24750yX.A0G(str, 2);
                                if (A00(this, i)) {
                                    this.A01.Biq(i, i2, str, j);
                                }
                            }

                            @Override // p000X.C0N2
                            public void Bis(int i, int i2, long j, TimeUnit timeUnit, int i3) {
                                C24750yX.A0G(timeUnit, 3);
                                if (A00(this, i)) {
                                    this.A01.Bis(i, i2, j, timeUnit, i3);
                                }
                            }

                            @Override // p000X.C47F
                            public void DFn() {
                                this.A01.DFn();
                            }

                            @Override // p000X.C47F
                            public void DFo() {
                                this.A01.DFo();
                            }

                            @Override // p000X.C47F
                            public void DFp() {
                                this.A01.DFp();
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public long currentMonotonicTimestamp() {
                                return this.A01.currentMonotonicTimestamp();
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public long currentMonotonicTimestampNanos() {
                                return this.A01.currentMonotonicTimestampNanos();
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void dropAllInstancesOfMarker(int i) {
                                if (A00(this, i)) {
                                    this.A01.dropAllInstancesOfMarker(i);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void endAllInstancesOfMarker(int i, short s) {
                                if (A00(this, i)) {
                                    this.A01.endAllInstancesOfMarker(i, s);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void endAllMarkers(short s, boolean z) {
                                this.A01.endAllMarkers(s, z);
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public boolean isMarkerOn(int i) {
                                if (A00(this, i)) {
                                    return this.A01.isMarkerOn(i);
                                }
                                return false;
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markEvent(int i, String str, int i2) {
                                if (A00(this, i)) {
                                    this.A01.markEvent(i, str, i2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public EventBuilder markEventBuilder(int i, String str) {
                                EventBuilder eventBuilderMarkEventBuilder = A00(this, i) ? this.A01.markEventBuilder(i, str) : C0MX.A00;
                                C24750yX.A0F(eventBuilderMarkEventBuilder);
                                return eventBuilderMarkEventBuilder;
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            @Deprecated(message = "Deprecated in parent interface")
                            public void markJoinRequestForE2E(int i, int i2, String str, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markJoinRequestForE2E(i, i2, str, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            @Deprecated(message = "Deprecated in parent interface")
                            public void markJoinResponseForE2E(int i, int i2, String str, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markJoinResponseForE2E(i, i2, str, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotateCrucialForUserFlow(int i, int i2, String str, int i3) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotateCrucialForUserFlow(i, i2, str, i3);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerDrop(int i) {
                                if (A00(this, i)) {
                                    this.A01.markerDrop(i);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerDropForUserFlow(int i, int i2) {
                                if (A00(this, i)) {
                                    this.A01.markerDropForUserFlow(i, i2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerEnd(int i, short s, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerEnd(i, s, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerEndAtPoint(int i, int i2, short s, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerEndAtPoint(i, i2, s, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerEndAtPointForUserFlow(int i, int i2, short s, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerEndAtPointForUserFlow(i, i2, s, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerEndForUserFlow(int i, String str, int i2, short s) {
                                if (A00(this, i)) {
                                    this.A01.markerEndForUserFlow(i, str, i2, s);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerGenerate(int i, short s, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerGenerate(i, s, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerGenerateWithAnnotations(int i, short s, long j, TimeUnit timeUnit, Map map) {
                                if (A00(this, i)) {
                                    this.A01.markerGenerateWithAnnotations(i, s, j, timeUnit, map);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerLinkPivot(int i, int i2, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerLinkPivot(i, i2, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            @Deprecated(message = "Deprecated in parent interface")
                            public void markerStartForE2E(int i, int i2, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerStartForE2E(i, i2, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerStartForLegacy(int i, long j, TimeUnit timeUnit, InterfaceC14350dS interfaceC14350dS) {
                                if (A00(this, i)) {
                                    this.A01.markerStartForLegacy(i, j, timeUnit, interfaceC14350dS);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStartForUserFlow(int i, int i2, boolean z, long j) {
                                if (A00(this, i)) {
                                    this.A01.markerStartForUserFlow(i, i2, z, j);
                                }
                            }

                            @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStartWithCancelPolicy(int i, boolean z) {
                                if (A00(this, i)) {
                                    this.A01.markerStartWithCancelPolicy(i, z);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            @Deprecated(message = "Deprecated in parent interface")
                            public void markerTag(int i, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerTag(i, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public int sampleRateForMarker(int i) {
                                if (A00(this, i)) {
                                    return this.A01.sampleRateForMarker(i);
                                }
                                return 0;
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void updateListenerMarkers() {
                                this.A01.updateListenerMarkers();
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public MarkerEditor withMarker(int i) {
                                if (!A00(this, i)) {
                                    return new C06x();
                                }
                                MarkerEditor markerEditorWithMarker = this.A01.withMarker(i);
                                C24750yX.A0F(markerEditorWithMarker);
                                return markerEditorWithMarker;
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, int i2, String str, String str2, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, i2, str, str2, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStart(int i, int i2, String str, String str2, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, i2, str, str2, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, int i2, String str, String str2, long j, TimeUnit timeUnit, int i3) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, i2, str, str2, j, timeUnit, i3);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerPoint(int i, int i2, int i3, String str, C06S c06s, long j, TimeUnit timeUnit, int i4) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, i2, i3, str, c06s, j, timeUnit, i4);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, double d) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, d);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, long j) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, j);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStart(int i, int i2, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, i2, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, String str, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, str, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStart(int i, int i2) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, i2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerStart(int i, boolean z) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, z);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, int i3) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, i3);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, String str2) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, str2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, boolean z) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, z);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, double[] dArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, dArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, int[] iArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, iArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, long[] jArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, jArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, String[] strArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, strArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, int i2, String str, boolean[] zArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, i2, str, zArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, double d) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, d);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, long j) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, j);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, int i2, String str, String str2) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, i2, str, str2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStart(int i, int i2, String str, String str2) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, i2, str, str2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStart(int i) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, int i2) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, i2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, String str2) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, str2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, boolean z) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, z);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, double[] dArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, dArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, int[] iArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, iArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, long[] jArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, jArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, String[] strArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, strArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotate(int i, String str, boolean[] zArr) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotate(i, str, zArr);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, int i2, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, i2, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, String str, String str2) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, str, str2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerStart(int i, int i2, boolean z) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, i2, z);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStart(int i, String str, String str2) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, str, str2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStart(int i, int i2, long j, TimeUnit timeUnit, int i3) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, i2, j, timeUnit, i3);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, String str, String str2, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, str, str2, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStart(int i, String str, String str2, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerStart(i, str, str2, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerPoint(int i, int i2, String str, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerPoint(i, i2, str, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public boolean isMarkerOn(int i, int i2) {
                                if (A00(this, i)) {
                                    return this.A01.isMarkerOn(i, i2);
                                }
                                return false;
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public EventBuilder markEventBuilder(int i, int i2, String str) {
                                EventBuilder eventBuilderMarkEventBuilder;
                                if (A00(this, i)) {
                                    eventBuilderMarkEventBuilder = this.A01.markEventBuilder(i, i2, str);
                                } else {
                                    eventBuilderMarkEventBuilder = C0MX.A00;
                                }
                                C24750yX.A0F(eventBuilderMarkEventBuilder);
                                return eventBuilderMarkEventBuilder;
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerAnnotateCrucialForUserFlow(int i, int i2, String str, String str2) {
                                if (A00(this, i)) {
                                    this.A01.markerAnnotateCrucialForUserFlow(i, i2, str, str2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerDrop(int i, int i2) {
                                if (A00(this, i)) {
                                    this.A01.markerDrop(i, i2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerEnd(int i, short s) {
                                if (A00(this, i)) {
                                    this.A01.markerEnd(i, s);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerEndAtPoint(int i, short s, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerEndAtPoint(i, s, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerEndForUserFlow(int i, int i2, short s) {
                                if (A00(this, i)) {
                                    this.A01.markerEndForUserFlow(i, i2, s);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            @Deprecated(message = "Deprecated in parent interface")
                            public void markerStartForE2E(int i, int i2, String str, boolean z, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerStartForE2E(i, i2, str, z, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerStartForLegacy(int i, int i2, long j, TimeUnit timeUnit, InterfaceC14350dS interfaceC14350dS) {
                                if (A00(this, i)) {
                                    this.A01.markerStartForLegacy(i, i2, j, timeUnit, interfaceC14350dS);
                                }
                            }

                            @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStartForUserFlow(int i, int i2, String str, boolean z, long j, long j2, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerStartForUserFlow(i, i2, str, z, j, j2, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStartWithCancelPolicy(int i, boolean z, int i2) {
                                if (A00(this, i)) {
                                    this.A01.markerStartWithCancelPolicy(i, z, i2);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            @Deprecated(message = "Deprecated in parent interface")
                            public void markerTag(int i, int i2, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerTag(i, i2, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public MarkerEditor withMarker(int i, int i2) {
                                if (A00(this, i)) {
                                    MarkerEditor markerEditorWithMarker = this.A01.withMarker(i, i2);
                                    C24750yX.A0F(markerEditorWithMarker);
                                    return markerEditorWithMarker;
                                }
                                return new C06x();
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public boolean isMarkerOn(int i, boolean z) {
                                if (A00(this, i)) {
                                    return this.A01.isMarkerOn(i, z);
                                }
                                return false;
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerEnd(int i, int i2, short s) {
                                if (A00(this, i)) {
                                    this.A01.markerEnd(i, i2, s);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerEndForUserFlow(int i, String str, int i2, short s, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerEndForUserFlow(i, str, i2, s, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStartForUserFlow(int i, int i2, boolean z, long j, long j2, TimeUnit timeUnit) {
                                C24750yX.A0G(timeUnit, 5);
                                if (A00(this, i)) {
                                    this.A01.markerStartForUserFlow(i, i2, j2, timeUnit, z);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger
                            public void markerStartWithCancelPolicy(int i, boolean z, int i2, long j, TimeUnit timeUnit, String str) {
                                if (A00(this, i)) {
                                    this.A01.markerStartWithCancelPolicy(i, z, i2, j, timeUnit, str);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public boolean isMarkerOn(int i, int i2, boolean z) {
                                if (A00(this, i)) {
                                    return this.A01.isMarkerOn(i, i2, z);
                                }
                                return false;
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerEnd(int i, int i2, short s, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerEnd(i, i2, s, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStartForUserFlow(int i, int i2, String str, boolean z, long j) {
                                if (A00(this, i)) {
                                    this.A01.markerStartForUserFlow(i, i2, str, z, j);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStartWithCancelPolicy(int i, boolean z, int i2, long j, TimeUnit timeUnit) {
                                if (A00(this, i)) {
                                    this.A01.markerStartWithCancelPolicy(i, z, i2, j, timeUnit);
                                }
                            }

                            @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                            public void markerStartForUserFlow(int i, int i2, long j, TimeUnit timeUnit, boolean z) {
                                if (A00(this, i)) {
                                    this.A01.markerStartForUserFlow(i, i2, j, timeUnit, z);
                                }
                            }
                        };
                    }
                    C04f c04fA00 = C04f.A00();
                    C271918d c271918d4 = new C271918d((InterfaceC76673fl) null, 66224);
                    C271818c c271818cA008 = C271818c.A00(66120);
                    C271818c c271818cA009 = C271818c.A00(147528);
                    C271818c c271818cA0010 = C271818c.A00(16506);
                    C62752sj c62752sj7 = new C62752sj(7);
                    c28761Gd.A00 = c28781Gf;
                    c28761Gd.A01 = quickPerformanceLoggerGKs;
                    c28761Gd.A02 = c04fA00;
                    c28761Gd.A08 = c271818cA004;
                    c28761Gd.A05 = c271818cA007;
                    c28761Gd.A04 = c271818cA00;
                    c28761Gd.A0A = c271918d4;
                    c28761Gd.A0B = c271818cA008;
                    c28761Gd.A03 = c271818cA009;
                    c28761Gd.A06 = c271818cA0010;
                    c28761Gd.A07 = c62752sj7;
                    c28761Gd.A09 = c271918d2;
                    if (zUseEnhancedInit) {
                        c28761Gd.A01();
                    } else {
                        c28761Gd.A01();
                        c28761Gd.A03();
                        c28761Gd.A02();
                    }
                    C18960nH.A0F("QuickPerformanceLoggerModule", "Providing QPL... end");
                    if (!quickPerformanceLoggerGKs.useSelectedMarkersHoldout()) {
                        return c28781Gf;
                    }
                    final int[] holdoutAllowedMarkerIds2 = quickPerformanceLoggerGKs.getHoldoutAllowedMarkerIds();
                    return new InterfaceC872944g(c28781Gf, holdoutAllowedMarkerIds2) { // from class: X.3TH
                        public final int[] A00;
                        public final InterfaceC872944g A01;

                        {
                            C24750yX.A0G(holdoutAllowedMarkerIds2, 2);
                            this.A01 = c28781Gf;
                            this.A00 = holdoutAllowedMarkerIds2;
                        }

                        public static boolean A00(C3TH c3th, int i) {
                            return AbstractC061004r.A0J(c3th.A00, i);
                        }

                        @Override // p000X.C0N2
                        public void Bih(int i, int i2, String str, int i3) {
                            C24750yX.A0G(str, 2);
                            if (A00(this, i)) {
                                this.A01.Bih(i, i2, str, i3);
                            }
                        }

                        @Override // p000X.C0N2
                        public void Bii(int i, int i2, String str, String str2) {
                            C24750yX.A0J(str, str2);
                            if (A00(this, i)) {
                                this.A01.Bii(i, i2, str, str2);
                            }
                        }

                        @Override // p000X.C0N2
                        public void Bil(int i, int i2, short s, long j, TimeUnit timeUnit) {
                            C24750yX.A0G(timeUnit, 4);
                            if (A00(this, i)) {
                                this.A01.Bil(i, i2, s, j, timeUnit);
                            }
                        }

                        @Override // p000X.C0N2
                        public void Biq(int i, int i2, String str, long j) {
                            C24750yX.A0G(str, 2);
                            if (A00(this, i)) {
                                this.A01.Biq(i, i2, str, j);
                            }
                        }

                        @Override // p000X.C0N2
                        public void Bis(int i, int i2, long j, TimeUnit timeUnit, int i3) {
                            C24750yX.A0G(timeUnit, 3);
                            if (A00(this, i)) {
                                this.A01.Bis(i, i2, j, timeUnit, i3);
                            }
                        }

                        @Override // p000X.C47F
                        public void DFn() {
                            this.A01.DFn();
                        }

                        @Override // p000X.C47F
                        public void DFo() {
                            this.A01.DFo();
                        }

                        @Override // p000X.C47F
                        public void DFp() {
                            this.A01.DFp();
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public long currentMonotonicTimestamp() {
                            return this.A01.currentMonotonicTimestamp();
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public long currentMonotonicTimestampNanos() {
                            return this.A01.currentMonotonicTimestampNanos();
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void dropAllInstancesOfMarker(int i) {
                            if (A00(this, i)) {
                                this.A01.dropAllInstancesOfMarker(i);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void endAllInstancesOfMarker(int i, short s) {
                            if (A00(this, i)) {
                                this.A01.endAllInstancesOfMarker(i, s);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void endAllMarkers(short s, boolean z) {
                            this.A01.endAllMarkers(s, z);
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public boolean isMarkerOn(int i) {
                            if (A00(this, i)) {
                                return this.A01.isMarkerOn(i);
                            }
                            return false;
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markEvent(int i, String str, int i2) {
                            if (A00(this, i)) {
                                this.A01.markEvent(i, str, i2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public EventBuilder markEventBuilder(int i, String str) {
                            EventBuilder eventBuilderMarkEventBuilder = A00(this, i) ? this.A01.markEventBuilder(i, str) : C0MX.A00;
                            C24750yX.A0F(eventBuilderMarkEventBuilder);
                            return eventBuilderMarkEventBuilder;
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        @Deprecated(message = "Deprecated in parent interface")
                        public void markJoinRequestForE2E(int i, int i2, String str, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markJoinRequestForE2E(i, i2, str, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        @Deprecated(message = "Deprecated in parent interface")
                        public void markJoinResponseForE2E(int i, int i2, String str, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markJoinResponseForE2E(i, i2, str, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotateCrucialForUserFlow(int i, int i2, String str, int i3) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotateCrucialForUserFlow(i, i2, str, i3);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerDrop(int i) {
                            if (A00(this, i)) {
                                this.A01.markerDrop(i);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerDropForUserFlow(int i, int i2) {
                            if (A00(this, i)) {
                                this.A01.markerDropForUserFlow(i, i2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerEnd(int i, short s, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerEnd(i, s, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerEndAtPoint(int i, int i2, short s, String str) {
                            if (A00(this, i)) {
                                this.A01.markerEndAtPoint(i, i2, s, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerEndAtPointForUserFlow(int i, int i2, short s, String str) {
                            if (A00(this, i)) {
                                this.A01.markerEndAtPointForUserFlow(i, i2, s, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerEndForUserFlow(int i, String str, int i2, short s) {
                            if (A00(this, i)) {
                                this.A01.markerEndForUserFlow(i, str, i2, s);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerGenerate(int i, short s, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerGenerate(i, s, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerGenerateWithAnnotations(int i, short s, long j, TimeUnit timeUnit, Map map) {
                            if (A00(this, i)) {
                                this.A01.markerGenerateWithAnnotations(i, s, j, timeUnit, map);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerLinkPivot(int i, int i2, String str) {
                            if (A00(this, i)) {
                                this.A01.markerLinkPivot(i, i2, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        @Deprecated(message = "Deprecated in parent interface")
                        public void markerStartForE2E(int i, int i2, String str) {
                            if (A00(this, i)) {
                                this.A01.markerStartForE2E(i, i2, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerStartForLegacy(int i, long j, TimeUnit timeUnit, InterfaceC14350dS interfaceC14350dS) {
                            if (A00(this, i)) {
                                this.A01.markerStartForLegacy(i, j, timeUnit, interfaceC14350dS);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStartForUserFlow(int i, int i2, boolean z, long j) {
                            if (A00(this, i)) {
                                this.A01.markerStartForUserFlow(i, i2, z, j);
                            }
                        }

                        @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStartWithCancelPolicy(int i, boolean z) {
                            if (A00(this, i)) {
                                this.A01.markerStartWithCancelPolicy(i, z);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        @Deprecated(message = "Deprecated in parent interface")
                        public void markerTag(int i, String str) {
                            if (A00(this, i)) {
                                this.A01.markerTag(i, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public int sampleRateForMarker(int i) {
                            if (A00(this, i)) {
                                return this.A01.sampleRateForMarker(i);
                            }
                            return 0;
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void updateListenerMarkers() {
                            this.A01.updateListenerMarkers();
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public MarkerEditor withMarker(int i) {
                            if (!A00(this, i)) {
                                return new C06x();
                            }
                            MarkerEditor markerEditorWithMarker = this.A01.withMarker(i);
                            C24750yX.A0F(markerEditorWithMarker);
                            return markerEditorWithMarker;
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, int i2, String str, String str2, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, i2, str, str2, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStart(int i, int i2, String str, String str2, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, i2, str, str2, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, int i2, String str, String str2, long j, TimeUnit timeUnit, int i3) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, i2, str, str2, j, timeUnit, i3);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerPoint(int i, int i2, int i3, String str, C06S c06s, long j, TimeUnit timeUnit, int i4) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, i2, i3, str, c06s, j, timeUnit, i4);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, double d) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, d);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, long j) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, j);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStart(int i, int i2, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, i2, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, String str, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, str, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, String str) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStart(int i, int i2) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, i2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerStart(int i, boolean z) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, z);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, int i3) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, i3);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, String str2) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, str2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, boolean z) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, z);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, double[] dArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, dArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, int[] iArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, iArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, long[] jArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, jArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, String[] strArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, strArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, int i2, String str, boolean[] zArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, i2, str, zArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, double d) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, d);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, long j) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, j);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, int i2, String str, String str2) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, i2, str, str2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStart(int i, int i2, String str, String str2) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, i2, str, str2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStart(int i) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, int i2) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, i2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, String str2) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, str2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, boolean z) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, z);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, double[] dArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, dArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, int[] iArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, iArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, long[] jArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, jArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, String[] strArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, strArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotate(int i, String str, boolean[] zArr) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotate(i, str, zArr);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, int i2, String str) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, i2, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, String str, String str2) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, str, str2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerStart(int i, int i2, boolean z) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, i2, z);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStart(int i, String str, String str2) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, str, str2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStart(int i, int i2, long j, TimeUnit timeUnit, int i3) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, i2, j, timeUnit, i3);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, String str, String str2, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, str, str2, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStart(int i, String str, String str2, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerStart(i, str, str2, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerPoint(int i, int i2, String str, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerPoint(i, i2, str, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public boolean isMarkerOn(int i, int i2) {
                            if (A00(this, i)) {
                                return this.A01.isMarkerOn(i, i2);
                            }
                            return false;
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public EventBuilder markEventBuilder(int i, int i2, String str) {
                            EventBuilder eventBuilderMarkEventBuilder;
                            if (A00(this, i)) {
                                eventBuilderMarkEventBuilder = this.A01.markEventBuilder(i, i2, str);
                            } else {
                                eventBuilderMarkEventBuilder = C0MX.A00;
                            }
                            C24750yX.A0F(eventBuilderMarkEventBuilder);
                            return eventBuilderMarkEventBuilder;
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerAnnotateCrucialForUserFlow(int i, int i2, String str, String str2) {
                            if (A00(this, i)) {
                                this.A01.markerAnnotateCrucialForUserFlow(i, i2, str, str2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerDrop(int i, int i2) {
                            if (A00(this, i)) {
                                this.A01.markerDrop(i, i2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerEnd(int i, short s) {
                            if (A00(this, i)) {
                                this.A01.markerEnd(i, s);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerEndAtPoint(int i, short s, String str) {
                            if (A00(this, i)) {
                                this.A01.markerEndAtPoint(i, s, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerEndForUserFlow(int i, int i2, short s) {
                            if (A00(this, i)) {
                                this.A01.markerEndForUserFlow(i, i2, s);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        @Deprecated(message = "Deprecated in parent interface")
                        public void markerStartForE2E(int i, int i2, String str, boolean z, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerStartForE2E(i, i2, str, z, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerStartForLegacy(int i, int i2, long j, TimeUnit timeUnit, InterfaceC14350dS interfaceC14350dS) {
                            if (A00(this, i)) {
                                this.A01.markerStartForLegacy(i, i2, j, timeUnit, interfaceC14350dS);
                            }
                        }

                        @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStartForUserFlow(int i, int i2, String str, boolean z, long j, long j2, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerStartForUserFlow(i, i2, str, z, j, j2, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStartWithCancelPolicy(int i, boolean z, int i2) {
                            if (A00(this, i)) {
                                this.A01.markerStartWithCancelPolicy(i, z, i2);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        @Deprecated(message = "Deprecated in parent interface")
                        public void markerTag(int i, int i2, String str) {
                            if (A00(this, i)) {
                                this.A01.markerTag(i, i2, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public MarkerEditor withMarker(int i, int i2) {
                            if (A00(this, i)) {
                                MarkerEditor markerEditorWithMarker = this.A01.withMarker(i, i2);
                                C24750yX.A0F(markerEditorWithMarker);
                                return markerEditorWithMarker;
                            }
                            return new C06x();
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public boolean isMarkerOn(int i, boolean z) {
                            if (A00(this, i)) {
                                return this.A01.isMarkerOn(i, z);
                            }
                            return false;
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerEnd(int i, int i2, short s) {
                            if (A00(this, i)) {
                                this.A01.markerEnd(i, i2, s);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerEndForUserFlow(int i, String str, int i2, short s, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerEndForUserFlow(i, str, i2, s, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStartForUserFlow(int i, int i2, boolean z, long j, long j2, TimeUnit timeUnit) {
                            C24750yX.A0G(timeUnit, 5);
                            if (A00(this, i)) {
                                this.A01.markerStartForUserFlow(i, i2, j2, timeUnit, z);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger
                        public void markerStartWithCancelPolicy(int i, boolean z, int i2, long j, TimeUnit timeUnit, String str) {
                            if (A00(this, i)) {
                                this.A01.markerStartWithCancelPolicy(i, z, i2, j, timeUnit, str);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public boolean isMarkerOn(int i, int i2, boolean z) {
                            if (A00(this, i)) {
                                return this.A01.isMarkerOn(i, i2, z);
                            }
                            return false;
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerEnd(int i, int i2, short s, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerEnd(i, i2, s, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStartForUserFlow(int i, int i2, String str, boolean z, long j) {
                            if (A00(this, i)) {
                                this.A01.markerStartForUserFlow(i, i2, str, z, j);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStartWithCancelPolicy(int i, boolean z, int i2, long j, TimeUnit timeUnit) {
                            if (A00(this, i)) {
                                this.A01.markerStartWithCancelPolicy(i, z, i2, j, timeUnit);
                            }
                        }

                        @Override // com.facebook.quicklog.QuickPerformanceLogger, com.facebook.quicklog.LightweightQuickPerformanceLogger
                        public void markerStartForUserFlow(int i, int i2, long j, TimeUnit timeUnit, boolean z) {
                            if (A00(this, i)) {
                                this.A01.markerStartForUserFlow(i, i2, j, timeUnit, z);
                            }
                        }
                    };
                } catch (Throwable th) {
                    C18960nH.A0H("QuickPerformanceLoggerModule", "Failed to provide QPL", th);
                    throw th;
                }
            default:
                return null;
        }
    }
}
