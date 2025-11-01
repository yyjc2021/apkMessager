package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.inject.FbInjector;
import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.3p0 */
/* loaded from: classes3.dex */
public final class C80833p0 implements MemoryTimeline {
    public long A00;
    public C0Js A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public long A06;
    public final int A07;
    public final Handler A08;
    public final Set A09;
    public final Set A0A;
    public final Set A0B;
    public final AtomicReference A0C;
    public final boolean A0D;
    public final int A0E;
    public final Runnable A0F;
    public final List A0G;
    public volatile boolean A0H;

    public C80833p0(Handler handler, C0Js c0Js, List list, Set set, int i, boolean z) {
        HashSet hashSet = new HashSet();
        this.A0A = hashSet;
        this.A09 = new HashSet();
        this.A0B = new HashSet();
        this.A02 = false;
        this.A03 = false;
        this.A05 = false;
        this.A04 = false;
        this.A0H = false;
        this.A00 = Long.MIN_VALUE;
        this.A0C = new AtomicReference();
        this.A0F = new Runnable() { // from class: X.3p1
            public static final String __redex_internal_original_name = "MemoryTimelineImpl$1";

            @Override // java.lang.Runnable
            public void run() {
                C80833p0 c80833p0 = this.A00;
                synchronized (c80833p0) {
                    c80833p0.A00 = c80833p0.A01.now();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iBAU = c80833p0.A0H ? -1 : 0;
                Set<InterfaceC24070ws> set2 = c80833p0.A0B;
                synchronized (set2) {
                    for (InterfaceC24070ws interfaceC24070ws : set2) {
                        if (interfaceC24070ws.DLO()) {
                            iBAU |= interfaceC24070ws.BAU();
                            arrayList.add(interfaceC24070ws);
                        }
                    }
                }
                Set set3 = c80833p0.A09;
                synchronized (set3) {
                    arrayList2.addAll(set3);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        it.next();
                        iBAU |= 27;
                    }
                }
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    c80833p0.A0C.set(null);
                } else {
                    C10470Pv c10470PvA00 = C80833p0.A00(EnumC10440Pr.A03, c80833p0, iBAU, c80833p0.A0D);
                    c80833p0.A0C.set(c10470PvA00);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC24070ws) it2.next()).CHT(c80833p0, c10470PvA00);
                    }
                }
                synchronized (c80833p0) {
                    c80833p0.A03 = false;
                }
                C80833p0.A01(c80833p0);
            }
        };
        this.A01 = c0Js;
        this.A08 = handler;
        hashSet.addAll(set);
        this.A0G = list;
        this.A07 = Math.max(i, 200);
        this.A0E = Math.max(0, 0);
        this.A0D = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:563:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0477 A[PHI: r9
      0x0477: PHI (r9v6 boolean) = (r9v1 boolean), (r9v7 boolean) binds: [B:564:0x0475, B:562:0x0472] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:567:0x047e A[PHI: r9
      0x047e: PHI (r9v5 boolean) = (r9v1 boolean), (r9v6 boolean) binds: [B:564:0x0475, B:566:0x047c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0481 A[PHI: r8 r9
      0x0481: PHI (r8v0 boolean) = (r8v3 boolean), (r8v4 boolean) binds: [B:568:0x047f, B:566:0x047c] A[DONT_GENERATE, DONT_INLINE]
      0x0481: PHI (r9v2 boolean) = (r9v5 boolean), (r9v6 boolean) binds: [B:568:0x047f, B:566:0x047c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0487 A[PHI: r8 r9
      0x0487: PHI (r8v2 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:570:0x0485, B:568:0x047f] A[DONT_GENERATE, DONT_INLINE]
      0x0487: PHI (r9v4 boolean) = (r9v2 boolean), (r9v5 boolean) binds: [B:570:0x0485, B:568:0x047f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0512  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C10470Pv A00(EnumC10440Pr enumC10440Pr, C80833p0 c80833p0, int i, boolean z) {
        C10470Pv c10470Pv;
        boolean z2;
        boolean z3;
        boolean z4;
        InterfaceC90164Io interfaceC90164Io;
        long j;
        InterfaceC88924Cq interfaceC88924Cq;
        long j2;
        InterfaceC88924Cq interfaceC88924Cq2;
        long j3;
        Collection dataPoints;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        List list = c80833p0.A0G;
        synchronized (list) {
            arrayList2.addAll(list);
        }
        int i2 = c80833p0.A07;
        if (i2 != 2000) {
            map.put("sample_period_ms", Integer.toString(i2));
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C4ZE c4ze = (C4ZE) it.next();
            String value = c4ze.getValue();
            if (value != null) {
                map.put(c4ze.Av1(), value);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Set set = c80833p0.A0A;
        synchronized (set) {
            arrayList3.addAll(set);
        }
        Iterator it2 = arrayList3.iterator();
        HashMap map2 = null;
        while (it2.hasNext()) {
            InterfaceC24060wq interfaceC24060wq = (InterfaceC24060wq) it2.next();
            if (interfaceC24060wq.shouldCollectMetrics(i, enumC10440Pr)) {
                C0Js c0Js = c80833p0.A01;
                long jNow = c0Js.now();
                if (interfaceC24060wq.supportsIndexedDataPoints()) {
                    Map indexedDataPoints = interfaceC24060wq.getIndexedDataPoints();
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    if (indexedDataPoints == null) {
                        throw C18P.A0d(interfaceC24060wq, "Metric source supports indexed data points but has none: ", AnonymousClass001.A0k());
                    }
                    map2.putAll(indexedDataPoints);
                    dataPoints = indexedDataPoints.values();
                } else {
                    dataPoints = interfaceC24060wq.getDataPoints();
                }
                long jNow2 = c0Js.now() - jNow;
                arrayList.addAll(dataPoints);
                if (z && dataPoints.size() > 0) {
                    map.put(AbstractC10760Rg.A0Z(((C10460Pt) dataPoints.iterator().next()).A02.A00(), ":elapsed_time_ms"), Long.toString(jNow2));
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Set set2 = c80833p0.A09;
        synchronized (set2) {
            arrayList4.addAll(set2);
        }
        C10470Pv c10470Pv2 = new C10470Pv(arrayList, map, null);
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            C114515Zu c114515Zu = (C114515Zu) ((InterfaceC24050wp) it3.next());
            C10480Pw c10480Pw = c114515Zu.A02;
            C10480Pw c10480PwClone = c10480Pw != null ? c10480Pw.clone() : new C10480Pw();
            Collection<C10460Pt> collection = c10470Pv2.A00;
            for (C10460Pt c10460Pt : collection) {
                C0G0 c0g0 = c10460Pt.A02;
                if (c0g0 == C0G0.A0X) {
                    long j4 = c10460Pt.A01;
                    long j5 = j4 - c10460Pt.A00;
                    if (j4 <= 131072) {
                        interfaceC90164Io = c114515Zu.A07.A02;
                        j = 36591931656569107L;
                    } else if (j4 <= 262144) {
                        interfaceC90164Io = c114515Zu.A07.A02;
                        j = 36591931656634644L;
                    } else {
                        interfaceC90164Io = c114515Zu.A07.A02;
                        j = j4 <= 393216 ? 36591931656700181L : 36591931656765718L;
                    }
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
                    long jAxI = mobileConfigUnsafeContext.AxI(j) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                    long jAxI2 = mobileConfigUnsafeContext.AxI(j4 <= 131072 ? 36591931656306959L : j4 <= 262144 ? 36591931656372496L : j4 <= 393216 ? 36591931656438033L : 36591931656503570L) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                    C04O c04o = C04O.GREEN;
                    if (j5 <= jAxI) {
                        c04o = C04O.YELLOW;
                        if (j5 <= jAxI2) {
                            c04o = C04O.RED;
                        }
                    }
                    c10480PwClone.A06 = c04o;
                    c10480PwClone.A01 = j5;
                } else {
                    C114505Zt c114505Zt = c114515Zu.A07;
                    boolean z5 = false;
                    if (c0g0 == c114505Zt.A00()) {
                        long j6 = c10460Pt.A01;
                        if (j6 > 0) {
                            long j7 = c10460Pt.A00;
                            if (j7 > 0 && j7 <= j6) {
                                z5 = true;
                            }
                        }
                    }
                    if (z5) {
                        long j8 = c10460Pt.A00;
                        long j9 = c10460Pt.A01;
                        C0G0 c0g02 = C114515Zu.A0C;
                        if (c0g0 != c0g02) {
                            j8 = j9 - j8;
                        }
                        C0G0 c0g0A00 = c114505Zt.A00();
                        C0G0 c0g03 = C114515Zu.A0B;
                        if (c0g0A00 == c0g03) {
                            if (j9 <= 1048576) {
                                interfaceC88924Cq = c114505Zt.A01;
                                j2 = 36591888711942361L;
                            } else if (j9 <= 1572864) {
                                interfaceC88924Cq = c114505Zt.A01;
                                j2 = 36591888712073435L;
                            } else if (j9 <= 2621440) {
                                interfaceC88924Cq = c114505Zt.A01;
                                j2 = 36591888712204509L;
                            } else {
                                interfaceC88924Cq = c114505Zt.A01;
                                j2 = j9 <= 3670016 ? 36591888712335583L : 36591888712466657L;
                            }
                        } else if (c0g0A00 == c0g02) {
                            if (j9 <= 2097152) {
                                interfaceC88924Cq = c114505Zt.A02;
                                j2 = 36591931659256102L;
                            } else if (j9 <= 3145728) {
                                interfaceC88924Cq = c114505Zt.A02;
                                j2 = 36591931659321639L;
                            } else {
                                interfaceC88924Cq = c114505Zt.A02;
                                j2 = j9 <= 4194304 ? 36591931659387176L : 36591931659452713L;
                            }
                        } else if (j9 <= 1048576) {
                            interfaceC88924Cq = c114505Zt.A02;
                            j2 = 36591931657224477L;
                        } else if (j9 <= 1572864) {
                            interfaceC88924Cq = c114505Zt.A02;
                            j2 = 36591931657158940L;
                        } else if (j9 <= 2621440) {
                            interfaceC88924Cq = c114505Zt.A02;
                            j2 = 36591931657290014L;
                        } else {
                            interfaceC88924Cq = c114505Zt.A02;
                            j2 = j9 <= 3670016 ? 36591931657355551L : 36591931657421088L;
                        }
                        long jAxI3 = ((MobileConfigUnsafeContext) interfaceC88924Cq).AxI(j2) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                        C0G0 c0g0A002 = c114505Zt.A00();
                        if (c0g0A002.equals(c0g03)) {
                            if (j9 <= 1048576) {
                                interfaceC88924Cq2 = c114505Zt.A01;
                                j3 = 36591888712007898L;
                            } else if (j9 <= 1572864) {
                                interfaceC88924Cq2 = c114505Zt.A01;
                                j3 = 36591888712138972L;
                            } else if (j9 <= 2621440) {
                                interfaceC88924Cq2 = c114505Zt.A01;
                                j3 = 36591888712270046L;
                            } else {
                                interfaceC88924Cq2 = c114505Zt.A01;
                                j3 = j9 <= 3670016 ? 36591888712401120L : 36591888712532194L;
                            }
                        } else if (c0g0A002.equals(c0g02)) {
                            if (j9 <= 2097152) {
                                interfaceC88924Cq2 = c114505Zt.A02;
                                j3 = 36591931659518250L;
                            } else if (j9 <= 3145728) {
                                interfaceC88924Cq2 = c114505Zt.A02;
                                j3 = 36591931659583787L;
                            } else {
                                interfaceC88924Cq2 = c114505Zt.A02;
                                j3 = j9 <= 4194304 ? 36591931659649324L : 36591931659714861L;
                            }
                        } else if (j9 <= 1048576) {
                            interfaceC88924Cq2 = c114505Zt.A02;
                            j3 = 36591931656896792L;
                        } else if (j9 <= 1572864) {
                            interfaceC88924Cq2 = c114505Zt.A02;
                            j3 = 36591931656831255L;
                        } else if (j9 <= 2621440) {
                            interfaceC88924Cq2 = c114505Zt.A02;
                            j3 = 36591931656962329L;
                        } else {
                            interfaceC88924Cq2 = c114505Zt.A02;
                            j3 = j9 <= 3670016 ? 36591931657027866L : 36591931657093403L;
                        }
                        long jAxI4 = ((MobileConfigUnsafeContext) interfaceC88924Cq2).AxI(j3) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                        C04O c04o2 = C04O.GREEN;
                        if (j8 <= jAxI3) {
                            c04o2 = C04O.YELLOW;
                            if (j8 <= jAxI4) {
                                c04o2 = C04O.RED;
                            }
                        }
                        c10480PwClone.A07 = c04o2;
                        c10480PwClone.A02 = j8;
                    } else {
                        boolean z6 = false;
                        if (c0g0 == C0G0.A05 && (!((MobileConfigUnsafeContext) c114505Zt.A01).Ac4(36310413739360599L) || c10460Pt.A01 > 0)) {
                            z6 = true;
                        }
                        if (z6) {
                            long j10 = c10460Pt.A00;
                            MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c114505Zt.A02;
                            long jAxI5 = mobileConfigUnsafeContext2.AxI(36591931656241422L) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                            long jAxI6 = mobileConfigUnsafeContext2.AxI(36591931656175885L) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                            C04O c04o3 = C04O.GREEN;
                            if (j10 <= jAxI5) {
                                c04o3 = C04O.YELLOW;
                                if (j10 <= jAxI6) {
                                    c04o3 = C04O.RED;
                                }
                            }
                            c10480PwClone.A05 = c04o3;
                            c10480PwClone.A03 = j10;
                        } else if (c0g0 == C0G0.A09) {
                            c10480PwClone.A00 = c10460Pt.A00;
                        }
                    }
                }
            }
            if (c114515Zu.A07.A00() == C0G0.A0v) {
                c10480PwClone.A07 = C04O.GREEN;
            }
            c10480PwClone.A04 = c114515Zu.A05.now();
            Map map3 = c10470Pv2.A01;
            if (map3 != null) {
                map3.size();
            }
            collection.size();
            boolean z7 = true;
            if (map3 != null) {
                for (Map.Entry entry : map3.entrySet()) {
                    if (z7) {
                        z7 = false;
                    }
                    entry.getKey();
                    entry.getValue();
                }
            }
            Iterator it4 = collection.iterator();
            while (it4.hasNext()) {
                it4.next();
                if (z7) {
                    z7 = false;
                }
            }
            C19510oB.A02();
            C10480Pw c10480Pw2 = c114515Zu.A02;
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310456681496941L)) {
                c10470Pv = C10470Pv.A03;
            } else if (c10480Pw2 == null) {
                c10470Pv = c114515Zu.A01;
                if (c10470Pv == null) {
                }
            } else {
                C0QU c0quA00 = C114515Zu.A00(c114515Zu, "GLOBAL");
                C0QU c0quA002 = C114515Zu.A00(c114515Zu, C19510oB.A01());
                C114515Zu.A01(c0quA00, c10480Pw2, c10480PwClone);
                C114515Zu.A01(c0quA002, c10480Pw2, c10480PwClone);
                long j11 = c114515Zu.A00 + (c10480PwClone.A04 - c10480Pw2.A04);
                c114515Zu.A00 = j11;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(new C10460Pt(C0G0.A06, c0quA00.A01));
                arrayList5.add(new C10460Pt(C0G0.A07, c0quA00.A02));
                arrayList5.add(new C10460Pt(C0G0.A0Y, c0quA00.A04));
                arrayList5.add(new C10460Pt(C0G0.A0Z, c0quA00.A05));
                arrayList5.add(new C10460Pt(C0G0.A14, c0quA00.A07));
                arrayList5.add(new C10460Pt(C0G0.A15, c0quA00.A08));
                arrayList5.add(new C10460Pt(C0G0.A19, j11));
                c10470Pv = new C10470Pv(arrayList5, null, null);
                c114515Zu.A01 = c10470Pv;
            }
            C10480Pw c10480Pw3 = c114515Zu.A02;
            if (c10480Pw3 != null) {
                z2 = false;
                if (c10480PwClone.A05 != c10480Pw3.A05) {
                    z2 = true;
                    if (c10480Pw3 != null) {
                        z3 = false;
                        if (c10480PwClone.A06 != c10480Pw3.A06) {
                            z3 = true;
                            if (c10480Pw3 != null) {
                                z4 = c10480PwClone.A07 != c10480Pw3.A07;
                            }
                        }
                    }
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Set set3 = c114515Zu.A08;
            synchronized (set3) {
                arrayList6.addAll(set3);
            }
            Iterator it5 = arrayList6.iterator();
            while (it5.hasNext()) {
                C0JY c0jy = (C0JY) it5.next();
                if (z2 && (c0jy instanceof InterfaceC09840My)) {
                    ((InterfaceC09840My) c0jy).BoP(c10480PwClone.A05);
                }
                if (z3 && (c0jy instanceof C0JR)) {
                    ((C0JR) c0jy).CAh(c10480PwClone.A06);
                }
                if (z4 && (c0jy instanceof C0KZ)) {
                    ((C0KZ) c0jy).CZ6(c10480PwClone.A07);
                }
            }
            if (!((C80833p0) c114515Zu.A06).A02) {
                c10480PwClone = null;
            }
            c114515Zu.A02 = c10480PwClone;
            map.putAll(c10470Pv.A01);
            arrayList.addAll(c10470Pv.A00);
        }
        return new C10470Pv(arrayList, map, map2);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.3p0) */
    public static synchronized void A01(C80833p0 c80833p0) {
        synchronized (c80833p0) {
            A02(c80833p0, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x003c, code lost:
    
        if (r9 != false) goto L67;
     */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.3p0) */
    /* JADX WARN: Removed duplicated region for block: B:49:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x004b A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:45:0x0001, B:47:0x0011, B:50:0x001b, B:56:0x0025, B:58:0x002b, B:60:0x002f, B:67:0x003e, B:69:0x0043, B:71:0x004b, B:73:0x0051, B:74:0x005a, B:76:0x0068, B:77:0x0070, B:68:0x0041, B:65:0x0039), top: B:83:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x005a A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:45:0x0001, B:47:0x0011, B:50:0x001b, B:56:0x0025, B:58:0x002b, B:60:0x002f, B:67:0x003e, B:69:0x0043, B:71:0x004b, B:73:0x0051, B:74:0x005a, B:76:0x0068, B:77:0x0070, B:68:0x0041, B:65:0x0039), top: B:83:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0068 A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:45:0x0001, B:47:0x0011, B:50:0x001b, B:56:0x0025, B:58:0x002b, B:60:0x002f, B:67:0x003e, B:69:0x0043, B:71:0x004b, B:73:0x0051, B:74:0x005a, B:76:0x0068, B:77:0x0070, B:68:0x0041, B:65:0x0039), top: B:83:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0070 A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #0 {, blocks: (B:45:0x0001, B:47:0x0011, B:50:0x001b, B:56:0x0025, B:58:0x002b, B:60:0x002f, B:67:0x003e, B:69:0x0043, B:71:0x004b, B:73:0x0051, B:74:0x005a, B:76:0x0068, B:77:0x0070, B:68:0x0041, B:65:0x0039), top: B:83:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A02(C80833p0 c80833p0, boolean z) {
        boolean z2;
        boolean z3;
        int i;
        synchronized (c80833p0) {
            boolean zIsEmpty = c80833p0.A0A.isEmpty();
            if (c80833p0.A0B.isEmpty()) {
                z2 = c80833p0.A09.isEmpty() ? false : true;
            }
            if (!c80833p0.A02 || zIsEmpty) {
                z3 = false;
            } else {
                z3 = true;
                if (!z2) {
                }
            }
            c80833p0.A05 = z3;
            boolean z4 = c80833p0.A04;
            if (z4 || c80833p0.A0E != 0) {
                if (z3) {
                    if (!z) {
                        i = z4 ? c80833p0.A07 : c80833p0.A0E;
                    }
                    long j = c80833p0.A00 + i;
                    if (!c80833p0.A03) {
                        c80833p0.A03 = true;
                        c80833p0.A06 = j;
                        if (j > c80833p0.A01.now()) {
                            c80833p0.A08.post(c80833p0.A0F);
                        } else {
                            c80833p0.A08.postAtTime(c80833p0.A0F, j);
                        }
                    } else if (j < c80833p0.A06) {
                        c80833p0.A08.removeCallbacks(c80833p0.A0F);
                        c80833p0.A03 = false;
                        c80833p0.A03 = true;
                        c80833p0.A06 = j;
                        if (j > c80833p0.A01.now()) {
                        }
                    }
                }
                i = c80833p0.A07;
                long j2 = c80833p0.A00 + i;
                if (!c80833p0.A03) {
                }
            } else {
                c80833p0.A05 = false;
            }
        }
    }

    @Override // com.facebook.memorytimeline.MemoryTimeline
    public void A7i(InterfaceC24070ws interfaceC24070ws) {
        Set set = this.A0B;
        synchronized (set) {
            set.add(interfaceC24070ws);
        }
        A01(this);
    }

    @Override // com.facebook.memorytimeline.MemoryTimeline
    public C10470Pv AvP() {
        return (C10470Pv) this.A0C.get();
    }

    @Override // com.facebook.memorytimeline.MemoryTimeline
    public void Cpc(InterfaceC24070ws interfaceC24070ws) {
        Set set = this.A0B;
        synchronized (set) {
            set.remove(interfaceC24070ws);
        }
        A01(this);
    }
}
