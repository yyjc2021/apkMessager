package com.facebook.memorytimeline.p020di.enabler;

import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import p000X.AbstractC19450o5;
import p000X.AbstractC19630oQ;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C04N;
import p000X.C0M4;
import p000X.C0QU;
import p000X.C114515Zu;
import p000X.C117205f3;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C19440o4;
import p000X.C19510oB;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C20190pP;
import p000X.C21630ry;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C44825L7h;
import p000X.C62112rg;
import p000X.C7L1;
import p000X.C7TG;
import p000X.C80833p0;
import p000X.C91124Nf;
import p000X.InterfaceC13200bS;
import p000X.InterfaceC17600kh;
import p000X.InterfaceC24090wu;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MemoryTimelineEnabler implements InterfaceC13200bS {
    public static MemoryTimelineEnabler A07;
    public static List A08 = AnonymousClass001.A0t();
    public final C0M4 A04 = C271818c.A00(32855);
    public final C0M4 A05 = C271818c.A00(114749);
    public final C0M4 A03 = C271818c.A00(114757);
    public final C0M4 A01 = C271918d.A00(99135);
    public final C0M4 A02 = C271818c.A00(65879);
    public final C0M4 A06 = C271818c.A00(16494);
    public final InterfaceC17600kh A00 = new InterfaceC17600kh() { // from class: X.5f2
        @Override // p000X.InterfaceC17600kh
        public void onTrim(C0ME c0me) {
            MemoryTimeline memoryTimeline;
            final C0QZ c0qz;
            int iOrdinal = c0me.ordinal();
            if (iOrdinal == 2) {
                memoryTimeline = (MemoryTimeline) this.A00.A04.get();
                c0qz = C0QZ.A03;
            } else if (iOrdinal == 0) {
                memoryTimeline = (MemoryTimeline) this.A00.A04.get();
                c0qz = C0QZ.A02;
            } else {
                if (iOrdinal != 1) {
                    return;
                }
                memoryTimeline = (MemoryTimeline) this.A00.A04.get();
                c0qz = C0QZ.A05;
            }
            final C80833p0 c80833p0 = (C80833p0) memoryTimeline;
            c80833p0.A08.post(new Runnable() { // from class: X.5rk
                public static final String __redex_internal_original_name = "MemoryTimelineImpl$2";

                @Override // java.lang.Runnable
                public void run() {
                    C80833p0 c80833p02 = c80833p0;
                    synchronized (c80833p02) {
                        if (c80833p02.A05) {
                            ArrayList arrayList = new ArrayList();
                            Set set = c80833p02.A0B;
                            synchronized (set) {
                                arrayList.addAll(set);
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC24070ws) it.next()).C3b(c0qz);
                            }
                        }
                    }
                }
            });
        }
    };

    public MemoryTimelineEnabler() {
        C21630ry c21630ry;
        C0M4 c0m4;
        MemoryTimeline memoryTimeline;
        C91124Nf c91124Nf;
        A07 = this;
        C1BN.A0G(AbstractC272018e.A05(65552));
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(this.A06);
        C0M4 c0m42 = this.A05;
        c0m42.get();
        AbstractC93764aE.A0h();
        if (C18N.A1X(C1CO.A08(), 36310456680972647L)) {
            c0m42.get();
            if (C18N.A1X(AbstractC93764aE.A0K(), 36310413737656651L)) {
                c0m42.get();
                int iA08 = C18N.A08(AbstractC93764aE.A0K(), 36591888714432751L);
                if (iA08 > 0 && new Random().nextInt(iA08) == 0) {
                    c0m4 = this.A04;
                    memoryTimeline = (MemoryTimeline) c0m4.get();
                    MemoryTimeline memoryTimeline2 = (MemoryTimeline) c0m4.get();
                    long jA00 = C19510oB.A00();
                    C19440o4 c19440o4 = C19510oB.A04 == null ? null : C19510oB.A04.A02;
                    c91124Nf = new C7L1();
                    c91124Nf.A03 = quickPerformanceLoggerA0V;
                    c91124Nf.A02 = memoryTimeline2;
                    c91124Nf.A00 = jA00;
                    c91124Nf.A01 = c19440o4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } else {
                c0m4 = this.A04;
                memoryTimeline = (MemoryTimeline) c0m4.get();
                MemoryTimeline memoryTimeline3 = (MemoryTimeline) c0m4.get();
                long jA002 = C19510oB.A00();
                C19440o4 c19440o42 = C19510oB.A04 == null ? null : C19510oB.A04.A02;
                c91124Nf = new C91124Nf();
                c91124Nf.A03 = quickPerformanceLoggerA0V;
                c91124Nf.A02 = memoryTimeline3;
                c91124Nf.A00 = jA002;
                c91124Nf.A01 = c19440o42;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            memoryTimeline.A7i(c91124Nf);
            c0m4.get();
        }
        if (((C7TG) this.A05.get()).A01()) {
            MemoryTimeline memoryTimeline4 = (MemoryTimeline) this.A04.get();
            Object obj = this.A03.get();
            C80833p0 c80833p0 = (C80833p0) memoryTimeline4;
            Set set = c80833p0.A09;
            synchronized (set) {
                set.add(obj);
            }
            C80833p0.A01(c80833p0);
        }
        C114515Zu c114515Zu = (C114515Zu) this.A03.get();
        QuickPerformanceLogger quickPerformanceLoggerA0V2 = C18N.A0V(this.A06);
        C117205f3 c117205f3 = new C117205f3();
        c117205f3.A00 = quickPerformanceLoggerA0V2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c114515Zu.A6J(c117205f3);
        C0M4 c0m43 = this.A05;
        c0m43.get();
        AbstractC93764aE.A0h();
        if (C18N.A1X(C1CO.A08(), 36310456681300330L) && (c21630ry = AbstractC19450o5.A00) != null) {
            c21630ry.A02(AbstractC19630oQ.A7f, new C44825L7h(this, 7));
        }
        c0m43.get();
        AbstractC93764aE.A0h();
        if (C18N.A1X(C1CO.A08(), 36310456681431404L)) {
            C20190pP.A00 = (MemoryTimeline) this.A04.get();
        }
        C0M4 c0m44 = this.A03;
        if (((C114515Zu) c0m44.get()).A07.A00.A01()) {
            InterfaceC24090wu interfaceC24090wu = (InterfaceC24090wu) c0m44.get();
            synchronized (C04N.class) {
                if (C04N.A03 == null) {
                    C04N.A03 = interfaceC24090wu;
                    C04N c04n = C04N.A02;
                    if (c04n != null) {
                        c04n.start();
                    }
                }
            }
        }
        this.A05.get();
        AbstractC93764aE.A0h();
        if (C18N.A1X(C1CO.A08(), 36310456681169257L)) {
            MemoryTimeline memoryTimeline5 = (MemoryTimeline) this.A04.get();
            Object obj2 = this.A01.get();
            C80833p0 c80833p02 = (C80833p0) memoryTimeline5;
            Set set2 = c80833p02.A0A;
            synchronized (set2) {
                set2.add(obj2);
            }
            C80833p0.A01(c80833p02);
        }
        Iterator it = A08.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("executeAction");
        }
        A08 = AnonymousClass001.A0t();
    }

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
        C0M4 c0m4 = this.A04;
        if (((C80833p0) ((MemoryTimeline) c0m4.get())).A02) {
            ((C114515Zu) this.A03.get()).A02();
        }
        C80833p0 c80833p0 = (C80833p0) ((MemoryTimeline) c0m4.get());
        synchronized (c80833p0) {
            c80833p0.A04 = true;
        }
        C80833p0.A02(c80833p0, true);
    }

    @Override // p000X.InterfaceC13200bS
    public void BpQ() {
        HashMap map;
        C80833p0 c80833p0 = (C80833p0) ((MemoryTimeline) this.A04.get());
        synchronized (c80833p0) {
            c80833p0.A04 = false;
        }
        C80833p0.A02(c80833p0, true);
        C0M4 c0m4 = this.A05;
        if (((C7TG) c0m4.get()).A01()) {
            c0m4.get();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36310456681103720L)) {
                C0M4 c0m42 = this.A03;
                C114515Zu c114515Zu = (C114515Zu) c0m42.get();
                C62112rg c62112rgA0A = C18O.A0A(((C114515Zu) c0m42.get()).A04, C18M.A00(1568));
                if (c62112rgA0A.isSampled()) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    synchronized (c114515Zu.A03) {
                        map = new HashMap(c114515Zu.A03);
                    }
                    Iterator itA11 = AnonymousClass001.A11(map);
                    while (itA11.hasNext()) {
                        C0QU c0qu = (C0QU) itA11.next();
                        String str = c0qu.A09;
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        mapA0w2.put("TIME_IN_ADDRESS_SPACE_RED_MS", Long.valueOf(c0qu.A01));
                        mapA0w2.put("TIME_IN_ADDRESS_SPACE_YELLOW_MS", Long.valueOf(c0qu.A02));
                        mapA0w2.put("TIME_IN_ADDRESS_SPACE_GREEN_MS", Long.valueOf(c0qu.A00));
                        mapA0w2.put("TIME_IN_JAVA_HEAP_RED_MS", Long.valueOf(c0qu.A04));
                        mapA0w2.put("TIME_IN_JAVA_HEAP_YELLOW_MS", Long.valueOf(c0qu.A05));
                        mapA0w2.put("TIME_IN_JAVA_HEAP_GREEN_MS", Long.valueOf(c0qu.A03));
                        mapA0w2.put("TIME_IN_SYSTEM_RED_MS", Long.valueOf(c0qu.A07));
                        mapA0w2.put("TIME_IN_SYSTEM_YELLOW_MS", Long.valueOf(c0qu.A08));
                        mapA0w2.put("TIME_IN_SYSTEM_GREEN_MS", Long.valueOf(c0qu.A06));
                        mapA0w.put(str, mapA0w2);
                    }
                    c62112rgA0A.A6Z("per_surface_status_times", mapA0w);
                    c62112rgA0A.A7f("asl_session_id", C19510oB.A02());
                    c62112rgA0A.Beo();
                    c114515Zu.A02();
                }
            }
        }
    }
}
