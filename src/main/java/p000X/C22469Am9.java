package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Am9 */
/* loaded from: classes6.dex */
public final class C22469Am9 implements E9R {
    public boolean A00;
    public final C273418w A03 = C273518x.A00(82167);
    public final C273418w A04 = C273318u.A00(67914);
    public final C273418w A01 = AbstractC93734aB.A0d();
    public final C273418w A02 = AbstractC22354AkF.A0E();
    public final C273418w A05 = C273318u.A00(82219);

    @Override // p000X.E9R
    public EnumC22467Am7 BAq() {
        C0M4 c0m4 = this.A02.A00;
        EnumC78943li enumC78943liA05 = ((AnonymousClass223) c0m4.get()).A05();
        if (!this.A00) {
            this.A00 = true;
            C22F c22fA0U = AbstractC22356AkH.A0U(this.A04);
            FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA0U);
            C28061Ce c28061Ce = C1DM.A6Z;
            if (!fbSharedPreferencesA03.BRj(AbstractC462821t.A00(c22fA0U, c28061Ce))) {
                int iAtr = C22F.A03(c22fA0U).Atr(AbstractC462821t.A00(c22fA0U, C1DM.A5a), 0);
                EnumC78943li enumC78943liA052 = AbstractC22357AkI.A0V(c22fA0U.A01).A05();
                if ((enumC78943liA052 == EnumC78943li.A05 || enumC78943liA052 == EnumC78943li.A03) && iAtr >= 1) {
                    C22F c22fA0U2 = AbstractC22356AkH.A0U(((C22466Am6) C273418w.A0D(this.A05)).A03);
                    C48c c48cA02 = C22F.A02(c22fA0U2);
                    c48cA02.Ck8(AbstractC462821t.A00(c22fA0U2, C1DM.A6O), 1);
                    AbstractC22362AkN.A1R(c22fA0U2, c48cA02, c28061Ce);
                    c48cA02.commitImmediately();
                    return EnumC22467Am7.A09;
                }
            }
        }
        C0M4 c0m42 = this.A04.A00;
        if (AbstractC22355AkG.A0S(c0m42).A07() == 0) {
            int iOrdinal = enumC78943liA05.ordinal();
            if (iOrdinal == 1) {
                return EnumC22467Am7.A05;
            }
            if (iOrdinal == 3) {
                return EnumC22467Am7.A03;
            }
        } else if (AbstractC22355AkG.A0S(c0m42).A07() == 1) {
            if (C273418w.A00(this.A01) - AbstractC22355AkG.A0S(c0m42).A0B() > C065606s.A04(AbstractC065506r.A03(C06q.A06, C18N.A0A(AbstractC62132rj.A03(), AnonymousClass223.A01(c0m4), 36597201597304552L)))) {
                int iOrdinal2 = enumC78943liA05.ordinal();
                if (iOrdinal2 == 1) {
                    return EnumC22467Am7.A06;
                }
                if (iOrdinal2 == 3) {
                    return EnumC22467Am7.A04;
                }
            }
        }
        return EnumC22467Am7.A09;
    }

    @Override // p000X.E9R
    public boolean BVL() {
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(C18P.A0H());
        C78603ky c78603ky = (C78603ky) C273418w.A0D(this.A03);
        C24750yX.A0G(fbUserSessionA0G, 0);
        if (!c78603ky.A00()) {
            return false;
        }
        AnonymousClass223 anonymousClass223A0V = AbstractC22357AkI.A0V(c78603ky.A01);
        return anonymousClass223A0V.A05() == EnumC78943li.A03 || anonymousClass223A0V.A05() == EnumC78943li.A05;
    }
}
