package p000X;

import com.facebook.msys.mci.TraceLogger;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4wT */
/* loaded from: classes4.dex */
public final class C105094wT {
    public static final int A01;
    public static final int A02;
    public static final Set A03;
    public final C105114wV A00;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        A02 = (int) timeUnit.toMillis(10L);
        A01 = (int) timeUnit.toMillis(2L);
        A03 = Collections.unmodifiableSet(new HashSet(AbstractC16250gj.A1H(1, 3, 4, 13, 15, 319, 318, 320)));
    }

    public C105094wT() {
        C105104wU c105104wU = (C105104wU) new C271918d(49205).get();
        C105114wV c105114wV = C105114wV.A01;
        if (c105114wV == null) {
            c105114wV = new C105114wV(c105104wU, new C2Ws());
            C105114wV.A01 = c105114wV;
        }
        this.A00 = c105114wV;
        int i = A02;
        c105114wV.A00(4, i);
        int i2 = A01;
        c105114wV.A00(1, i2);
        c105114wV.A00(46, i2);
        c105114wV.A00(45, i2);
        c105114wV.A00(3, i2);
        c105114wV.A00(0, i2);
        c105114wV.A00(13, i2);
        c105114wV.A00(15, i);
        c105114wV.A00(319, i2);
        c105114wV.A00(318, i2);
        c105114wV.A00(320, i2);
    }

    public String A00(int i) {
        C105114wV c105114wV = this.A00;
        String strCreateTraceIdForType = TraceLogger.createTraceIdForType(i);
        if (strCreateTraceIdForType != null) {
            c105114wV.A01(strCreateTraceIdForType, null, i);
        }
        return strCreateTraceIdForType;
    }

    public String A01(int i, String str) {
        if (!A03.contains(Integer.valueOf(i)) || str == null) {
            return null;
        }
        return TraceLogger.getTraceIdForAliasId(i, str);
    }

    public String A02(String str, List list, int i) {
        C105114wV c105114wV = this.A00;
        String strCreateTraceIdForType = TraceLogger.createTraceIdForType(i);
        if (strCreateTraceIdForType == null || str == null) {
            return null;
        }
        c105114wV.A01(strCreateTraceIdForType, list, i);
        TraceLogger.log(null, i, null, 83, strCreateTraceIdForType, str, 0, null);
        return strCreateTraceIdForType;
    }

    public void A03(int i, String str) {
        C24750yX.A0G(str, 1);
        TraceLogger.log(null, i, null, 85, str, null, 0, null);
    }

    public void A04(int i, String str) {
        C24750yX.A0G(str, 1);
        TraceLogger.log(null, i, null, 81, str, null, 0, null);
    }

    public void A05(int i, String str, String str2) {
        this.A00.A01(str2, null, i);
        TraceLogger.log(null, i, null, 83, str2, str, 0, null);
    }

    public void A06(String str, List list, int i, int i2) {
        C24750yX.A0G(str, 2);
        this.A00.A02(str, list, i, i2, 0);
    }
}
