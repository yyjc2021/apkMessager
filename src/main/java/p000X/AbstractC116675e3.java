package p000X;

import com.facebook.forker.Process;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5e3 */
/* loaded from: classes4.dex */
public abstract class AbstractC116675e3 {
    public static C116785eE A00;
    public static C116785eE A01;
    public static C116785eE A02;
    public static C116785eE A03;
    public static C116785eE A04;
    public static C116785eE A05;
    public static C116785eE A06;
    public static C116785eE A07;
    public static C116785eE A08;
    public static C116785eE A09;
    public static C116785eE A0A;
    public static String A0B;
    public static Function0 A0C;
    public static Function0 A0D;
    public static Function0 A0E;
    public static Function0 A0F;
    public static Function0 A0G;
    public static C116785eE A0H;
    public static final AtomicInteger A0I;
    public static final AtomicReference A0J;
    public static final AtomicReference A0K;
    public static final AtomicReference A0L;
    public static final AtomicReference A0M;
    public static volatile boolean A0N;
    public static volatile Map A0O;

    static {
        EnumC116685e4 enumC116685e4 = EnumC116685e4.GREEN;
        A0M = new AtomicReference(enumC116685e4);
        A0L = new AtomicReference(enumC116685e4);
        A0J = new AtomicReference(enumC116685e4);
        A0D = C116695e5.A00;
        A0I = new AtomicInteger(0);
        A0E = C116705e6.A00;
        A0G = C116715e7.A00;
        A0K = new AtomicReference(EnumC116725e8.UNKNOWN);
        A0C = C116735e9.A00;
        A0F = C116745eA.A00;
        C08540Fu c08540FuA0E = C05A.A0E();
        EnumC116765eC enumC116765eC = EnumC116765eC.A03;
        C24750yX.A0G(c08540FuA0E, 2);
        A05 = new C116785eE(enumC116765eC, EnumC116775eD.A0G, c08540FuA0E);
        A08 = new C116785eE(enumC116765eC, EnumC116775eD.A0J, c08540FuA0E);
        A03 = new C116785eE(enumC116765eC, EnumC116775eD.A0B, c08540FuA0E);
        A02 = new C116785eE(enumC116765eC, EnumC116775eD.A0A, c08540FuA0E);
        EnumC116775eD enumC116775eD = EnumC116775eD.A09;
        A01 = new C116785eE(enumC116765eC, enumC116775eD, c08540FuA0E);
        C24750yX.A0G(c08540FuA0E, 2);
        A07 = new C116785eE(enumC116765eC, enumC116775eD, c08540FuA0E);
        A04 = new C116785eE(enumC116765eC, EnumC116775eD.A0L, c08540FuA0E);
        A0A = new C116785eE(enumC116765eC, EnumC116775eD.A0D, c08540FuA0E);
        A0H = new C116785eE(enumC116765eC, EnumC116775eD.A0F, c08540FuA0E);
        A06 = new C116785eE(enumC116765eC, EnumC116775eD.A0I, c08540FuA0E);
        A09 = new C116785eE(enumC116765eC, EnumC116775eD.A0M, c08540FuA0E);
        A0O = new EnumMap(EnumC116775eD.class);
        A00 = new C116785eE(enumC116765eC, EnumC116775eD.A07, c08540FuA0E);
    }

