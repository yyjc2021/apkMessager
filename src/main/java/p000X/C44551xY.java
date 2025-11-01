package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.1xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44551xY {
    public C3As A00;
    public Integer A01;
    public boolean A02;
    public final C49O A03;

    public C44551xY(C49O c49o) {
        this.A03 = c49o;
    }

    @NeverInline
    public static void A00(C44551xY c44551xY, int i, int i2) {
        C3As c3As = new C3As();
        c3As.A00 = i;
        c3As.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c44551xY.A00 = c3As;
    }

    public static boolean A01(C44551xY c44551xY) {
        Integer num = c44551xY.A01;
        return (num == null || num == C0RG.A0N || num == C0RG.A0C) && !c44551xY.A02;
    }
}
