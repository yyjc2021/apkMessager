package p000X;

import android.util.LruCache;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111775Lu extends AbstractC64302vi implements InterfaceC165027nD, InterfaceC164657mY {
    public final AbstractC1519879f A00;
    public final /* synthetic */ AbstractC1519879f A01;
    public final /* synthetic */ AbstractC1519879f A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C111775Lu(LruCache lruCache, AbstractC1519879f abstractC1519879f) {
        super(lruCache, abstractC1519879f);
        C24750yX.A0G(lruCache, 2);
        this.A01 = abstractC1519879f;
        this.A02 = abstractC1519879f;
        this.A00 = abstractC1519879f;
    }

    private final void A00(C111815Ly c111815Ly, int i, int i2) {
        if (this.A01.BFC()) {
            C54Y c54yB8H = this.A02.B8H();
            QuickPerformanceLogger quickPerformanceLogger = c54yB8H.A00;
            if (!quickPerformanceLogger.isMarkerOn(i, i2)) {
                quickPerformanceLogger.markerStart(i, i2, c111815Ly.A03, TimeUnit.MILLISECONDS);
                C5M5 c5m5A00 = c54yB8H.A00(i, i2);
                C5M6.A03(c111815Ly, c5m5A00);
                c5m5A00.A04("started-with-request", true);
                c5m5A00.A00.markerEditingCompleted();
            }
        }
        this.A02.B8H().A01(i, i2, "image-requested", c111815Ly.A03, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C111815Ly c111815Ly, C111775Lu c111775Lu, Integer num, long j) {
        boolean z;
        String strA08;
        AbstractC1519879f abstractC1519879f = c111775Lu.A01;
        if (abstractC1519879f.Ax7()) {
            if (num == C0RG.A0j) {
                C54Y c54yB8H = c111775Lu.A02.B8H();
                int iAxt = abstractC1519879f.Axt();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                c54yB8H.A00.markerStart(iAxt, 0, j, timeUnit);
                c54yB8H.A02(abstractC1519879f.Axt(), 0, (short) 2, j, timeUnit);
                return;
            }
            String str = c111815Ly.A0J;
            if (str != null) {
                int iHashCode = str.hashCode();
                C54Y c54yB8H2 = c111775Lu.A02.B8H();
                int markerId = abstractC1519879f.getMarkerId();
                QuickPerformanceLogger quickPerformanceLogger = c54yB8H2.A00;
                if (!quickPerformanceLogger.isMarkerOn(markerId, iHashCode)) {
                    z = quickPerformanceLogger.isMarkerOn(abstractC1519879f.Axu(), iHashCode);
                }
                c111775Lu.A04(c111815Ly, num, abstractC1519879f.getMarkerId(), j);
                if (c111775Lu.A0E(c111815Ly)) {
                    c111775Lu.A04(c111815Ly, num, abstractC1519879f.Axu(), j);
                }
                if (num == C0RG.A0N && z && (strA08 = c111775Lu.A08(c111815Ly.A07)) != null) {
                    c111775Lu.A0D(strA08);
                }
            }
        }
    }

    public static final void A02(C111815Ly c111815Ly, C111775Lu c111775Lu, Integer num, Long l, String str, String str2, String str3, int i) {
        AbstractC1519879f abstractC1519879f = c111775Lu.A01;
        c111775Lu.A05(c111815Ly, num, l, str, str2, str3, abstractC1519879f.getMarkerId(), i);
        if (c111775Lu.A0E(c111815Ly)) {
            c111775Lu.A05(c111815Ly, num, l, str, str2, str3, abstractC1519879f.Axu(), i);
        }
        InterfaceC163347kJ interfaceC163347kJB3F = c111775Lu.A02.B3F();
        if (interfaceC163347kJB3F != null) {
            interfaceC163347kJB3F.C90(c111815Ly, num);
        }
    }

    private final void A03(C111815Ly c111815Ly, C5M5 c5m5, int i, int i2, long j, short s) {
        A0A(c111815Ly, this.A00, c5m5);
        c5m5.A00.markerEditingCompleted();
        this.A02.B8H().A02(i, i2, s, j, TimeUnit.MILLISECONDS);
    }

    private final void A04(C111815Ly c111815Ly, Integer num, int i, long j) {
        C4LF c4lf;
        C54Y c54yB8H;
        short s;
        long jMax = j;
        Integer numA07 = A07(i);
        if (numA07 != C0RG.A00) {
            String str = c111815Ly.A0J;
            int iHashCode = str != null ? str.hashCode() : 0;
            int iIntValue = num.intValue();
            if (iIntValue == 3) {
                AbstractC1519879f abstractC1519879f = this.A02;
                C54Y c54yB8H2 = abstractC1519879f.B8H();
                if (c54yB8H2.A00.isMarkerOn(i, iHashCode) || this.A01.AYj()) {
                    long j2 = c111815Ly.A02;
                    long j3 = c111815Ly.A06;
                    long jMax2 = Math.max(j2, j3);
                    C5M5 c5m5A00 = c54yB8H2.A00(i, iHashCode);
                    C5M6 c5m6 = C5M6.A00;
                    C5M6.A04(c111815Ly, c5m5A00);
                    if (numA07 == C0RG.A01) {
                        A03(c111815Ly, c5m5A00, i, iHashCode, jMax2, (short) 2);
                        return;
                    }
                    C111725Lp c111725Lp = c111815Ly.A07;
                    String strA08 = A08(c111725Lp);
                    AbstractC1519879f abstractC1519879f2 = this.A01;
                    if (abstractC1519879f2.AmE()) {
                        A09(c111725Lp, this.A00, c5m5A00, strA08);
                    }
                    c5m5A00.A02("image-render-final", j2);
                    A0C(c5m5A00);
                    c5m5A00.A00.markerEditingCompleted();
                    if (abstractC1519879f2.AmE()) {
                        c54yB8H2.A02(i, iHashCode, (short) 2, jMax2, TimeUnit.MILLISECONDS);
                    }
                    C5YX c5yxAsS = abstractC1519879f.AsS();
                    if (c5yxAsS != null) {
                        if (c111725Lp == null || c5m6.A0C(c111725Lp)) {
                            strA08 = null;
                        }
                        c5yxAsS.A04(C5M6.A01(c111815Ly), c111725Lp, strA08, C5M6.A02(c111725Lp), iHashCode, j3, jMax2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iIntValue == 4) {
                long j4 = c111815Ly.A01;
                long jMax3 = Math.max(j4, c111815Ly.A06);
                AbstractC1519879f abstractC1519879f3 = this.A02;
                C54Y c54yB8H3 = abstractC1519879f3.B8H();
                C5M5 c5m5A002 = c54yB8H3.A00(i, iHashCode);
                Throwable th = c111815Ly.A0R;
                if (th != null) {
                    c5m5A002.A03("failureThrowable", th.getMessage());
                    Integer numA01 = this.A00.A01(th);
                    if (numA01 != null) {
                        c5m5A002.A00("failureStatusCode", numA01.intValue());
                    }
                }
                C5M6 c5m62 = C5M6.A00;
                String message = null;
                if ((th instanceof NullPointerException) && th != null) {
                    message = th.getMessage();
                }
                if ("No image request was specified!".equals(message)) {
                    c5m5A002.A00.markerEditingCompleted();
                    return;
                }
                if (numA07 == C0RG.A01) {
                    A03(c111815Ly, c5m5A002, i, iHashCode, jMax3, (short) 3);
                    return;
                }
                C111725Lp c111725Lp2 = c111815Ly.A07;
                String strA082 = A08(c111725Lp2);
                A09(c111725Lp2, this.A00, c5m5A002, strA082);
                A0C(c5m5A002);
                c5m5A002.A02("image-load-failure", j4);
                c5m5A002.A00.markerEditingCompleted();
                c54yB8H3.A02(i, iHashCode, (short) 3, jMax3, TimeUnit.MILLISECONDS);
                C5YX c5yxAsS2 = abstractC1519879f3.AsS();
                if (c5yxAsS2 != null) {
                    if (c111725Lp2 == null || c5m62.A0C(c111725Lp2)) {
                        strA082 = null;
                    }
                    c5yxAsS2.A02(C5M6.A01(c111815Ly), c111725Lp2, strA082, iHashCode, jMax3);
                    return;
                }
                return;
            }
            if (iIntValue == 2) {
                if (numA07 != C0RG.A01) {
                    C54Y c54yB8H4 = this.A02.B8H();
                    if (c54yB8H4.A00.isMarkerOn(i, iHashCode)) {
                        Object obj = c111815Ly.A0F;
                        if (!(obj instanceof C4LF) || (c4lf = (C4LF) obj) == null) {
                            return;
                        }
                        int i2 = ((C54572by) c4lf.B8L()).A00;
                        c54yB8H4.A01(i, iHashCode, (i2 < 0 || i2 >= 15) ? AbstractC10760Rg.A0V("quality-", i2) : C7BA.A00[i2], c111815Ly.A04, TimeUnit.MILLISECONDS);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iIntValue == 1) {
                if (numA07 != C0RG.A01) {
                    A00(c111815Ly, i, iHashCode);
                    return;
                }
                return;
            }
            if (iIntValue == 6) {
                AbstractC1519879f abstractC1519879f4 = this.A01;
                if (abstractC1519879f4.Awv()) {
                    this.A02.B8H().A01(i, iHashCode, "image-release", jMax, TimeUnit.NANOSECONDS);
                }
                if (abstractC1519879f4.AmD()) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    long j5 = c111815Ly.A02;
                    if (j5 != -1) {
                        jMax = Math.max(j5, c111815Ly.A06);
                        c54yB8H = this.A02.B8H();
                        s = 2;
                    } else {
                        long j6 = c111815Ly.A01;
                        if (j6 != -1) {
                            jMax = j6;
                            c54yB8H = this.A02.B8H();
                            s = 3;
                        } else {
                            long j7 = c111815Ly.A05;
                            if (j7 != -1) {
                                jMax = j7;
                            } else {
                                timeUnit = TimeUnit.NANOSECONDS;
                            }
                            c54yB8H = this.A02.B8H();
                            s = 4;
                        }
                    }
                    C111725Lp c111725Lp3 = c111815Ly.A07;
                    String strA083 = A08(c111725Lp3);
                    C5M5 c5m5A003 = c54yB8H.A00(i, iHashCode);
                    A09(c111725Lp3, this.A00, c5m5A003, strA083);
                    A0C(c5m5A003);
                    c5m5A003.A00.markerEditingCompleted();
                    c54yB8H.A02(i, iHashCode, s, jMax, timeUnit);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (r0 != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A05(C111815Ly c111815Ly, Integer num, Long l, String str, String str2, String str3, int i, int i2) {
        CallerContext callerContextA01;
        String strA0G;
        ContextChain contextChain;
        String str4;
        ContextChain contextChainA00;
        Integer numA07 = A07(i);
        if (numA07 != C0RG.A00) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                AbstractC1519879f abstractC1519879f = this.A01;
                boolean zBFC = abstractC1519879f.BFC();
                AbstractC1519879f abstractC1519879f2 = this.A02;
                C54Y c54yB8H = abstractC1519879f2.B8H();
                QuickPerformanceLogger quickPerformanceLogger = c54yB8H.A00;
                boolean zIsMarkerOn = quickPerformanceLogger.isMarkerOn(i, i2);
                if (zBFC) {
                    boolean z = zIsMarkerOn ? false : true;
                    C5M6 c5m6 = C5M6.A00;
                    callerContextA01 = C5M6.A01(c111815Ly);
                    AbstractC1519879f abstractC1519879f3 = this.A00;
                    if (callerContextA01 == null) {
                        strA0G = callerContextA01.A0G();
                        contextChain = callerContextA01.A01;
                        if (contextChain == null || (contextChainA00 = contextChain.A00()) == null || (str4 = contextChainA00.A04) == null) {
                        }
                        String strA03 = abstractC1519879f3.A03(contextChain, str4);
                        C5M5 c5m5A00 = c54yB8H.A00(i, i2);
                        if (numA07 == C0RG.A01) {
                            c5m5A00.A03("mountSurface", str3);
                            if (strA03 != null) {
                                c5m5A00.A03("mountSubsurface", strA03);
                            }
                        } else {
                            if (z) {
                                C5M6.A03(c111815Ly, c5m5A00);
                            }
                            long j = c111815Ly.A06;
                            c5m5A00.A02("view-appeared", j);
                            String str5 = c111815Ly.A0M;
                            if (str5 != null) {
                                c5m5A00.A03("requestID", str5);
                            }
                            A0C(c5m5A00);
                            C5YX c5yxAsS = abstractC1519879f2.AsS();
                            if (c5yxAsS != null) {
                                c5yxAsS.A01(callerContextA01, contextChain, c111815Ly.A07, str3, strA0G, i2, j);
                            }
                            if (callerContextA01 != null) {
                                c5m5A00.A03("callingClassName", callerContextA01.A0G());
                                if (contextChain != null) {
                                    c5m5A00.A03("rootContextName", str4);
                                    String[] strArrSplit = contextChain.toString().split(String.valueOf('/'));
                                    C24750yX.A0C(strArrSplit);
                                    c5m5A00.A00.annotate("contextChain", strArrSplit);
                                    c5m5A00.A03("contextChainExtras", str);
                                    if (str2 != null) {
                                        c5m5A00.A03("contentId", str2);
                                    }
                                }
                            }
                            C5M6.A06(c5m5A00, l, str3, strA03);
                            c5m5A00.A03("startupStatus", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                            c5m6.A0B(c111815Ly.A07, c5m5A00);
                        }
                        c5m5A00.A00.markerEditingCompleted();
                        if (numA07 == C0RG.A0C && c111815Ly.A03 != -1) {
                            A00(c111815Ly, i, i2);
                        }
                        if (c111815Ly.A02 == -1 || abstractC1519879f.AmD()) {
                            return;
                        }
                    } else {
                        strA0G = "";
                        contextChain = null;
                    }
                    str4 = "";
                    String strA032 = abstractC1519879f3.A03(contextChain, str4);
                    C5M5 c5m5A002 = c54yB8H.A00(i, i2);
                    if (numA07 == C0RG.A01) {
                    }
                    c5m5A002.A00.markerEditingCompleted();
                    if (numA07 == C0RG.A0C) {
                        A00(c111815Ly, i, i2);
                    }
                    if (c111815Ly.A02 == -1) {
                        return;
                    } else {
                        return;
                    }
                }
                quickPerformanceLogger.markerStart(i, i2, c111815Ly.A06, TimeUnit.MILLISECONDS);
                C5M6 c5m62 = C5M6.A00;
                callerContextA01 = C5M6.A01(c111815Ly);
                AbstractC1519879f abstractC1519879f32 = this.A00;
                if (callerContextA01 == null) {
                }
                str4 = "";
                String strA0322 = abstractC1519879f32.A03(contextChain, str4);
                C5M5 c5m5A0022 = c54yB8H.A00(i, i2);
                if (numA07 == C0RG.A01) {
                }
                c5m5A0022.A00.markerEditingCompleted();
                if (numA07 == C0RG.A0C) {
                }
                if (c111815Ly.A02 == -1) {
                }
            } else if (iIntValue != 2) {
                return;
            }
            long j2 = c111815Ly.A05;
            long j3 = c111815Ly.A06;
            long jMax = Math.max(j2, j3);
            AbstractC1519879f abstractC1519879f4 = this.A02;
            C54Y c54yB8H2 = abstractC1519879f4.B8H();
            C5M5 c5m5A003 = c54yB8H2.A00(i, i2);
            if (numA07 == C0RG.A01) {
                A03(c111815Ly, c5m5A003, i, i2, jMax, (short) 4);
                return;
            }
            C111725Lp c111725Lp = c111815Ly.A07;
            String strA08 = A08(c111725Lp);
            AbstractC1519879f abstractC1519879f5 = this.A01;
            if (!abstractC1519879f5.AmD()) {
                A09(c111725Lp, this.A00, c5m5A003, strA08);
            }
            A0C(c5m5A003);
            c5m5A003.A02("view-disappeared", j2);
            c5m5A003.A00.markerEditingCompleted();
            if (!abstractC1519879f5.AmD()) {
                c54yB8H2.A02(i, i2, (short) 4, jMax, TimeUnit.MILLISECONDS);
            }
            C5YX c5yxAsS2 = abstractC1519879f4.AsS();
            if (c5yxAsS2 != null) {
                C5M6 c5m63 = C5M6.A00;
                if (c111725Lp == null || c5m63.A0C(c111725Lp)) {
                    strA08 = null;
                }
                c5yxAsS2.A03(C5M6.A01(c111815Ly), c111725Lp, strA08, i2, j3, jMax);
            }
        }
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AQe() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean ARN(String str) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean ARO(String str) {
        throw C0RU.createAndThrow();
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
        return this.A01.AmD();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AmE() {
        return this.A01.AmE();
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
    public void C8s(C111815Ly c111815Ly, Integer num) {
        C24750yX.A0G(c111815Ly, 0);
        C24750yX.A0G(num, 1);
        long jA00 = this.A00.A00();
        if (this.A01.BML()) {
            AbstractC1519879f abstractC1519879f = this.A02;
            if (abstractC1519879f.BD5() != null) {
                abstractC1519879f.BD5().execute(new RunnableC21651AUx(c111815Ly, this, num, jA00));
                return;
            }
        }
        A01(c111815Ly, this, num, jA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    @Override // p000X.InterfaceC44428KwW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C90(C111815Ly c111815Ly, Integer num) {
        String str;
        ContextChain contextChain;
        String string;
        String strValueOf;
        Map map;
        Object obj;
        Map map2;
        C24750yX.A0G(c111815Ly, 0);
        C24750yX.A0G(num, 1);
        AbstractC1519879f abstractC1519879f = this.A01;
        if (!abstractC1519879f.Ax7() || (str = c111815Ly.A0J) == null) {
            return;
        }
        int iHashCode = str.hashCode();
        CallerContext callerContextA01 = C5M6.A01(c111815Ly);
        if (callerContextA01 != null) {
            contextChain = callerContextA01.A01;
            if (contextChain != null && (map2 = contextChain.A01) != null) {
                string = map2.toString();
            }
            map = contextChain.A01;
            strValueOf = null;
            if (map != null && (obj = map.get("feed_unit_id")) != null) {
                strValueOf = String.valueOf(obj);
            }
            String strA01 = C19510oB.A01();
            Long lValueOf = Long.valueOf(C19510oB.A04 != null ? 0L : C19510oB.A04.A01);
            Long lValueOf2 = lValueOf != null ? Long.valueOf(((C0Js) C272118f.A01(65750)).now() - lValueOf.longValue()) : null;
            if (abstractC1519879f.BML()) {
                AbstractC1519879f abstractC1519879f2 = this.A02;
                if (abstractC1519879f2.BD5() != null) {
                    abstractC1519879f2.BD5().execute(new RunnableC21656AVc(c111815Ly, this, num, lValueOf2, string, strValueOf, strA01, iHashCode));
                    return;
                }
            }
            A02(c111815Ly, this, num, lValueOf2, string, strValueOf, strA01, iHashCode);
        }
        contextChain = null;
        string = null;
        if (contextChain == null) {
            strValueOf = null;
        } else {
            map = contextChain.A01;
            strValueOf = null;
            if (map != null) {
                strValueOf = String.valueOf(obj);
            }
        }
        String strA012 = C19510oB.A01();
        Long lValueOf3 = Long.valueOf(C19510oB.A04 != null ? 0L : C19510oB.A04.A01);
        if (lValueOf3 != null) {
        }
        if (abstractC1519879f.BML()) {
        }
        A02(c111815Ly, this, num, lValueOf2, string, strValueOf, strA012, iHashCode);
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
