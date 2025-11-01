package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1Hk */
/* loaded from: classes2.dex */
public final class C29051Hk {
    public final C273418w A02 = C273318u.A00(131495);
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(131499);

    public static C28051Cd A00(FbUserSession fbUserSession, C28051Cd c28051Cd, C29051Hk c29051Hk, String str, boolean z) {
        C24750yX.A0H(fbUserSession, 0, str);
        C28051Cd c28051CdA0K = C18O.A0K(c28051Cd, str);
        C28051Cd c28051CdA00 = ((C29071Hm) C1C7.A05(fbUserSession, 131496)).A00(str);
        if (!c29051Hk.A01().A06.contains(c28051CdA0K) || ((C18P.A1Z(c29051Hk.A01().A0B) && c29051Hk.A01().A05.contains(c28051CdA0K)) || ((C18P.A1Z(c29051Hk.A01().A07) && c29051Hk.A01().A01.contains(c28051CdA0K)) || ((C18P.A1Z(c29051Hk.A01().A08) && c29051Hk.A01().A02.contains(c28051CdA0K)) || ((C18P.A1Z(c29051Hk.A01().A09) && c29051Hk.A01().A03.contains(c28051CdA0K)) || (C18P.A1Z(c29051Hk.A01().A0A) && c29051Hk.A01().A04.contains(c28051CdA0K))))))) {
            c29051Hk.A02(c28051CdA0K, c28051CdA00, z);
            return c28051CdA00;
        }
        C104854vj c104854vj = (C104854vj) C273418w.A0D(c29051Hk.A01);
        C24750yX.A0G(c28051CdA0K, 0);
        c104854vj.A00.add(c28051CdA0K);
        c29051Hk.A02(c28051CdA00, c28051CdA0K, z);
        return c28051CdA0K;
    }

    private final C29081Hn A01() {
        return (C29081Hn) this.A02.A00.get();
    }

    private final void A02(C28051Cd c28051Cd, C28051Cd c28051Cd2, boolean z) {
        String strA01 = c28051Cd2.A01();
        C24750yX.A0C(strA01);
        if (AbstractC18130li.A0V(strA01, "__out_of_scope__", false)) {
            return;
        }
        String strA012 = c28051Cd2.A01();
        C24750yX.A0C(strA012);
        C4JC c4jcA06 = c28051Cd2.A06(strA012.endsWith("/") ? "__prefs_data_migrated__" : "/__prefs_data_migrated__");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd3 = (C28051Cd) c4jcA06;
        C0M4 c0m4 = this.A00.A00;
        if (((FbSharedPreferences) c0m4.get()).Ac7(c28051Cd3, false)) {
            return;
        }
        C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
        c48cEdit.putBoolean(c28051Cd3, false);
        if (!z) {
            c48cEdit.Cph(c28051Cd);
            c48cEdit.commit();
            c48cEdit.putBoolean(c28051Cd3, true);
            return;
        }
        Iterator it = ((FbSharedPreferences) c0m4.get()).AmS(c28051Cd).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            C4JC c4jc = (C4JC) entryA13.getKey();
            Object value = entryA13.getValue();
            try {
                String strA02 = c4jc.A02(c28051Cd);
                C24750yX.A0C(strA02);
                if (value != null) {
                    c48cEdit.CkH(C18O.A0K(c28051Cd2, strA02), value);
                }
            } catch (IllegalArgumentException unused) {
                String strA013 = c4jc.A01();
                C24750yX.A0C(strA013);
                String strA014 = new C03L("\\d+").A01(strA013, "X");
                String strA015 = c28051Cd.A01();
                C24750yX.A0C(strA015);
                C18P.A0O().DBI("FB_SCOPED_PREF_KEY_FACTORY_CANNOT_FIND_CHILDPART", AbstractC10760Rg.A0x("Failed to get extension of child key:", strA014, " from parent:", new C03L("\\d+").A01(strA015, "X")));
            }
        }
        c48cEdit.Cph(c28051Cd);
        c48cEdit.putBoolean(c28051Cd3, true);
        c48cEdit.commit();
    }

    public C28051Cd A03(C28051Cd c28051Cd, String str) {
        C24750yX.A0G(str, 1);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        return A00(C1BN.A06(interfaceC90234Iy), c28051Cd, this, str, true);
    }

    public final C28051Cd A04(C28051Cd c28051Cd, String str) {
        return A05(c28051Cd, str, true);
    }

    public C28051Cd A05(C28051Cd c28051Cd, String str, boolean z) {
        C24750yX.A0G(c28051Cd, 0);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C24750yX.A0G(fbUserSessionA06, 0);
        C28051Cd c28051Cd2 = AbstractC28041Cc.A04;
        return A00(fbUserSessionA06, c28051Cd2, this, AbstractC10760Rg.A0Z(c28051Cd.A02(c28051Cd2), str), z);
    }

    public C28051Cd A06(C28051Cd c28051Cd, String str, boolean z) {
        C24750yX.A0G(c28051Cd, 0);
        C24750yX.A0G(str, 1);
        C4JC c4jcA06 = c28051Cd.A06(str);
        C24750yX.A0C(c4jcA06);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C28051Cd c28051CdA00 = ((C29071Hm) AbstractC29061Hl.A06(C1BN.A06(interfaceC90234Iy), 131496)).A00(str);
        A02((C28051Cd) c4jcA06, c28051CdA00, z);
        return c28051CdA00;
    }

    public C28051Cd A07(C28061Ce c28061Ce, String str) {
        C24750yX.A0G(c28061Ce, 0);
        String strA0Z = AbstractC10760Rg.A0Z(c28061Ce.A02(AbstractC28041Cc.A04), str);
        C28061Ce c28061Ce2 = AbstractC28041Cc.A0B;
        C18O.A1K(c28061Ce2, 0, strA0Z);
        C28061Ce c28061CeA06 = c28061Ce2.A06(strA0Z);
        C28051Cd c28051CdA00 = ((C676835d) C272118f.A01(131497)).A00(strA0Z);
        if (!A01().A06.contains(c28061CeA06) || ((C18P.A1Z(A01().A0B) && A01().A05.contains(c28061CeA06)) || ((C18P.A1Z(A01().A07) && A01().A01.contains(c28061CeA06)) || ((C18P.A1Z(A01().A08) && A01().A02.contains(c28061CeA06)) || ((C18P.A1Z(A01().A09) && A01().A03.contains(c28061CeA06)) || (C18P.A1Z(A01().A0A) && A01().A04.contains(c28061CeA06))))))) {
            A02(c28061CeA06, c28051CdA00, false);
            return c28051CdA00;
        }
        A02(c28051CdA00, c28061CeA06, false);
        return c28061CeA06;
    }
}
