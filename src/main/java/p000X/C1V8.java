package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1V8, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1V8 {
    public static LightweightQuickPerformanceLogger A00;
    public static C1V8 A01;
    public static C1V9 A02;
    public static final AtomicInteger A04 = new AtomicInteger();
    public static final AtomicInteger A03 = new AtomicInteger();

    public static C1V8 A00(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        C1V8 c34m = A01;
        if (c34m == null) {
            if (lightweightQuickPerformanceLogger != null) {
                A00 = lightweightQuickPerformanceLogger;
                C1V9 c1v9 = C1V9.A00;
                if (c1v9 == null) {
                    c1v9 = new C1V9();
                    C1V9.A00 = c1v9;
                }
                A02 = c1v9;
                c34m = new C1VA();
            } else {
                c34m = new C34M();
            }
            A01 = c34m;
        }
        return c34m;
    }

    public void A01() {
    }

    public void A02() {
    }

    public void A03() {
    }

    public void A04() {
    }

    public void A05() {
    }

    public void A06() {
    }

    public void A07() {
    }

    public void A08() {
    }

    public void A09() {
    }

    public void A0A() {
    }

    public void A0B() {
    }

    public void A0C() {
    }

    public void A0D() {
    }

    public void A0E() {
    }

    public void A0F() {
    }

    public void A0G() {
    }

    public void A0H() {
    }

    public void A0I() {
    }

    public void A0J() {
    }

    public void A0K(int i) {
    }

    public void A0L(int i) {
    }

    public void A0M(Long l, String str) {
    }

    public void A0N(String str) {
        if (this instanceof C34M) {
            return;
        }
        A00.markerAnnotate(53084161, "PARAM_FAIL_TYPE", str);
        A00.markerEnd(53084161, (short) 3);
        C19510oB.A06(AbstractC19630oQ.A7y, "failed");
        C19510oB.A06(AbstractC19630oQ.A80, str);
    }

    public void A0O(boolean z) {
    }
}
