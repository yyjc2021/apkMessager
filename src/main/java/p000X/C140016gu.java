package p000X;

import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C140016gu implements C4D5 {
    public long A00;
    public long A01;
    public Integer A02;
    public String A03;
    public boolean A04;
    public final int A05;
    public final int A06;
    public final OT2 A07;
    public final LightweightQuickPerformanceLogger A08;
    public final String A09;
    public final HashMap A0A;
    public final HashMap A0B;
    public final List A0C;
    public final List A0D;
    public final List A0E;
    public final InterfaceC163457kU A0F;
    public final C125255uz A0G;
    public final C94794cD A0H;
    public final AtomicBoolean A0I;
    public final AtomicBoolean A0J;

    public C140016gu(OT2 ot2, InterfaceC163457kU interfaceC163457kU, C94794cD c94794cD, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, String str, String str2, int i, int i2, long j, long j2, boolean z) {
        long j3 = j2;
        C24750yX.A0G(c94794cD, 2);
        this.A08 = lightweightQuickPerformanceLogger;
        this.A0H = c94794cD;
        this.A07 = ot2;
        this.A0F = interfaceC163457kU;
        this.A06 = i;
        this.A05 = i2;
        this.A09 = str;
        this.A0B = new HashMap();
        this.A0A = new HashMap();
        this.A0C = new ArrayList();
        this.A0D = new ArrayList();
        C125265v0 c125265v0 = C125255uz.A01;
        C125255uz c125255uz = C125255uz.A02;
        if (c125255uz == null) {
            synchronized (c125265v0) {
                c125255uz = C125255uz.A02;
                if (c125255uz == null) {
                    c125255uz = new C125255uz();
                    C125255uz.A02 = c125255uz;
                }
            }
        }
        this.A0G = c125255uz;
        this.A0E = new ArrayList();
        this.A0J = new AtomicBoolean(false);
        this.A0I = new AtomicBoolean(false);
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 0);
        this.A02 = num;
        j3 = j2 <= 0 ? j : j3;
        this.A01 = j3;
        String str3 = this.A09;
        int i3 = this.A06;
        if (str3 != null) {
            C85633yo c85633yo = new C85633yo(str3, true);
            int i4 = this.A05;
            lightweightQuickPerformanceLogger.markerStartForUserFlow(i3, i4, c85633yo.A01, z, -1L, this.A01, TimeUnit.MILLISECONDS);
            MarkerEditor markerEditorWithMarker = lightweightQuickPerformanceLogger.withMarker(i3, i4);
            C24750yX.A0C(markerEditorWithMarker);
            AbstractC85653yq.A00(markerEditorWithMarker, c85633yo);
            markerEditorWithMarker.markerEditingCompleted();
        } else {
            lightweightQuickPerformanceLogger.markerStartForUserFlow(i3, this.A05, j3, TimeUnit.MILLISECONDS, z);
        }
        c125255uz.A02(this.A06, this.A05, this.A01);
        lightweightQuickPerformanceLogger.markerPoint(this.A06, this.A05, "ttrc_start_trace_api_called", j, TimeUnit.MILLISECONDS);
        c125255uz.A08(this.A06, this.A05, "ttrc_start_trace_api_called", null, j);
        MarkerEditor markerEditorWithMarker2 = lightweightQuickPerformanceLogger.withMarker(this.A06, this.A05);
        try {
            markerEditorWithMarker2.annotate("ttrc_qpl_instancekey", this.A05);
            markerEditorWithMarker2.annotate("ttrc_tracking_version", 1);
            markerEditorWithMarker2.annotate("ttrc_back_start_on_touch_up", true);
            int i5 = this.A06;
            int i6 = this.A05;
            c125255uz.A05(i5, i6, "ttrc_qpl_instancekey", i6);
            c125255uz.A05(this.A06, this.A05, "ttrc_tracking_version", 1);
            c125255uz.A09(this.A06, this.A05, "ttrc_back_start_on_touch_up", true);
            if (str2 != null) {
                markerEditorWithMarker2.annotate("ttrc_touch_up_module", str2);
                c125255uz.A07(this.A06, this.A05, "ttrc_touch_up_module", str2);
            }
            markerEditorWithMarker2.markerEditingCompleted();
            this.A04 = false;
        } catch (Throwable th) {
            markerEditorWithMarker2.markerEditingCompleted();
            throw th;
        }
    }

    private final synchronized C140026gv A04(String str) {
        return (C140026gv) this.A0B.get(str);
    }

    private synchronized Integer A05() {
        Integer num;
        num = this.A02;
        if (num == null) {
            C24750yX.A0O("traceState");
            throw C0RU.createAndThrow();
        }
        return num;
    }

    private final void A06() {
        String strA0k;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        HashMap map = this.A0B;
        for (Object obj : map.values()) {
            C24750yX.A0C(obj);
            C140026gv c140026gv = (C140026gv) obj;
            int iIntValue = c140026gv.A00.intValue();
            if (iIntValue == 4) {
                arrayList.add(c140026gv.A06);
            } else if (iIntValue == 0) {
                arrayList3.add(c140026gv.A06);
            } else if (iIntValue == 1 || iIntValue == 2) {
                arrayList4.add(c140026gv.A06);
            }
        }
        for (Map.Entry entry : this.A0A.entrySet()) {
            Object key = entry.getKey();
            Integer num = ((C125285v2) entry.getValue()).A00;
            if (num == C0RG.A0C) {
                arrayList2.add(key);
            } else if (num == C0RG.A00) {
                arrayList5.add(key);
            }
        }
        A0I("revoked_queries", (String[]) arrayList.toArray(new String[0]));
        A0I("revoked_steps", (String[]) arrayList2.toArray(new String[0]));
        A0I("pending_cache_and_network_queries", (String[]) arrayList3.toArray(new String[0]));
        A0I("pending_network_queries", (String[]) arrayList4.toArray(new String[0]));
        A0I("pending_steps", (String[]) arrayList5.toArray(new String[0]));
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : map.values()) {
            C24750yX.A0C(obj2);
            C140026gv c140026gv2 = (C140026gv) obj2;
            if (c140026gv2.A00 == C0RG.A0N) {
                if (!c140026gv2.A03 || c140026gv2.A02) {
                    arrayList7.add(c140026gv2.A06);
                } else {
                    arrayList6.add(c140026gv2.A06);
                }
            }
        }
        if (!arrayList6.isEmpty() || !arrayList7.isEmpty()) {
            if (arrayList7.isEmpty()) {
                strA0k = "CACHE";
            } else if (arrayList6.isEmpty()) {
                strA0k = "NETWORK";
            } else {
                C0VB.A01(arrayList6);
                C0VB.A01(arrayList7);
                strA0k = AbstractC10760Rg.A0k(AbstractC12100Xa.A0b(", ", "", "", arrayList6, C160537ff.A00, -1), ", ", AbstractC12100Xa.A0b(", ", "", "", arrayList7, C160547fg.A00, -1));
            }
            Bia("ttrc_source", strA0k);
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : map.values()) {
            C24750yX.A0C(obj3);
            C140026gv c140026gv3 = (C140026gv) obj3;
            if (c140026gv3.A03) {
                arrayList8.add(c140026gv3.A06);
            }
        }
        if (arrayList8.isEmpty()) {
            return;
        }
        C0VB.A01(arrayList8);
        Bia("ttrc_cache_rendered", AbstractC12100Xa.A0b(", ", "", "", arrayList8, null, -1));
    }

    private final void A07(long j) {
        if (this.A04 || !A0B()) {
            return;
        }
        if (A05() == C0RG.A00 || A05() == C0RG.A0C) {
            for (Object obj : this.A0B.values()) {
                C24750yX.A0C(obj);
                Integer num = ((C140026gv) obj).A00;
                if (num != C0RG.A0N && num != C0RG.A0Y && num != C0RG.A0C) {
                    return;
                }
            }
            Bio("time_to_initial_content", j);
            this.A04 = true;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.6gu) */
    public static final synchronized void A08(C140016gu c140016gu, String str) {
        synchronized (c140016gu) {
            c140016gu.A0H(str, (short) 3);
            if (c140016gu.A0J()) {
                c140016gu.A0C(C0RG.A0Y);
            }
            int i = c140016gu.A06;
            String strA0F = AbstractC10760Rg.A0F(i, "marker_id:", ",error:", str);
            int i2 = c140016gu.A05;
            StringBuilder sbA0n = AnonymousClass001.A0n("marker_id:");
            sbA0n.append(i);
            sbA0n.append(",instance_key:");
            sbA0n.append(i2);
            sbA0n.append(",error:");
            String strA0e = AnonymousClass001.A0e(str, sbA0n);
            c140016gu.A0F.CqP(AbstractC10760Rg.A0Z("TTRCTrace|", String.valueOf(i)), strA0F, new Throwable(strA0e));
        }
    }

    private final void A09(String str) {
        String strA05;
        try {
            this.A08.markerAnnotate(this.A06, this.A05, "end_reason", str);
            A0D();
            A0C(C0RG.A0N);
        } catch (C155247Mx e) {
            A0H("Point not found", (short) 3);
            A0C(C0RG.A0Y);
            int i = this.A06;
            String strA0Z = AbstractC10760Rg.A0Z("TTRCTrace | ", String.valueOf(i));
            String[] strArr = e.knownPoints;
            if (strArr == null || (strA05 = AbstractC061004r.A05(", ", "", "", null, strArr)) == null) {
                strA05 = StrictModeDI.empty;
            }
            InterfaceC163457kU interfaceC163457kU = this.A0F;
            interfaceC163457kU.Ck1("ttrc_qpl_points_known", strA05);
            interfaceC163457kU.Ck1("ttrc_qpl_points_submitted", C18O.A0j(", ", this.A0E, null));
            Locale locale = Locale.US;
            interfaceC163457kU.Ck1("ttrc_qpl_markerid_sumbited", C18N.A0x(locale, "%d:%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(i), this.A05), 2)));
            interfaceC163457kU.Ck1("ttrc_qpl_markerid_known", C18N.A0x(locale, "%d:%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(e.markerId), e.instanceKey), 2)));
            interfaceC163457kU.CqP(strA0Z, "Error while ending trace", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (A0B() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        A06();
        A09(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final synchronized void A0A(String str) {
        if (!this.A0J.get() || this.A0I.get()) {
            Iterator it = this.A0B.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C24750yX.A0C(next);
                Integer num = ((C140026gv) next).A00;
                if (num != C0RG.A0N && num != C0RG.A0Y) {
                    break;
                }
            }
        }
    }

    private final boolean A0B() {
        for (Object obj : this.A0A.values()) {
            C24750yX.A0C(obj);
            Integer num = ((C125285v2) obj).A00;
            if (num != C0RG.A01 && num != C0RG.A0C) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c0, code lost:
    
        if (r6 == p000X.C0RG.A0Y) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final synchronized boolean A0C(Integer num) {
        int iIntValue = A05().intValue();
        if (iIntValue == 0) {
            if (num != C0RG.A01 && num != C0RG.A0N && num != C0RG.A0j && num != C0RG.A0u && num != C0RG.A0Y) {
                if (num == C0RG.A0C) {
                    A0I("cache_and_network_queries", (String[]) this.A0C.toArray(new String[0]));
                    A0I("network_only_queries", (String[]) this.A0D.toArray(new String[0]));
                    Set setKeySet = this.A0A.keySet();
                    C24750yX.A0C(setKeySet);
                    A0I("steps", (String[]) setKeySet.toArray(new String[0]));
                }
                return false;
            }
            C24750yX.A0G(num, 0);
            this.A02 = num;
            return true;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                if (num != C0RG.A0N) {
                    if (num != C0RG.A0j) {
                        if (num != C0RG.A0u) {
                        }
                    }
                }
                C24750yX.A0G(num, 0);
                this.A02 = num;
                return true;
            }
            return false;
        }
        if (num != C0RG.A0C && num != C0RG.A0j && num != C0RG.A0u && num != C0RG.A0Y) {
            if (num == C0RG.A0N) {
            }
            return false;
        }
        A0I("cache_and_network_queries", (String[]) this.A0C.toArray(new String[0]));
        A0I("network_only_queries", (String[]) this.A0D.toArray(new String[0]));
        Set setKeySet2 = this.A0A.keySet();
        C24750yX.A0C(setKeySet2);
        A0I("steps", (String[]) setKeySet2.toArray(new String[0]));
        C24750yX.A0G(num, 0);
        this.A02 = num;
        return true;
    }

    public void A0D() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerEndAtPointForUserFlow(i, i2, (short) 2, this.A03);
        this.A0G.A03(i, i2, this.A01, this.A00, (short) 2);
        this.A0H.A03(this);
    }

    public final void A0E(long j, String str, boolean z) {
        C140026gv c140026gvA04;
        if (A0K(C0RG.A0C) && (c140026gvA04 = A04(str)) != null && c140026gvA04.A01(C0RG.A0N)) {
            c140026gvA04.A02 = z;
            String strA0Z = AbstractC10760Rg.A0Z("ttnc_for_", c140026gvA04.A06);
            if (!c140026gvA04.A03 || z) {
                C140016gu c140016gu = c140026gvA04.A07;
                c140016gu.A03 = strA0Z;
                c140016gu.A00 = j;
            }
            c140026gvA04.A07.Bio(strA0Z, j);
            c140026gvA04.A00();
            A07(j);
            A0A(AbstractC10760Rg.A0Z("network_content_displayed_", str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[Catch: all -> 0x009e, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0012, B:9:0x001a, B:11:0x002c, B:12:0x004b, B:13:0x0054, B:15:0x005a, B:17:0x0069, B:19:0x006d, B:21:0x0071, B:25:0x0079, B:27:0x007f, B:28:0x0083, B:30:0x0089, B:32:0x0095, B:33:0x0099), top: B:39:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A0F(String str, long j) {
        if (A0J()) {
            A06();
            HashMap map = this.A0B;
            if (!map.isEmpty() || !this.A0A.isEmpty()) {
                boolean z = true;
                for (Object obj : map.values()) {
                    C24750yX.A0C(obj);
                    C140026gv c140026gv = (C140026gv) obj;
                    Integer num = c140026gv.A00;
                    if (num != C0RG.A0C || c140026gv.A01) {
                        if (num != C0RG.A0N && num != C0RG.A0Y) {
                            z = false;
                        }
                    }
                }
                if (z && A0B()) {
                    Iterator itA11 = AnonymousClass001.A11(map);
                    while (itA11.hasNext()) {
                        C140026gv c140026gv2 = (C140026gv) C18N.A0o(itA11);
                        if (c140026gv2.A00 == C0RG.A0C) {
                            c140026gv2.A00();
                        }
                    }
                    A09(str);
                } else {
                    A0C(C0RG.A0j);
                    A0H(str, (short) 4);
                    long j2 = j - this.A01;
                    if (j2 > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                        this.A08.markEventBuilder(21364739, String.valueOf(this.A06)).annotate(TraceFieldType.Duration, j2).setLevel(5).report();
                    }
                }
            }
        }
    }

    public final void A0G(String str, long j, long j2, long j3, boolean z, boolean z2) {
        C140026gv c140026gvA04;
        Integer num = C0RG.A0C;
        if (!A0K(num) || (c140026gvA04 = A04(str)) == null) {
            return;
        }
        if (z) {
            num = C0RG.A0N;
        }
        if (c140026gvA04.A01(num)) {
            c140026gvA04.A03 = true;
            boolean z3 = j > c140026gvA04.A05;
            c140026gvA04.A01 = z3;
            C140016gu c140016gu = c140026gvA04.A07;
            String str2 = c140026gvA04.A06;
            c140016gu.Bib(AbstractC10760Rg.A0Z("cache_was_recent_for_", str2), !z3);
            c140016gu.BiZ(AbstractC10760Rg.A0Z("cache_age_ms_for_", str2), j);
            String strA0Z = AbstractC10760Rg.A0Z("ttcc_for_", str2);
            c140016gu.A03 = strA0Z;
            c140016gu.A00 = j2;
            if (strA0Z != null) {
                c140016gu.Bio(strA0Z, j2);
            }
            c140026gvA04.A04 = z2;
            A07(j2);
            if (z) {
                c140026gvA04.A00();
                if (z2) {
                    Bim(AbstractC10760Rg.A0Z("prefetched_data_ready_for_", str), j3);
                }
                A0A(AbstractC10760Rg.A0Z("cached_content_displayed_", str));
            }
        }
    }

    public void A0H(String str, short s) {
        if (str != null && str.length() != 0) {
            MarkerEditor markerEditorWithMarker = this.A08.withMarker(this.A06, this.A05);
            markerEditorWithMarker.annotate("end_reason", str);
            markerEditorWithMarker.markerEditingCompleted();
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerEndForUserFlow(i, i2, s);
        this.A0G.A03(i, i2, this.A01, this.A00, s);
        this.A0H.A03(this);
    }

    public void A0I(String str, String[] strArr) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, str, strArr);
        if (strArr != null) {
            this.A0G.A0A(i, i2, str, strArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A0J() {
        boolean z;
        if (A05() == C0RG.A00 || A05() == C0RG.A01) {
            z = true;
        } else {
            z = false;
            if (A05() == C0RG.A0C) {
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A0K(Integer num) {
        boolean z;
        C24750yX.A0G(num, 0);
        if (A05() != num) {
            z = A0C(num);
        }
        return z;
    }

    @Override // p000X.C4D5
    public synchronized void A6m(String str) {
        A7P(str, TimeUnit.MILLISECONDS, -1L);
    }

    @Override // p000X.C4D5
    public synchronized void A7P(String str, TimeUnit timeUnit, long j) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(timeUnit, 2);
        if (A0K(C0RG.A01)) {
            HashMap map = this.A0B;
            if (map.containsKey(str)) {
                A08(this, AbstractC10760Rg.A0Z("Attempted to Add Query Twice for: ", str));
            } else {
                map.put(str, j == -1 ? new C140026gv(this, str) : new C140026gv(this, str, timeUnit.toMillis(j)));
            }
        }
    }

    @Override // p000X.C4D5
    public synchronized void A7e(String str) {
        C24750yX.A0G(str, 0);
        if (A0K(C0RG.A01)) {
            HashMap map = this.A0A;
            if (map.containsKey(str)) {
                A08(this, AbstractC10760Rg.A0Z("Attempted to Add Additional Step Twice for: ", str));
            } else {
                map.put(str, new C125285v2());
            }
        }
    }

    @Override // p000X.C4D5
    public synchronized void AD1(long j, String str, boolean z, long j2) {
        C24750yX.A0G(str, 0);
        A0G(str, j, j2, -1L, z, false);
    }

    @Override // p000X.C4D5
    public synchronized void ATA(String str) {
        long jNow = this.A07.now();
        if (A0J()) {
            A0C(C0RG.A0Y);
            A06();
            A0H(str, (short) 3);
            EventBuilder level = this.A08.markEventBuilder(21364738, String.valueOf(this.A06)).annotate(TraceFieldType.Duration, jNow - this.A01).setLevel(3);
            if (str != null) {
                level.annotate("message", str);
            }
            level.report();
        }
    }

    @Override // p000X.C4D5
    public int Atq() {
        return this.A05;
    }

    @Override // p000X.C4D5
    public long BHZ() {
        return BLJ();
    }

    @Override // p000X.C4D5
    public long BLJ() {
        return C4KQ.A00(this.A06, this.A05);
    }

    @Override // p000X.C4D5
    public boolean BZ8() {
        return this.A08.isMarkerOn(this.A06, this.A05, true);
    }

    @Override // p000X.C4D5
    public void Bdi() {
        Bdj("leftSurface");
    }

    @Override // p000X.C4D5
    public synchronized void Bdj(String str) {
        A0F(str, this.A07.now());
    }

    @Override // p000X.C4D5
    public void BiX(String str, double d) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, str, d);
        this.A0G.A04(i, i2, str, d);
    }

    @Override // p000X.C4D5
    public void BiY(String str, int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i2 = this.A06;
        int i3 = this.A05;
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, str, i);
        if (str != null) {
            this.A0G.A05(i2, i3, str, i);
        }
    }

    @Override // p000X.C4D5
    public void BiZ(String str, long j) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, str, j);
        if (str != null) {
            this.A0G.A06(i, i2, str, j);
        }
    }

    @Override // p000X.C4D5
    public void Bia(String str, String str2) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, str, str2);
        if (str == null || str2 == null) {
            return;
        }
        this.A0G.A07(i, i2, str, str2);
    }

    @Override // p000X.C4D5
    public void Bib(String str, boolean z) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, str, z);
        if (str != null) {
            this.A0G.A09(i, i2, str, z);
        }
    }

    @Override // p000X.C4D5
    public synchronized void Bij() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerDropForUserFlow(i, i2);
        this.A0G.A01(i, i2);
        A0C(C0RG.A0u);
        this.A0H.A03(this);
    }

    @Override // p000X.C4D5
    public synchronized void Bim(String str, long j) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, str, null, j, TimeUnit.MILLISECONDS);
        this.A0G.A08(i, i2, str == null ? "Unknown name" : str, null, j);
        this.A0E.add(str);
    }

    @Override // p000X.C4D5
    public synchronized void Bin(String str, String str2) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, str, str2);
        this.A0G.A08(i, i2, str, str2, this.A07.now());
        this.A0E.add(str);
    }

    @Override // p000X.C4D5
    public synchronized void Bio(String str, long j) {
        if (this instanceof C125245uy) {
            C125245uy c125245uy = (C125245uy) this;
            synchronized (this) {
                if (str != null) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c125245uy.A08;
                    int i = ((C140016gu) c125245uy).A06;
                    int i2 = ((C140016gu) c125245uy).A05;
                    lightweightQuickPerformanceLogger.markerPoint(i, i2, str, null, j, TimeUnit.MILLISECONDS, 1);
                    c125245uy.A00.onMarkerPoint(i, i2, str, null, j);
                }
                c125245uy.A0E.add(str);
            }
        }
        synchronized (this) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.A08;
            int i3 = this.A06;
            int i4 = this.A05;
            lightweightQuickPerformanceLogger2.markerPoint(i3, i4, str, null, j, TimeUnit.MILLISECONDS);
            this.A0G.A08(i3, i4, str == null ? "Unknown name" : str, null, j);
            this.A0E.add(str);
        }
    }

    @Override // p000X.C4D5
    public synchronized void BlB(String str, boolean z) {
        BlC(this.A07.now(), str, z);
    }

    @Override // p000X.C4D5
    public synchronized void BlC(long j, String str, boolean z) {
        C24750yX.A0G(str, 0);
        A0E(j, str, z);
    }

    @Override // p000X.C4D5
    public synchronized void CkP(String str) {
        C140026gv c140026gvA04;
        C24750yX.A0G(str, 0);
        long jNow = this.A07.now();
        if (A0K(C0RG.A0C) && (c140026gvA04 = A04(str)) != null && c140026gvA04.A01(C0RG.A0Y)) {
            A07(jNow);
            A0A(AbstractC10760Rg.A0b(C24750yX.A04("QUERY_NOT_NEEDED"), str, '_'));
        }
    }

    @Override // p000X.C4D5
    public synchronized void DD5(String str) {
        C24750yX.A0G(str, 0);
        long jNow = this.A07.now();
        if (A0K(C0RG.A0C)) {
            C125285v2 c125285v2 = (C125285v2) this.A0A.get(str);
            if (c125285v2 != null && c125285v2.A00 == C0RG.A00) {
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                if (c125285v2.A00.intValue() == 0) {
                    c125285v2.A00 = num;
                }
                String strA0Z = AbstractC10760Rg.A0Z("step_completed_", str);
                if (this.A00 <= jNow) {
                    this.A03 = strA0Z;
                    this.A00 = jNow;
                }
                Bio(strA0Z, jNow);
                A07(this.A00);
                A0A(AbstractC10760Rg.A0Z("step_completed_", str));
            }
        }
    }

    @Override // p000X.C4D5
    public synchronized void DD6(String str) {
        long jNow = this.A07.now();
        Integer num = C0RG.A0C;
        if (A0K(num)) {
            C125285v2 c125285v2 = (C125285v2) this.A0A.get(str);
            if (c125285v2 != null && c125285v2.A00 == C0RG.A00) {
                C24750yX.A0G(num, 0);
                if (c125285v2.A00.intValue() == 0) {
                    c125285v2.A00 = num;
                }
                A07(Math.max(this.A00, jNow));
                A0A(AbstractC10760Rg.A0Z("step_not_needed_", str));
            }
        }
    }

    @Override // p000X.C4D5
    public MarkerEditor DLt() {
        MarkerEditor markerEditorWithMarker = this.A08.withMarker(this.A06, this.A05);
        C24750yX.A0C(markerEditorWithMarker);
        return markerEditorWithMarker;
    }

    @Override // p000X.C4D5
    public int getMarkerId() {
        return this.A06;
    }

    @Override // p000X.C4D5
    public synchronized void markerPoint(String str) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A08;
        int i = this.A06;
        int i2 = this.A05;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, str);
        this.A0G.A08(i, i2, str == null ? "Unknown name" : str, null, this.A07.now());
        this.A0E.add(str);
    }

    public String toString() {
        return AbstractC10760Rg.A0A('_', this.A06, this.A05);
    }
}
