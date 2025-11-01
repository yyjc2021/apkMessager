package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* loaded from: classes6.dex */
public final class D0G {
    /* JADX WARN: Removed duplicated region for block: B:56:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(Context context, InterfaceC875145m interfaceC875145m, EnumC147206tq enumC147206tq) {
        Fragment b3x;
        String str;
        C271918d c271918dA00;
        FbUserSession fbUserSessionA08;
        D9a d9a;
        C28061Ce c28061Ce;
        C24750yX.A0G(interfaceC875145m, 1);
        if (context != null) {
            int iOrdinal = enumC147206tq.ordinal();
            if (iOrdinal == 0) {
                C271918d c271918dA002 = C271918d.A00(82113);
                FbUserSession fbUserSessionA0K = C18P.A0K();
                if (interfaceC875145m.Baj()) {
                    C27192CqN c27192CqN = (C27192CqN) c271918dA002.get();
                    C24750yX.A0G(fbUserSessionA0K, 0);
                    if (C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(c27192CqN.A00)), 36319566305639862L)) {
                        D9a d9a2 = (D9a) C273418w.A0D(c27192CqN.A01);
                        C28061Ce c28061Ce2 = D9a.A01;
                        if (!C273418w.A0B(d9a2.A00).Ac7(C28061Ce.A01.A03(c28061Ce2, ((FbUserSessionImpl) fbUserSessionA0K).A00), false)) {
                            B3W b3w = new B3W();
                            D9a.A01(fbUserSessionA0K, c28061Ce2, (D9a) C273418w.A0D(((C27192CqN) c271918dA002.get()).A01));
                            AbstractC22352AkD.A19(b3w, interfaceC875145m, "EMPLOYEE_DISCLOSURE_NUX_FRAGMENT_TAG");
                            return true;
                        }
                    }
                }
            } else if (iOrdinal == 3) {
                C271918d c271918dA003 = C271918d.A00(82112);
                FbUserSession fbUserSessionA082 = AbstractC93764aE.A08(context);
                if (interfaceC875145m.Baj()) {
                    C27054Co5 c27054Co5 = (C27054Co5) c271918dA003.get();
                    C24750yX.A0G(fbUserSessionA082, 0);
                    D9a d9a3 = (D9a) C273418w.A0D(c27054Co5.A00);
                    C28061Ce c28061Ce3 = D9a.A03;
                    if (!C273418w.A0B(d9a3.A00).Ac7(C28061Ce.A01.A03(D9a.A00(c28061Ce3), ((FbUserSessionImpl) fbUserSessionA082).A00), false)) {
                        b3x = new B3X();
                        D9a.A01(fbUserSessionA082, D9a.A00(c28061Ce3), (D9a) C273418w.A0D(((C27054Co5) c271918dA003.get()).A00));
                        str = "META_AI_DISCLOSURE_NUX_FRAGMENT_TAG";
                        AbstractC22352AkD.A19(b3x, interfaceC875145m, str);
                        return true;
                    }
                }
            } else if (iOrdinal == 1) {
                c271918dA00 = C271918d.A00(82111);
                fbUserSessionA08 = AbstractC93764aE.A08(context);
                if (interfaceC875145m.Baj()) {
                    C27193CqO c27193CqO = (C27193CqO) c271918dA00.get();
                    C24750yX.A0G(fbUserSessionA08, 0);
                    if (C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(c27193CqO.A00)), 36319566305967544L)) {
                        d9a = (D9a) C273418w.A0D(c27193CqO.A01);
                        c28061Ce = D9a.A04;
                        if (!C273418w.A0B(d9a.A00).Ac7(C28061Ce.A01.A03(D9a.A00(c28061Ce), ((FbUserSessionImpl) fbUserSessionA08).A00), false)) {
                        }
                    }
                }
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                c271918dA00 = C271918d.A00(82111);
                fbUserSessionA08 = AbstractC93764aE.A08(context);
                if (interfaceC875145m.Baj()) {
                    C27193CqO c27193CqO2 = (C27193CqO) c271918dA00.get();
                    C24750yX.A0G(fbUserSessionA08, 0);
                    if (C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(c27193CqO2.A00)), 36319566308261318L)) {
                        d9a = (D9a) C273418w.A0D(c27193CqO2.A01);
                        c28061Ce = D9a.A02;
                        if (!C273418w.A0B(d9a.A00).Ac7(C28061Ce.A01.A03(D9a.A00(c28061Ce), ((FbUserSessionImpl) fbUserSessionA08).A00), false)) {
                            b3x = new B3h();
                            D9a.A01(fbUserSessionA08, D9a.A00(c28061Ce), (D9a) C273418w.A0D(((C27193CqO) c271918dA00.get()).A01));
                            str = "PUBLIC_TEST_DISCLOSURE_NUX_FRAGMENT_TAG";
                            AbstractC22352AkD.A19(b3x, interfaceC875145m, str);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
