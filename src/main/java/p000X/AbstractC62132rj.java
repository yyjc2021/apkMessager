package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC62132rj {
    public boolean A00 = false;

    @NeverInline
    public static C1DO A02() {
        return C1DO.A01(new C1DO());
    }

    public static C1DO A03() {
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        return c1do;
    }

    @NeverInline
    public static C1DO A04(C1DO c1do) {
        ((AbstractC62132rj) c1do).A00 = true;
        C1DO c1doA01 = C1DO.A01(c1do);
        c1doA01.A05 = true;
        return c1doA01;
    }
}
