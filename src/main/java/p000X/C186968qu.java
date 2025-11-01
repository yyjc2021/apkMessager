package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.8qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186968qu {
    public C0NX A00;

    public static C201419hA A00() {
        AbstractC272018e.A05(68463);
        return C210099zF.A00().A01("rtc_call_start_failure");
    }

    @NeverInline
    public final C201419hA A01(String str) {
        C0NX c0nx = this.A00;
        C24750yX.A0G(c0nx, 1);
        C201419hA c201419hA = new C201419hA();
        c201419hA.A01 = str;
        c201419hA.A02 = C18N.A10();
        c201419hA.A00 = c0nx.ACl(str, 659044095);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c201419hA;
    }
}
