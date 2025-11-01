package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2B6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2B6 {
    public static InterfaceC89404Ey A00;

    public static final InterfaceC89404Ey A00() {
        InterfaceC89404Ey c2b7 = A00;
        if (c2b7 == null) {
            synchronized (C2B6.class) {
                c2b7 = new C2B7();
                A00 = c2b7;
            }
        }
        return c2b7;
    }

    @NeverInline
    public static void A01() {
        if (A00().Bc3()) {
            A02();
        }
    }

    @NeverInline
    public static final void A02() {
        A00().ART();
    }

    @NeverInline
    public static final void A03(String str) {
        A00().ABK(str);
    }

    public static boolean A04() {
        return A00().Bc3();
    }
}
