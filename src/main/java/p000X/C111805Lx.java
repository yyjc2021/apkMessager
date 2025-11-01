package p000X;

import android.util.LruCache;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.5Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111805Lx extends AbstractC64302vi implements InterfaceC165027nD, InterfaceC164657mY {
    public final AbstractC1519879f A00;
    public final /* synthetic */ AbstractC1519879f A01;
    public final /* synthetic */ AbstractC1519879f A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C111805Lx(LruCache lruCache, AbstractC1519879f abstractC1519879f) {
        super(lruCache, abstractC1519879f);
        C24750yX.A0G(lruCache, 2);
        this.A01 = abstractC1519879f;
        this.A02 = abstractC1519879f;
        this.A00 = abstractC1519879f;
    }

    public static final void A00(C111815Ly c111815Ly, C111805Lx c111805Lx, Integer num) {
        String strA08;
        int iAxu;
        Integer numA07;
        Long l = c111815Ly.A0B;
        if (num == C0RG.A0j) {
            AbstractC1519879f abstractC1519879f = c111805Lx.A01;
            if (abstractC1519879f.Axt() == 0 || l == null) {
                return;
            }
            C54Y c54yB8H = c111805Lx.A02.B8H();
            int iAxt = abstractC1519879f.Axt();
            long jLongValue = l.longValue();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            c54yB8H.A00.markerStart(iAxt, 0, jLongValue, timeUnit);
            c54yB8H.A02(abstractC1519879f.Axt(), 0, (short) 2, jLongValue, timeUnit);
            return;
        }
        int i = c111815Ly.A00;
        if (i != 0) {
            AtomicBoolean atomicBooleanA10 = AbstractC93744aC.A10();
            AbstractC1519879f abstractC1519879f2 = c111805Lx.A01;
            int markerId = abstractC1519879f2.getMarkerId();
            Integer numA072 = c111805Lx.A07(markerId);
            Integer num2 = C0RG.A00;
            if (numA072 != num2 && num.intValue() == 6 && c111815Ly.A05 == -1) {
                c111805Lx.A02(c111815Ly, numA072, atomicBooleanA10, markerId);
            }
            if (c111805Lx.A0E(c111815Ly) && (numA07 = c111805Lx.A07((iAxu = abstractC1519879f2.Axu()))) != num2 && num.intValue() == 6 && c111815Ly.A05 == -1) {
                c111805Lx.A02(c111815Ly, numA07, atomicBooleanA10, iAxu);
            }
            if (atomicBooleanA10.get() && (strA08 = c111805Lx.A08(c111815Ly.A07)) != null) {
                c111805Lx.A0D(strA08);
            }
            if (abstractC1519879f2.Ak3()) {
                return;
            }
            C111725Lp c111725Lp = c111815Ly.A07;
            String strA082 = c111805Lx.A08(c111725Lp);
            long j = c111815Ly.A03;
            int iIntValue = num.intValue();
            if (iIntValue == 6) {
                Long l2 = c111815Ly.A0D;
                if (l2 != null) {
                    long jMax = Math.max(l2.longValue() / 1000000, j);
                    C5YX c5yxAsS = c111805Lx.A02.AsS();
                    if (c5yxAsS != null) {
                        C5M6 c5m6 = C5M6.A00;
                        if (c111725Lp == null || c5m6.A0C(c111725Lp)) {
                            strA082 = null;
                        }
                        c5yxAsS.A03(C5M6.A01(c111815Ly), c111725Lp, strA082, i, j, jMax);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iIntValue == 1) {
                CallerContext callerContextA01 = C5M6.A01(c111815Ly);
                ContextChain contextChain = callerContextA01 != null ? callerContextA01.A01 : null;
                C5YX c5yxAsS2 = c111805Lx.A02.AsS();
                if (c5yxAsS2 != null) {
                    String str = c111815Ly.A0Q;
                    String str2 = c111815Ly.A0G;
                    if (str2 == null) {
                        str2 = "";
                    }
                    c5yxAsS2.A01(callerContextA01, contextChain, c111725Lp, str, str2, i, j);
                    return;
                }
                return;
            }
            if (iIntValue == 3) {
                long jMax2 = Math.max(c111815Ly.A02, j);
                C5YX c5yxAsS3 = c111805Lx.A02.AsS();
                if (c5yxAsS3 != null) {
                    C5M6 c5m62 = C5M6.A00;
                    if (c111725Lp == null || c5m62.A0C(c111725Lp)) {
                        strA082 = null;
                    }
                    c5yxAsS3.A04(C5M6.A01(c111815Ly), c111725Lp, strA082, C5M6.A02(c111725Lp), i, j, jMax2);
                    return;
                }
                return;
            }
            if (iIntValue == 4) {
                long jMax3 = Math.max(c111815Ly.A01, j);
                C5YX c5yxAsS4 = c111805Lx.A02.AsS();
                if (c5yxAsS4 != null) {
                    C5M6 c5m63 = C5M6.A00;
                    if (c111725Lp == null || c5m63.A0C(c111725Lp)) {
                        strA082 = null;
                    }
                    c5yxAsS4.A02(C5M6.A01(c111815Ly), c111725Lp, strA082, i, jMax3);
                }
            }
        }
    }

    public static final void A01(C111815Ly c111815Ly, C111805Lx c111805Lx, Integer num) {
        String strA08;
        AtomicBoolean atomicBooleanA10 = AbstractC93744aC.A10();
        AbstractC1519879f abstractC1519879f = c111805Lx.A01;
        c111805Lx.A03(c111815Ly, num, atomicBooleanA10, abstractC1519879f.getMarkerId());
        if (c111805Lx.A0E(c111815Ly)) {
            c111805Lx.A03(c111815Ly, num, atomicBooleanA10, abstractC1519879f.Axu());
        }
        if (atomicBooleanA10.get() && (strA08 = c111805Lx.A08(c111815Ly.A07)) != null) {
            c111805Lx.A0D(strA08);
        }
        InterfaceC163347kJ interfaceC163347kJB3F = c111805Lx.A02.B3F();
        if (interfaceC163347kJB3F != null) {
            interfaceC163347kJB3F.C90(c111815Ly, num);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(C111815Ly c111815Ly, Integer num, AtomicBoolean atomicBoolean, int i) {
        Long lValueOf;
        TimeUnit timeUnit;
        Short shValueOf;
        short s;
        C54Y c54yB8H = this.A02.B8H();
        int i2 = c111815Ly.A00;
        QuickPerformanceLogger quickPerformanceLogger = c54yB8H.A00;
        if (!quickPerformanceLogger.isMarkerOn(i, i2)) {
            if (c111815Ly.A06 != -1) {
                return;
            }
            long j = c111815Ly.A03;
            if (j == -1) {
                return;
            } else {
                quickPerformanceLogger.markerStart(this.A01.getMarkerId(), i2, j, TimeUnit.MILLISECONDS);
            }
        }
        long j2 = c111815Ly.A02;
        if (j2 == -1) {
            long j3 = c111815Ly.A01;
            if (j3 != -1) {
                Throwable th = c111815Ly.A0R;
                String message = null;
                if ((th instanceof NullPointerException) && th != null) {
                    message = th.getMessage();
                }
                if ("No image request was specified!".equals(message)) {
                    long j4 = c111815Ly.A05;
                    if (j4 != -1) {
                        lValueOf = Long.valueOf(j4);
                        timeUnit = TimeUnit.MILLISECONDS;
                    } else {
                        lValueOf = c111815Ly.A0D;
                        timeUnit = TimeUnit.NANOSECONDS;
                        if (lValueOf == null) {
                            lValueOf = null;
                            shValueOf = null;
                        }
                    }
                    s = 4;
                } else {
                    lValueOf = Long.valueOf(j3);
                    timeUnit = TimeUnit.MILLISECONDS;
                    s = 3;
                }
            }
            C5M5 c5m5A00 = c54yB8H.A00(i, i2);
            if (num != C0RG.A01) {
                String str = c111815Ly.A0Q;
                if (str != null) {
                    c5m5A00.A03("mountSurface", str);
                }
                String str2 = c111815Ly.A0P;
                if (str2 != null) {
                    c5m5A00.A03("mountSubsurface", str2);
                }
                C5M6.A04(c111815Ly, c5m5A00);
                A0A(c111815Ly, this.A00, c5m5A00);
            } else {
                C5M6 c5m6 = C5M6.A00;
                C5M6.A03(c111815Ly, c5m5A00);
                String str3 = c111815Ly.A0M;
                if (str3 != null) {
                    c5m5A00.A03("requestID", str3);
                }
                String str4 = c111815Ly.A0G;
                String[] strArr = c111815Ly.A0U;
                String str5 = c111815Ly.A0I;
                String str6 = c111815Ly.A0N;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = c111815Ly.A0H;
                c5m5A00.A03("callingClassName", str4);
                if (strArr != null) {
                    c5m5A00.A03("rootContextName", str6);
                    c5m5A00.A00.annotate("contextChain", strArr);
                    c5m5A00.A03("contextChainExtras", str5);
                    if (str7 != null) {
                        c5m5A00.A03("contentId", str7);
                    }
                }
                C5M6.A06(c5m5A00, c111815Ly.A0C, c111815Ly.A0Q, c111815Ly.A0P);
                String str8 = c111815Ly.A0O;
                if (str8 != null) {
                    c5m5A00.A03("startupStatus", str8);
                }
                C111725Lp c111725Lp = c111815Ly.A07;
                c5m6.A0B(c111725Lp, c5m5A00);
                C5M6.A04(c111815Ly, c5m5A00);
                A0B(c111815Ly, c5m5A00);
                C5M6.A05(c111815Ly, c5m5A00);
                A09(c111725Lp, this.A00, c5m5A00, A08(c111725Lp));
                long j5 = c111815Ly.A03;
                if (j5 != -1) {
                    c5m5A00.A02("image-requested", j5);
                }
                long j6 = c111815Ly.A06;
                if (j6 != -1) {
                    c5m5A00.A02("view-appeared", j6);
                }
                for (C03R c03r : c111815Ly.A0S) {
                    c5m5A00.A02((String) c03r.first, AnonymousClass001.A07(c03r.second) / 1000000);
                }
                if (j2 != -1) {
                    c5m5A00.A02("image-render-final", j2);
                }
                long j7 = c111815Ly.A01;
                if (j7 != -1) {
                    c5m5A00.A02("image-load-failure", j7);
                }
                long j8 = c111815Ly.A05;
                if (j8 != -1) {
                    c5m5A00.A02("view-disappeared", j8);
                }
                Long l = c111815Ly.A0D;
                if (l != null) {
                    c5m5A00.A02("image-release", l.longValue() / 1000000);
                }
            }
            c5m5A00.A00.markerEditingCompleted();
            if (lValueOf != null || shValueOf == null) {
            }
            short sShortValue = shValueOf.shortValue();
            if (sShortValue == 2) {
                atomicBoolean.set(true);
            }
            c54yB8H.A02(i, i2, sShortValue, lValueOf.longValue(), timeUnit);
            return;
        }
        lValueOf = Long.valueOf(j2);
        timeUnit = TimeUnit.MILLISECONDS;
        s = 2;
        shValueOf = Short.valueOf(s);
        C5M5 c5m5A002 = c54yB8H.A00(i, i2);
        if (num != C0RG.A01) {
        }
        c5m5A002.A00.markerEditingCompleted();
        if (lValueOf != null) {
        }
    }

    private final void A03(C111815Ly c111815Ly, Integer num, AtomicBoolean atomicBoolean, int i) {
        Integer numA07 = A07(i);
        if (numA07 != C0RG.A00) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                C54Y c54yB8H = this.A02.B8H();
                int i2 = c111815Ly.A00;
                QuickPerformanceLogger quickPerformanceLogger = c54yB8H.A00;
                if (quickPerformanceLogger.isMarkerOn(i, i2)) {
                    return;
                }
                quickPerformanceLogger.markerStart(i, i2, c111815Ly.A06, TimeUnit.MILLISECONDS);
                return;
            }
            if (iIntValue != 2) {
                if (iIntValue != 0) {
                    throw C18N.A16();
                }
            } else if (c111815Ly.A0D == null) {
                A02(c111815Ly, numA07, atomicBoolean, i);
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
        throw C0RU.createAndThrow();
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
        return this.A01.Ak3();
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
        throw C0RU.createAndThrow();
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
        throw C0RU.createAndThrow();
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
        C24750yX.A0I(c111815Ly, num);
        AbstractC1519879f abstractC1519879f = this.A01;
        if (abstractC1519879f.Ax7()) {
            if (abstractC1519879f.BML()) {
                AbstractC1519879f abstractC1519879f2 = this.A02;
                if (abstractC1519879f2.BD5() != null) {
                    abstractC1519879f2.BD5().execute(new RunnableC21628AUa(c111815Ly, this, num));
                    return;
                }
            }
            A00(c111815Ly, this, num);
        }
    }

    @Override // p000X.InterfaceC44428KwW
    public void C90(C111815Ly c111815Ly, Integer num) {
        C24750yX.A0I(c111815Ly, num);
        AbstractC1519879f abstractC1519879f = this.A01;
        if (!abstractC1519879f.Ax7() || c111815Ly.A00 == 0) {
            return;
        }
        if (abstractC1519879f.BML()) {
            AbstractC1519879f abstractC1519879f2 = this.A02;
            if (abstractC1519879f2.BD5() != null) {
                abstractC1519879f2.BD5().execute(new RunnableC21629AUb(c111815Ly, this, num));
                return;
            }
        }
        A01(c111815Ly, this, num);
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