    public static final int A00() {
        int i = ((EnumC116685e4) A0M.get()).mValue;
        int i2 = ((EnumC116685e4) A0L.get()).mValue;
        if (i < i2) {
            i = i2;
        }
        int i3 = ((EnumC116685e4) A0J.get()).mValue;
        return i < i3 ? i3 : i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x0078, code lost:
    
        if (r6 != (-2147483647)) goto L176;
     */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x01f6 A[PHI: r7
      0x01f6: PHI (r7v12 int) = (r7v7 int), (r7v15 int) binds: [B:287:0x01f3, B:235:0x0163] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A01(EnumC116765eC enumC116765eC, C116785eE c116785eE, boolean z) {
        int iIntValue;
        int iIntValue2;
        boolean z2;
        int iIntValue3;
        String upperCase;
        int iIntValue4;
        int iIntValue5;
        EnumC116765eC enumC116765eC2 = c116785eE.A00;
        if (enumC116765eC2 != EnumC116765eC.A03 && enumC116765eC != enumC116765eC2) {
            return Process.WAIT_RESULT_STOPPED;
        }
        Map map = c116785eE.A02;
        Number number = (Number) map.get(EnumC116935eV.A0B);
        int iIntValue6 = number != null ? number.intValue() : Process.WAIT_RESULT_STOPPED;
        Number number2 = (Number) map.get(EnumC116935eV.A0G);
        int iIntValue7 = number2 != null ? number2.intValue() : Process.WAIT_RESULT_STOPPED;
        if (iIntValue6 == -2147483647 || A0I.get() < 3) {
            if (iIntValue7 == -2147483647 || A0I.get() >= 3) {
                iIntValue7 = Integer.MAX_VALUE;
            }
            iIntValue6 = iIntValue7;
        }
        Number number3 = (Number) map.get(EnumC116935eV.A03);
        if (number3 == null || (iIntValue5 = number3.intValue()) == -2147483647) {
            iIntValue = Integer.MAX_VALUE;
            iIntValue2 = iIntValue;
        } else {
            int iA01 = AnonymousClass001.A01(A0E.invoke());
            boolean zA1U = AnonymousClass001.A1U(A0G.invoke());
            Number numberA0m = C18N.A0m(EnumC116935eV.A06, map);
            iIntValue2 = numberA0m != null ? numberA0m.intValue() : Process.WAIT_RESULT_STOPPED;
            Number numberA0m2 = C18N.A0m(EnumC116935eV.A02, map);
            iIntValue = numberA0m2 != null ? numberA0m2.intValue() : Process.WAIT_RESULT_STOPPED;
            boolean z3 = true;
            if (1 > iA01 || iA01 > iIntValue5 || zA1U) {
                z3 = false;
            }
            if (iIntValue == -2147483647 || z3) {
            }
            iIntValue2 = iIntValue;
        }
        Number number4 = (Number) map.get(EnumC116935eV.A08);
        int iIntValue8 = number4 != null ? number4.intValue() : Process.WAIT_RESULT_STOPPED;
        Number number5 = (Number) map.get(EnumC116935eV.A09);
        int iIntValue9 = number5 != null ? number5.intValue() : Process.WAIT_RESULT_STOPPED;
        Number number6 = (Number) map.get(EnumC116935eV.A07);
        int iIntValue10 = number6 != null ? number6.intValue() : Process.WAIT_RESULT_STOPPED;
        AtomicReference atomicReference = A0M;
        Object obj = atomicReference.get();
        EnumC116685e4 enumC116685e4 = EnumC116685e4.YELLOW;
        if (obj == enumC116685e4 || A0L.get() == enumC116685e4) {
            z2 = true;
        } else {
            z2 = false;
            if (A0J.get() == enumC116685e4) {
            }
        }
        Object obj2 = atomicReference.get();
        EnumC116685e4 enumC116685e42 = EnumC116685e4.RED;
        boolean z4 = obj2 == enumC116685e42 || A0L.get() == enumC116685e42 || A0J.get() == enumC116685e42;
        if (iIntValue9 == -2147483647 || !z2) {
            if (iIntValue8 == -2147483647 || !z4) {
                if (iIntValue10 == -2147483647 || z4 || z2) {
                    iIntValue10 = Integer.MAX_VALUE;
                }
                iIntValue9 = iIntValue10;
            } else {
                iIntValue9 = iIntValue8;
            }
        }
        Number number7 = (Number) map.get(EnumC116935eV.A0A);
        int iIntValue11 = Process.WAIT_RESULT_STOPPED;
        if (number7 == null || (iIntValue4 = number7.intValue()) == -2147483647) {
            iIntValue3 = Integer.MAX_VALUE;
        } else {
            Number numberA0m3 = C18N.A0m(EnumC116935eV.A05, map);
            iIntValue3 = numberA0m3 != null ? numberA0m3.intValue() : Process.WAIT_RESULT_STOPPED;
            if (-1.0d <= iIntValue4 || iIntValue3 == -2147483647) {
            }
        }
        Number number8 = (Number) map.get(EnumC116935eV.A04);
        if (number8 != null) {
            iIntValue11 = number8.intValue();
        }
        Number number9 = (Number) map.get(EnumC116935eV.A0H);
        int iIntValue12 = number9 != null ? number9.intValue() : Process.WAIT_RESULT_STOPPED;
        String str = A0B;
        String upperCase2 = null;
        if (str != null) {
            Locale locale = Locale.US;
            C24750yX.A0D(locale);
            upperCase = str.toUpperCase(locale);
            C24750yX.A0C(upperCase);
        } else {
            upperCase = null;
        }
        boolean zAreEqual = C24750yX.areEqual(upperCase, "WIFI");
        String str2 = A0B;
        if (str2 != null) {
            Locale locale2 = Locale.US;
            C24750yX.A0D(locale2);
            upperCase2 = str2.toUpperCase(locale2);
            C24750yX.A0C(upperCase2);
        }
        boolean zAreEqual2 = C24750yX.areEqual(upperCase2, "MOBILE");
        if (!zAreEqual || iIntValue12 == -2147483647) {
            if (zAreEqual2) {
                iIntValue12 = iIntValue11;
                if (iIntValue11 == -2147483647) {
                    iIntValue12 = Integer.MAX_VALUE;
                }
            }
        }
        if (z) {
            if (iIntValue6 > iIntValue2) {
                iIntValue6 = iIntValue2;
            }
            if (iIntValue6 > iIntValue9) {
                iIntValue6 = iIntValue9;
            }
            if (iIntValue6 > iIntValue3) {
                iIntValue6 = iIntValue3;
            }
            if (iIntValue6 <= iIntValue12) {
                return iIntValue6 == Integer.MAX_VALUE ? Process.WAIT_RESULT_STOPPED : iIntValue6;
            }
            return iIntValue12;
        }
        if (iIntValue6 == Integer.MAX_VALUE) {
            iIntValue6 = Process.WAIT_RESULT_STOPPED;
        }
        if (iIntValue2 == Integer.MAX_VALUE) {
            iIntValue2 = Process.WAIT_RESULT_STOPPED;
        }
        if (iIntValue9 == Integer.MAX_VALUE) {
            iIntValue9 = Process.WAIT_RESULT_STOPPED;
        }
        if (iIntValue3 == Integer.MAX_VALUE) {
            iIntValue3 = Process.WAIT_RESULT_STOPPED;
        }
        if (iIntValue12 == Integer.MAX_VALUE) {
            iIntValue12 = Process.WAIT_RESULT_STOPPED;
        }
        if (iIntValue6 < iIntValue2) {
            iIntValue6 = iIntValue2;
        }
        if (iIntValue6 < iIntValue9) {
            iIntValue6 = iIntValue9;
        }
        if (iIntValue6 < iIntValue3) {
            iIntValue6 = iIntValue3;
        }
        if (iIntValue6 < iIntValue12) {
            return iIntValue12;
        }
    }

    public static final int A02(EnumC116775eD enumC116775eD, String str, String str2, boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 2);
        C116785eE c116785eEA04 = A04(enumC116775eD, str);
        if (c116785eEA04 == null || c116785eEA04.A01 != enumC116775eD) {
            return Process.WAIT_RESULT_STOPPED;
        }
        EnumC116765eC enumC116765eCA00 = AbstractC132266Ke.A00(str2);
        if (enumC116765eCA00 == null) {
            enumC116765eCA00 = EnumC116765eC.A03;
        }
        return A01(enumC116765eCA00, c116785eEA04, z);
    }

    public static final int A03(C116785eE c116785eE) {
        return A01(EnumC116765eC.A03, c116785eE, true);
    }

    public static final C116785eE A04(EnumC116775eD enumC116775eD, String str) {
        Map map = A0O;
        if (!map.containsKey(enumC116775eD) || map.get(enumC116775eD) == null) {
            map.put(enumC116775eD, C116945eW.A00.A00(str));
        }
        return (C116785eE) map.get(enumC116775eD);
    }
}
