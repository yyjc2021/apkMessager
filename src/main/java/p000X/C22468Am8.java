package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Am8 */
/* loaded from: classes6.dex */
public final class C22468Am8 implements E9R {
    public final C273418w A02 = C273518x.A00(82167);
    public final C273418w A03 = C273318u.A00(67914);
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A01 = AbstractC22354AkF.A0E();
    public final C273418w A04 = C273318u.A00(82219);

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (r5 > p000X.AbstractC22361AkM.A03(r7, r2, 36597201595862745L)) goto L30;
     */
    @Override // p000X.E9R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC22467Am7 BAq() {
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(FbInjector.A00());
        C0M4 c0m4 = this.A03.A00;
        C22F c22fA0S = AbstractC22355AkG.A0S(c0m4);
        C24750yX.A0G(fbUserSessionA0G, 0);
        FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA0S);
        C28061Ce c28061Ce = C1DM.A6Z;
        if (!fbSharedPreferencesA03.BRj(AbstractC462821t.A00(c22fA0S, c28061Ce))) {
            int iAtr = C22F.A03(c22fA0S).Atr(AbstractC462821t.A00(c22fA0S, C1DM.A5a), 0);
            long jAxM = C22F.A03(c22fA0S).AxM(AbstractC462821t.A00(c22fA0S, C1DM.A5Z), C22F.A00(c22fA0S).now());
            long j = iAtr;
            C0M4 c0m42 = c22fA0S.A01.A00;
            InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(c0m42);
            C1DO c1doA03 = AbstractC62132rj.A03();
            if (j < C18N.A0A(c1doA03, interfaceC90164IoA01, 36597201595928282L)) {
                long jNow = C22F.A00(c22fA0S).now() - jAxM;
                InterfaceC90164Io interfaceC90164IoA012 = AnonymousClass223.A01(c0m42);
                C24750yX.A0D(c1doA03);
            }
            C22F c22fA0U = AbstractC22356AkH.A0U(((C22466Am6) C273418w.A0D(this.A04)).A03);
            C48c c48cA02 = C22F.A02(c22fA0U);
            c48cA02.Ck8(AbstractC462821t.A00(c22fA0U, C1DM.A6O), 1);
            AbstractC22362AkN.A1R(c22fA0U, c48cA02, c28061Ce);
            c48cA02.commitImmediately();
            return EnumC22467Am7.A09;
        }
        if (AbstractC22355AkG.A0S(c0m4).A07() == 0) {
            return EnumC22467Am7.A07;
        }
        if (AbstractC22355AkG.A0S(c0m4).A07() == 1) {
            AbstractC93764aE.A0h();
            if (C273418w.A00(this.A00) - AbstractC22355AkG.A0S(c0m4).A0B() > AbstractC22361AkM.A03(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(this.A01), 36597201593241298L)) {
                return EnumC22467Am7.A08;
            }
        }
        return EnumC22467Am7.A09;
    }

    @Override // p000X.E9R
    public boolean BVL() {
        return ((C78603ky) C273418w.A0D(this.A02)).A01(AbstractC165637oT.A0G(C18P.A0H()));
    }
}
