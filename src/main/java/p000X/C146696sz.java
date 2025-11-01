package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6sz */
/* loaded from: classes4.dex */
public final class C146696sz {
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = AbstractC29061Hl.A02(((C19p) new C271818c(66011).get()).A02(), 131496);

    public static final void A00(C146696sz c146696sz, String str) {
        C28051Cd c28051CdA00 = ((C29071Hm) C273418w.A0D(c146696sz.A01)).A00(str);
        C0M4 c0m4 = c146696sz.A00.A00;
        int iA05 = C18N.A05(C18N.A0R(c0m4), c28051CdA00) + 1;
        C48c c48cA0U = C18P.A0U(c0m4);
        c48cA0U.Ck8(c28051CdA00, iA05);
        c48cA0U.commit();
    }

    @NeverInline
    public static final boolean A01(C146696sz c146696sz, String str, int i) {
        return C273418w.A0B(c146696sz.A00).Atr(((C29071Hm) C273418w.A0D(c146696sz.A01)).A00(str), 0) < i;
    }
}
