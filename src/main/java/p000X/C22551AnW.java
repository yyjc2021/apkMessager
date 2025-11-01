package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AnW */
/* loaded from: classes6.dex */
public final class C22551AnW {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = AbstractC22354AkF.A0C();
    public final C273418w A02 = C273518x.A00(67957);

    public static C4A5 A00(C22551AnW c22551AnW) {
        A03(c22551AnW);
        return C1CO.A03();
    }

    @NeverInline
    public static final FbSharedPreferences A01(C22551AnW c22551AnW) {
        return C273418w.A0B(c22551AnW.A00);
    }

    @NeverInline
    public static final C29071Hm A02(C22551AnW c22551AnW) {
        return (C29071Hm) AbstractC29061Hl.A06(((C19p) c22551AnW.A01.A00.get()).A02(), 131496);
    }

    public static final void A03(C22551AnW c22551AnW) {
        c22551AnW.A02.A00.get();
    }

    @NeverInline
    public final int A04() {
        return C273418w.A0B(this.A00).Atr(A02(this).A00(C18O.A0k(A00(this), 72904205107528029L)), 0);
    }

    @NeverInline
    public final long A05() {
        return C18O.A06(C273418w.A0B(this.A00), A02(this).A00(C18O.A0k(A00(this), 72904205107724639L)));
    }

    @NeverInline
    public final long A06() {
        return C18O.A06(C273418w.A0B(this.A00), A02(this).A00(C18O.A0k(A00(this), 72904205107790176L)));
    }

    @NeverInline
    public final long A07() {
        return C18O.A06(C273418w.A0B(this.A00), A02(this).A00(C18O.A0k(A00(this), 72904205107659102L)));
    }

    @NeverInline
    public final void A08() {
        AbstractC22360AkL.A1K(C273418w.A0B(this.A00).edit(), A02(this), C18O.A0k(A00(this), 72904205107855713L), false);
    }

    public final void A09() {
        String strA0k = C18O.A0k(A00(this), 72904205107659102L);
        C48c c48cEdit = C273418w.A0B(this.A00).edit();
        c48cEdit.CkB(A02(this).A00(strA0k), 0L);
        c48cEdit.commit();
    }

    @NeverInline
    public final void A0A(long j) {
        String strA0k = C18O.A0k(A00(this), 72904205107790176L);
        C48c c48cEdit = C273418w.A0B(this.A00).edit();
        c48cEdit.CkB(A02(this).A00(strA0k), j);
        c48cEdit.commit();
    }

    public final void A0B(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        String strA0k = C18O.A0k(A00(this), 72904205107659102L);
        String strA0k2 = C18O.A0k(A00(this), 72904205107528029L);
        String strA0k3 = C18O.A0k(A00(this), 72904205107790176L);
        String strA0k4 = C18O.A0k(A00(this), 72904205107724639L);
        C48c c48cEdit = C273418w.A0B(this.A00).edit();
        c48cEdit.CkB(A02(this).A00(strA0k), 0L);
        c48cEdit.Ck8(A02(this).A00(strA0k2), 0);
        c48cEdit.CkB(A02(this).A00(strA0k3), 0L);
        c48cEdit.CkB(A02(this).A00(strA0k4), 0L);
        c48cEdit.commit();
        AbstractC22360AkL.A1K(C273418w.A0B(this.A00).edit(), A02(this), "meta_ai_intent_detection_nux_impression_reset", true);
        A08();
    }

    @NeverInline
    public final boolean A0C() {
        return AbstractC22355AkG.A1X(C273418w.A0B(this.A00), A02(this), C18O.A0k(A00(this), 72904205107855713L));
    }
}
