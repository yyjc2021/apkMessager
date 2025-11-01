package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* loaded from: classes6.dex */
public final class D9a {
    public static final C28061Ce A01;
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public final C273418w A00 = C18N.A0L();

    static {
        C28061Ce c28061CeA06 = AbstractC28041Cc.A0B.A06("generated_stickers/");
        A05 = c28061CeA06;
        A01 = c28061CeA06.A06("disclosure_nux_shown");
        A04 = c28061CeA06.A06("public_test_disclosure_nux_shown");
        A02 = c28061CeA06.A06("public_test_e2ee_disclosure_nux_shown");
        A03 = c28061CeA06.A06("meta_ai_disclosure_nux_shown");
    }

    public static final C28061Ce A00(C28061Ce c28061Ce) {
        String strA0k = C24750yX.areEqual(c28061Ce, A04) ? "public_test_disclosure_nux_shown" : C24750yX.areEqual(c28061Ce, A02) ? "public_test_e2ee_disclosure_nux_shown" : C24750yX.areEqual(c28061Ce, A03) ? C18O.A0k(C1CO.A08(), 36882516262258047L) : "disclosure_nux_shown";
        return strA0k.length() != 0 ? A05.A06(strA0k) : c28061Ce;
    }

    public static final void A01(FbUserSession fbUserSession, C28061Ce c28061Ce, D9a d9a) {
        C18N.A1I(C273418w.A0A(d9a.A00), C28061Ce.A01.A03(c28061Ce, ((FbUserSessionImpl) fbUserSession).A00), true);
    }
}
