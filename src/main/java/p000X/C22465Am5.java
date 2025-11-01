package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Am5 */
/* loaded from: classes6.dex */
public final class C22465Am5 {
    public EnumC22467Am7 A00;
    public final C273418w A02 = C273318u.A00(65552);
    public final C273418w A01 = C273318u.A00(82219);

    public static EnumC22467Am7 A00(C273418w c273418w) {
        return ((C22465Am5) c273418w.A00.get()).A01(C21n.A03);
    }

    public final EnumC22467Am7 A01(C21n c21n) {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A02);
        C0M4 c0m4 = this.A01.A00;
        C22466Am6 c22466Am6 = (C22466Am6) c0m4.get();
        C24750yX.A0G(fbUserSessionA04, 0);
        C21n c21n2 = C21n.A03;
        if (c21n == c21n2 && AbstractC22356AkH.A0U(c22466Am6.A03).A0O(fbUserSessionA04)) {
            return EnumC22467Am7.A02;
        }
        C22466Am6 c22466Am62 = (C22466Am6) c0m4.get();
        if (c21n == c21n2 || c21n == null) {
            C0M4 c0m42 = c22466Am62.A03.A00;
            if (!AbstractC22355AkG.A0S(c0m42).A0N()) {
                C22F c22fA0S = AbstractC22355AkG.A0S(c0m42);
                if (C22F.A03(c22fA0S).Atr(AbstractC462821t.A00(c22fA0S, C1DM.A6a), 0) <= 0) {
                    EnumC22467Am7 enumC22467Am7 = this.A00;
                    if (enumC22467Am7 != null) {
                        return enumC22467Am7;
                    }
                    for (E9R e9r : ((C22466Am6) c0m4.get()).A04) {
                        if (e9r.BVL()) {
                            EnumC22467Am7 enumC22467Am7BAq = e9r.BAq();
                            this.A00 = enumC22467Am7BAq;
                            return enumC22467Am7BAq;
                        }
                    }
                    throw AnonymousClass001.A0P("No applicable provider found");
                }
            }
        }
        return EnumC22467Am7.A09;
    }
}
