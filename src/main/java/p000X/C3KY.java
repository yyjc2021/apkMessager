package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3KY */
/* loaded from: classes2.dex */
public final class C3KY {
    public static C51281OpF A00;

    @NeverInline
    public static synchronized C51281OpF A00() {
        C51281OpF c51281OpF;
        c51281OpF = A00;
        if (c51281OpF == null) {
            c51281OpF = new C51281OpF(C14280dL.A00().getAssets());
            A00 = c51281OpF;
        }
        return c51281OpF;
    }
}
