package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1iW */
/* loaded from: classes2.dex */
public final class C36881iW {
    public final C0M4 A01 = new C271818c(65663);
    public final C0M4 A03 = new C271818c(131160);
    public final C0M4 A00 = C273518x.A00(131090);
    public final Map A05 = new HashMap();
    public final Map A06 = new HashMap();
    public final C36891iX A02 = new C36891iX();
    public final C0M4 A04 = new C271818c(66262);

    public static C28051Cd A00(FbUserSession fbUserSession, C1O2 c1o2) {
        if (c1o2 != C1O2.DIALTONE) {
            return C18O.A0N().A00();
        }
        AnonymousClass498 anonymousClass498 = (AnonymousClass498) AbstractC272018e.A05(69207);
        C24750yX.A0G(fbUserSession, 0);
        C29051Hk c29051Hk = (C29051Hk) C273418w.A0D(anonymousClass498.A00);
        C4JC c4jc = (C4JC) AnonymousClass498.A0F.getValue();
        C24750yX.A0G(c4jc, 1);
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        return C29051Hk.A00(fbUserSession, c28051Cd, c29051Hk, AbstractC10760Rg.A0Z(c4jc.A02(c28051Cd), "clearable/"), true);
    }

    public static C28051Cd A01(C1O2 c1o2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        return A00(C1BN.A06(interfaceC90234Iy), c1o2);
    }

    public static C1O2 A02() {
        return AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317));
    }

    public static ImmutableList A03(C36881iW c36881iW, String str) {
        Map map = c36881iW.A06;
        if (map.containsKey(str)) {
            return ImmutableList.copyOf((Collection) map.get(str));
        }
        try {
            ImmutableList immutableList = AbstractC85673ys.A00(str).A00;
            if (map.size() < 20) {
                map.put(str, immutableList);
                return immutableList;
            }
            C18960nH.A03(C36881iW.class, "Too many cached deserialized rewrite rules.");
            return immutableList;
        } catch (IOException e) {
            C18960nH.A08(C36881iW.class, "Error deserializing backup rewrite rules: %s", e, e.getMessage());
            return ImmutableList.m410of();
        }
    }

    @NeverInline
    public static String A04(C0M4 c0m4) {
        return ((C36881iW) c0m4.get()).A09(A02());
    }

    public long A05(C1O2 c1o2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((FbSharedPreferences) this.A01.get()).AxM((C28051Cd) A01(c1o2).A06("last_time_checked"), 0L);
    }

    public String A06() {
        return A09(A02());
    }

    public String A07() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(A02()).A06("eligibility_hash");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).BGH(c28051Cd);
    }

    public String A08() {
        C1BN.A0B();
        return A0D(A02());
    }

    public String A09(C1O2 c1o2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(c1o2).A06("carrier_id");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
    }

    public String A0A(C1O2 c1o2) {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(c1o2).A06("carrier_id");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
    }

    public String A0B(C1O2 c1o2) {
        return C19F.A03(C18N.A0S(A01(c1o2), "carrier_logo_url"), C18N.A0Q(this.A01));
    }

    public String A0C(C1O2 c1o2) {
        if (!((C4BJ) this.A04.get()).BYw()) {
            C0M4 c0m4 = this.A00;
            if (C18N.A1X(C18N.A0N(c0m4), 2324153867840805094L)) {
                return C18N.A1X(C18N.A0N(c0m4), 18310858627176679L) ? C18N.A0v(C18N.A0N(c0m4), 18873808580642580L) : "664c0faaac849cb891d0a261fbb72a12";
            }
        }
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(c1o2).A06("eligibility_hash");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).BGH(c28051Cd);
    }

    public String A0D(C1O2 c1o2) {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(c1o2).A06("product_alias");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
    }

    public String A0E(C1O2 c1o2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A00(fbUserSessionA06, c1o2).A06("fast_hash");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
    }

    public String A0F(C1O2 c1o2) {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(c1o2).A06("token_hash");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
    }

    public String A0G(C1O2 c1o2, String str) {
        return C18N.A0Q(this.A01).BGI(C18N.A0S(A01(c1o2), AbstractC93724aA.A00(131)), str);
    }

    public String A0H(C1O2 c1o2, String str) {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(c1o2).A06("reg_status");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, str);
    }

    public String A0I(C1O2 c1o2, String str) {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(c1o2).A06("current_zero_rating_status");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, str);
    }

    public String A0J(C1O2 c1o2, String str) {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01.get();
        C28051Cd c28051Cd = (C28051Cd) A01(c1o2).A06("unregistered_reason");
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) fbSharedPreferences).A3Y(c28051Cd, str);
    }

    public void A0K(C1O2 c1o2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        long jNow = ((InterfaceC17960lN) this.A03.get()).now();
        C48c c48cEdit = ((FbSharedPreferences) this.A01.get()).edit();
        c48cEdit.CkB((C28051Cd) A01(c1o2).A06("last_time_checked"), jNow);
        c48cEdit.commit();
    }

    public void A0L(C1O2 c1o2, String str) {
        C48c c48cEdit = ((FbSharedPreferences) this.A01.get()).edit();
        c48cEdit.CkF((C28051Cd) A01(c1o2).A06("current_zero_rating_status"), str);
        c48cEdit.commit();
    }

    public boolean A0M(C1O2 c1o2) {
        return ((FbSharedPreferences) this.A01.get()).BRj((C28051Cd) A01(c1o2).A06("backup_rewrite_rules"));
    }
}
