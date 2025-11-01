package p000X;

import android.util.LruCache;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111795Lw extends AbstractC64302vi implements InterfaceC165027nD, InterfaceC164657mY {
    public final AbstractC1519879f A00;
    public final /* synthetic */ AbstractC1519879f A01;
    public final /* synthetic */ AbstractC1519879f A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C111795Lw(LruCache lruCache, AbstractC1519879f abstractC1519879f) {
        super(lruCache, abstractC1519879f);
        C24750yX.A0G(lruCache, 2);
        this.A01 = abstractC1519879f;
        this.A02 = abstractC1519879f;
        this.A00 = abstractC1519879f;
    }

    public static final String A00(C111815Ly c111815Ly) {
        C111725Lp c111725Lp;
        try {
            c111725Lp = c111815Ly.A07;
            if (c111725Lp == null) {
                c111725Lp = null;
            }
        } catch (ClassCastException unused) {
        }
        if (c111725Lp == null) {
            return null;
        }
        Object obj = c111725Lp.A07;
        C1076953w c1076953w = obj instanceof C1076953w ? (C1076953w) obj : null;
        if (c1076953w == null) {
            return null;
        }
        Map map = c1076953w.A02;
        Object obj2 = map != null ? map.get("view_mos_join_id") : null;
        if (obj2 != null) {
            return obj2.toString();
        }
        return null;
    }

    private final void A01(C111815Ly c111815Ly, int i, int i2) {
        if (this.A01.BFC()) {
            C54Y c54yB8H = this.A02.B8H();
            QuickPerformanceLogger quickPerformanceLogger = c54yB8H.A00;
            if (!quickPerformanceLogger.isMarkerOn(i, i2)) {
                String strA00 = A00(c111815Ly);
                if (strA00 == null || i != 42674874) {
                    quickPerformanceLogger.markerStart(i, i2, c111815Ly.A03, TimeUnit.MILLISECONDS);
                } else {
                    long j = c111815Ly.A03;
                    AbstractC85643yp.A00(quickPerformanceLogger, new C85633yo(strA00, true), TimeUnit.MILLISECONDS, 42674874, i2, j, true);
                }
                C5M5 c5m5A00 = c54yB8H.A00(i, i2);
                C5M6.A03(c111815Ly, c5m5A00);
                c5m5A00.A04("started-with-request", true);
                c5m5A00.A00.markerEditingCompleted();
            }
        }
        this.A02.B8H().A01(i, i2, "image-requested", c111815Ly.A03, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C111815Ly c111815Ly, C111795Lw c111795Lw, Integer num) {
        boolean z;
        String strA08;
        if (num == C0RG.A0j) {
            Long l = c111815Ly.A0B;
            if (l != null) {
                long jLongValue = l.longValue();
                C54Y c54yB8H = c111795Lw.A02.B8H();
                AbstractC1519879f abstractC1519879f = c111795Lw.A01;
                int iAxt = abstractC1519879f.Axt();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                c54yB8H.A00.markerStart(iAxt, 0, jLongValue, timeUnit);
                c54yB8H.A02(abstractC1519879f.Axt(), 0, (short) 2, jLongValue, timeUnit);
                return;
            }
            return;
        }
        int i = c111815Ly.A00;
        if (i != 0) {
            C54Y c54yB8H2 = c111795Lw.A02.B8H();
            AbstractC1519879f abstractC1519879f2 = c111795Lw.A01;
            int markerId = abstractC1519879f2.getMarkerId();
            QuickPerformanceLogger quickPerformanceLogger = c54yB8H2.A00;
            if (!quickPerformanceLogger.isMarkerOn(markerId, i)) {
                z = quickPerformanceLogger.isMarkerOn(abstractC1519879f2.Axu(), i);
            }
            c111795Lw.A05(c111815Ly, num, abstractC1519879f2.getMarkerId());
            if (c111795Lw.A0E(c111815Ly)) {
                c111795Lw.A05(c111815Ly, num, abstractC1519879f2.Axu());
            }
            if (num == C0RG.A0N && z && (strA08 = c111795Lw.A08(c111815Ly.A07)) != null) {
                c111795Lw.A0D(strA08);
            }
        }
    }

    public static final void A03(C111815Ly c111815Ly, C111795Lw c111795Lw, Integer num) {
        int i = c111815Ly.A00;
        AbstractC1519879f abstractC1519879f = c111795Lw.A01;
        c111795Lw.A06(c111815Ly, num, abstractC1519879f.getMarkerId(), i);
        if (c111795Lw.A0E(c111815Ly)) {
            c111795Lw.A06(c111815Ly, num, abstractC1519879f.Axu(), i);
        }
        InterfaceC163347kJ interfaceC163347kJB3F = c111795Lw.A02.B3F();
        if (interfaceC163347kJB3F != null) {
            interfaceC163347kJB3F.C90(c111815Ly, num);
        }
    }

    private final void A04(C111815Ly c111815Ly, C5M5 c5m5, int i, int i2, long j, short s) {
        A0A(c111815Ly, this.A00, c5m5);
        c5m5.A00.markerEditingCompleted();
        this.A02.B8H().A02(i, i2, s, j, TimeUnit.MILLISECONDS);
    }

    private final void A05(C111815Ly c111815Ly, Integer num, int i) {
        Long l;
        short s;
        Integer numA07 = A07(i);
        if (numA07 != C0RG.A00) {
            int i2 = c111815Ly.A00;
            int iIntValue = num.intValue();
            if (iIntValue == 3) {
                AbstractC1519879f abstractC1519879f = this.A02;
                C54Y c54yB8H = abstractC1519879f.B8H();
                if (c54yB8H.A00.isMarkerOn(i, i2) || this.A01.AYj()) {
                    long j = c111815Ly.A02;
                    long j2 = c111815Ly.A06;
                    long jMax = Math.max(j, j2);
                    C5M5 c5m5A00 = c54yB8H.A00(i, i2);
                    C5M6 c5m6 = C5M6.A00;
                    C5M6.A04(c111815Ly, c5m5A00);
                    Integer num2 = C0RG.A01;
                    if (numA07 == num2) {
                        C111725Lp c111725Lp = c111815Ly.A07;
                        if (this.A01.ARO(c111725Lp != null ? c111725Lp.A0C : null)) {
                            A04(c111815Ly, c5m5A00, i, i2, jMax, (short) 2);
                            return;
                        }
                    }
                    C111725Lp c111725Lp2 = c111815Ly.A07;
                    String strA08 = A08(c111725Lp2);
                    String str = c111725Lp2 != null ? c111725Lp2.A0C : null;
                    AbstractC1519879f abstractC1519879f2 = this.A01;
                    if (abstractC1519879f2.ARO(str)) {
                        A09(c111725Lp2, this.A00, c5m5A00, strA08);
                    }
                    if (numA07 != num2) {
                        c5m5A00.A02("image-render-final", j);
                    }
                    A0B(c111815Ly, c5m5A00);
                    c5m5A00.A00.markerEditingCompleted();
                    if (abstractC1519879f2.ARO(c111725Lp2 != null ? c111725Lp2.A0C : null)) {
                        c54yB8H.A02(i, i2, (short) 2, jMax, TimeUnit.MILLISECONDS);
                    }
                    C5YX c5yxAsS = abstractC1519879f.AsS();
                    if (c5yxAsS != null) {
                        if (c111725Lp2 == null || c5m6.A0C(c111725Lp2)) {
                            strA08 = null;
                        }
                        c5yxAsS.A04(C5M6.A01(c111815Ly), c111725Lp2, strA08, C5M6.A02(c111725Lp2), i2, j2, jMax);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iIntValue == 4) {
                long j3 = c111815Ly.A01;
                long jMax2 = Math.max(j3, c111815Ly.A06);
                AbstractC1519879f abstractC1519879f3 = this.A02;
                C54Y c54yB8H2 = abstractC1519879f3.B8H();
                C5M5 c5m5A002 = c54yB8H2.A00(i, i2);
                C5M6 c5m62 = C5M6.A00;
                C5M6.A05(c111815Ly, c5m5A002);
                A0C(c5m5A002);
                Throwable th = c111815Ly.A0R;
                String message = null;
                if ((th instanceof NullPointerException) && th != null) {
                    message = th.getMessage();
                }
                if ("No image request was specified!".equals(message) || (th instanceof C91564Ph)) {
                    c5m5A002.A00.markerEditingCompleted();
                    return;
                }
                if (numA07 == C0RG.A01) {
                    A04(c111815Ly, c5m5A002, i, i2, jMax2, (short) 3);
                    return;
                }
                C111725Lp c111725Lp3 = c111815Ly.A07;
                String strA082 = A08(c111725Lp3);
                A09(c111725Lp3, this.A00, c5m5A002, strA082);
                c5m5A002.A02("image-load-failure", j3);
                c5m5A002.A00.markerEditingCompleted();
                c54yB8H2.A02(i, i2, (short) 3, jMax2, TimeUnit.MILLISECONDS);
                C5YX c5yxAsS2 = abstractC1519879f3.AsS();
                if (c5yxAsS2 != null) {
                    if (c111725Lp3 == null || c5m62.A0C(c111725Lp3)) {
                        strA082 = null;
                    }
                    c5yxAsS2.A02(C5M6.A01(c111815Ly), c111725Lp3, strA082, i2, jMax2);
                    return;
                }
                return;
            }
            if (iIntValue == 2) {
                if (numA07 != C0RG.A01) {
                    C54Y c54yB8H3 = this.A02.B8H();
                    if (c54yB8H3.A00.isMarkerOn(i, i2) && c111815Ly.A0T) {
                        List list = c111815Ly.A0S;
                        if (list.isEmpty()) {
                            return;
                        }
                        C03R c03r = (C03R) AbstractC12100Xa.A0W(list);
                        c54yB8H3.A01(i, i2, (String) c03r.first, AnonymousClass001.A07(c03r.second), TimeUnit.NANOSECONDS);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iIntValue == 1) {
                if (numA07 != C0RG.A01) {
                    A01(c111815Ly, i, i2);
                    return;
                }
                return;
            }
            if (iIntValue != 6 || (l = c111815Ly.A0D) == null) {
                return;
            }
            long jLongValue = l.longValue();
            AbstractC1519879f abstractC1519879f4 = this.A01;
            if (abstractC1519879f4.Awv()) {
                this.A02.B8H().A01(i, i2, "image-release", jLongValue, TimeUnit.NANOSECONDS);
            }
            C111725Lp c111725Lp4 = c111815Ly.A07;
            if (abstractC1519879f4.ARN(c111725Lp4 != null ? c111725Lp4.A0C : null)) {
                C54Y c54yB8H4 = this.A02.B8H();
                C5M5 c5m5A003 = c54yB8H4.A00(i, i2);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long j4 = c111815Ly.A02;
                if (j4 != -1) {
                    jLongValue = Math.max(j4, c111815Ly.A06);
                    if (numA07 != C0RG.A01) {
                        if (C24750yX.areEqual(c111725Lp4 != null ? c111725Lp4.A0C : null, "reactnative")) {
                            c5m5A003.A02("image-render-final", j4);
                        }
                    }
                    s = 2;
                } else {
                    long j5 = c111815Ly.A01;
                    if (j5 != -1) {
                        jLongValue = j5;
                        s = 3;
                    } else {
                        long j6 = c111815Ly.A05;
                        if (j6 != -1) {
                            jLongValue = j6;
                        } else {
                            timeUnit = TimeUnit.NANOSECONDS;
                        }
                        s = 4;
                    }
                }
                if (numA07 == C0RG.A01) {
                    A04(c111815Ly, c5m5A003, i, i2, jLongValue, s);
                }
                A09(c111725Lp4, this.A00, c5m5A003, A08(c111725Lp4));
                A0C(c5m5A003);
                c5m5A003.A00.markerEditingCompleted();
                c54yB8H4.A02(i, i2, s, jLongValue, timeUnit);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r0 != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A06(C111815Ly c111815Ly, Integer num, int i, int i2) {
        C1076953w c1076953w;
        Object obj;
        C5YX c5yxAsS;
        Integer numA07 = A07(i);
        if (numA07 != C0RG.A00) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                AbstractC1519879f abstractC1519879f = this.A01;
                boolean zBFC = abstractC1519879f.BFC();
                boolean z = true;
                AbstractC1519879f abstractC1519879f2 = this.A02;
                C54Y c54yB8H = abstractC1519879f2.B8H();
                QuickPerformanceLogger quickPerformanceLogger = c54yB8H.A00;
                boolean zIsMarkerOn = quickPerformanceLogger.isMarkerOn(i, i2);
                if (zBFC) {
                    if (zIsMarkerOn) {
                        z = false;
                    }
                    String str = c111815Ly.A0Q;
                    String str2 = c111815Ly.A0P;
                    C5M5 c5m5A00 = c54yB8H.A00(i, i2);
                    if (numA07 != C0RG.A01) {
                        if (str != null) {
                            c5m5A00.A03("mountSurface", str);
                        }
                        if (str2 != null) {
                            c5m5A00.A03("mountSubsurface", str2);
                        }
                    } else {
                        if (z) {
                            C5M6.A03(c111815Ly, c5m5A00);
                            try {
                                C111725Lp c111725Lp = c111815Ly.A07;
                                if (c111725Lp != null) {
                                    Object obj2 = c111725Lp.A07;
                                    if ((obj2 instanceof C1076953w) && (c1076953w = (C1076953w) obj2) != null) {
                                        Map map = c1076953w.A02;
                                        if (map != null && (obj = map.get("view_mos_join_id")) != null) {
                                            c5m5A00.A03("view_mos_join_id", obj.toString());
                                        }
                                    }
                                }
                            } catch (ClassCastException unused) {
                            }
                        }
                        long j = c111815Ly.A06;
                        c5m5A00.A02("view-appeared", j);
                        C5M6 c5m6 = C5M6.A00;
                        String str3 = c111815Ly.A0M;
                        if (str3 != null) {
                            c5m5A00.A03("requestID", str3);
                        }
                        A0C(c5m5A00);
                        String str4 = c111815Ly.A0G;
                        CallerContext callerContextA01 = C5M6.A01(c111815Ly);
                        ContextChain contextChain = callerContextA01 != null ? callerContextA01.A01 : null;
                        C5YX c5yxAsS2 = abstractC1519879f2.AsS();
                        if (c5yxAsS2 != null) {
                            C111725Lp c111725Lp2 = c111815Ly.A07;
                            String str5 = str4;
                            if (str4 == null) {
                                str5 = "";
                            }
                            c5yxAsS2.A01(callerContextA01, contextChain, c111725Lp2, str, str5, i2, j);
                        }
                        String[] strArr = c111815Ly.A0U;
                        String str6 = c111815Ly.A0N;
                        if (str6 == null) {
                            str6 = "";
                        }
                        String str7 = c111815Ly.A0I;
                        String str8 = c111815Ly.A0H;
                        Long l = c111815Ly.A0C;
                        c5m5A00.A03("callingClassName", str4);
                        if (strArr != null) {
                            c5m5A00.A03("rootContextName", str6);
                            c5m5A00.A00.annotate("contextChain", strArr);
                            c5m5A00.A03("contextChainExtras", str7);
                            if (str8 != null) {
                                c5m5A00.A03("contentId", str8);
                            }
                        }
                        C5M6.A06(c5m5A00, l, str, str2);
                        String str9 = c111815Ly.A0O;
                        if (str9 != null) {
                            c5m5A00.A03("startupStatus", str9);
                        }
                        c5m6.A0B(c111815Ly.A07, c5m5A00);
                    }
                    c5m5A00.A00.markerEditingCompleted();
                    if (numA07 == C0RG.A0C && c111815Ly.A03 != -1) {
                        A01(c111815Ly, i, i2);
                    }
                    if (c111815Ly.A02 != -1) {
                        return;
                    }
                    C111725Lp c111725Lp3 = c111815Ly.A07;
                    if (abstractC1519879f.ARN(c111725Lp3 != null ? c111725Lp3.A0C : null)) {
                        return;
                    }
                }
                String strA00 = A00(c111815Ly);
                if (strA00 == null || i != 42674874) {
                    quickPerformanceLogger.markerStart(i, i2, c111815Ly.A06, TimeUnit.MILLISECONDS);
                } else {
                    AbstractC85643yp.A00(quickPerformanceLogger, new C85633yo(strA00, true), TimeUnit.MILLISECONDS, 42674874, i2, c111815Ly.A06, true);
                }
                String str10 = c111815Ly.A0Q;
                String str22 = c111815Ly.A0P;
                C5M5 c5m5A002 = c54yB8H.A00(i, i2);
                if (numA07 != C0RG.A01) {
                }
                c5m5A002.A00.markerEditingCompleted();
                if (numA07 == C0RG.A0C) {
                    A01(c111815Ly, i, i2);
                }
                if (c111815Ly.A02 != -1) {
                }
            } else if (iIntValue != 2) {
                return;
            }
            long j2 = c111815Ly.A05;
            long j3 = c111815Ly.A06;
            long j4 = c111815Ly.A02;
            long jMax = Math.max(j2, j3);
            AbstractC1519879f abstractC1519879f3 = this.A02;
            C54Y c54yB8H2 = abstractC1519879f3.B8H();
            C5M5 c5m5A003 = c54yB8H2.A00(i, i2);
            Integer num2 = C0RG.A01;
            if (numA07 == num2) {
                C111725Lp c111725Lp4 = c111815Ly.A07;
                if (!this.A01.ARN(c111725Lp4 != null ? c111725Lp4.A0C : null)) {
                    A04(c111815Ly, c5m5A003, i, i2, jMax, (short) 4);
                    return;
                }
            }
            C111725Lp c111725Lp5 = c111815Ly.A07;
            String strA08 = A08(c111725Lp5);
            String str11 = c111725Lp5 != null ? c111725Lp5.A0C : null;
            AbstractC1519879f abstractC1519879f4 = this.A01;
            if (!abstractC1519879f4.ARN(str11)) {
                A09(c111725Lp5, this.A00, c5m5A003, strA08);
            }
            if (numA07 != num2) {
                c5m5A003.A02("view-disappeared", j2);
            }
            A0C(c5m5A003);
            c5m5A003.A00.markerEditingCompleted();
            if (!abstractC1519879f4.ARN(c111725Lp5 != null ? c111725Lp5.A0C : null)) {
                c54yB8H2.A02(i, i2, (short) 4, jMax, TimeUnit.MILLISECONDS);
            }
            if (j4 != -1 || (c5yxAsS = abstractC1519879f3.AsS()) == null) {
                return;
            }
            C5M6 c5m62 = C5M6.A00;
            if (c111725Lp5 == null || c5m62.A0C(c111725Lp5)) {
                strA08 = null;
            }
            c5yxAsS.A03(C5M6.A01(c111815Ly), c111725Lp5, strA08, i2, j3, jMax);
        }
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AQe() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean ARN(String str) {
        return this.A01.ARN(str);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean ARO(String str) {
        return this.A01.ARO(str);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AYj() {
        return this.A01.AYj();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AZ9() {
        return this.A01.AZ9();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AZA() {
        return this.A01.AZA();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Ak3() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Alv() {
        return this.A01.Alv();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AmD() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AmE() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public int An8() {
        return this.A01.An8();
    }

    @Override // p000X.InterfaceC164657mY
    public C5M4 AsI() {
        return this.A02.AsI();
    }

    @Override // p000X.InterfaceC164657mY
    public C5YX AsS() {
        return this.A02.AsS();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awq() {
        return this.A01.Awq();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awt() {
        return this.A01.Awt();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awu() {
        return this.A01.Awu();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awv() {
        return this.A01.Awv();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awx() {
        return this.A01.Awx();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awy() {
        return this.A01.Awy();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Ax7() {
        return this.A01.Ax7();
    }

    @Override // p000X.InterfaceC165027nD
    public int Axt() {
        return this.A01.Axt();
    }

    @Override // p000X.InterfaceC165027nD
    public int Axu() {
        return this.A01.Axu();
    }

    @Override // p000X.InterfaceC164657mY
    public InterfaceC163347kJ B3F() {
        return this.A02.B3F();
    }

    @Override // p000X.InterfaceC164657mY
    public C54Y B8H() {
        return this.A02.B8H();
    }

    @Override // p000X.InterfaceC164657mY
    public ExecutorService BD5() {
        return this.A02.BD5();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BFC() {
        return this.A01.BFC();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BFx() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BML() {
        return this.A01.BML();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BV4(int i) {
        return this.A01.BV4(i);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BZ0() {
        return this.A01.BZ0();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BcM() {
        return this.A01.BcM();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Bfx() {
        return this.A01.Bfx();
    }

    @Override // p000X.InterfaceC44428KwW
    public void C8s(final C111815Ly c111815Ly, final Integer num) {
        C24750yX.A0G(c111815Ly, 0);
        C24750yX.A0G(num, 1);
        AbstractC1519879f abstractC1519879f = this.A01;
        if (abstractC1519879f.Ax7()) {
            if (abstractC1519879f.BML()) {
                AbstractC1519879f abstractC1519879f2 = this.A02;
                if (abstractC1519879f2.BD5() != null) {
                    abstractC1519879f2.BD5().execute(new Runnable() { // from class: X.5Lz
                        public static final String __redex_internal_original_name = "VitoImageLogger$onImageLoadStatusUpdated$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C111795Lw.A02(c111815Ly, this, num);
                        }
                    });
                    return;
                }
            }
            A02(c111815Ly, this, num);
        }
    }

    @Override // p000X.InterfaceC44428KwW
    public void C90(final C111815Ly c111815Ly, final Integer num) {
        C24750yX.A0G(c111815Ly, 0);
        C24750yX.A0G(num, 1);
        AbstractC1519879f abstractC1519879f = this.A01;
        if (!abstractC1519879f.Ax7() || c111815Ly.A00 == 0) {
            return;
        }
        if (abstractC1519879f.BML()) {
            AbstractC1519879f abstractC1519879f2 = this.A02;
            if (abstractC1519879f2.BD5() != null) {
                abstractC1519879f2.BD5().execute(new Runnable() { // from class: X.5M0
                    public static final String __redex_internal_original_name = "VitoImageLogger$onImageVisibilityUpdated$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C111795Lw.A03(c111815Ly, this, num);
                    }
                });
                return;
            }
        }
        A03(c111815Ly, this, num);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean D7M() {
        return this.A01.D7M();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean DJx() {
        return this.A01.DJx();
    }

    @Override // p000X.InterfaceC165027nD
    public int getMarkerId() {
        return this.A01.getMarkerId();
    }
}
