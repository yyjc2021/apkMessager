package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1qE */
/* loaded from: classes2.dex */
public final class C40691qE {
    public final C0M4 A00 = new C271818c(65663);
    public final C0M4 A01 = new C271818c(16702);
    public final C0M4 A03 = new C271818c(32772);
    public final C0M4 A02 = new C271818c(32773);

    public void A00() {
        C77523it c77523it = (C77523it) this.A03.get();
        C1BN.A0B();
        C77533iu c77533iu = c77523it.A03;
        synchronized (c77533iu) {
            C77523it c77523it2 = c77533iu.A01;
            C28991He c28991HeA0N = C18O.A0N();
            C0M4 c0m4 = c77523it2.A02;
            if (C18O.A06(C18N.A0Q(c0m4), C18N.A0T(c28991HeA0N.A0l)) < C18P.A0D(c77523it2.A01)) {
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                C0K4 c0k4 = c28991HeA0N.A0m;
                C18O.A1H(C18P.A0V(c0m4), C18N.A0T(c0k4), C18N.A05(fbSharedPreferencesA0Q, C18N.A0T(c0k4)));
            }
        }
    }

    public void A01(String str) {
        if (A06(str)) {
            C77553iw c77553iw = ((C77543iv) this.A02.get()).A01;
            synchronized (c77553iw) {
                Map map = c77553iw.A00;
                if (map.containsKey(str)) {
                    C28051Cd c28051CdA0S = C18N.A0S(C18O.A0N().A00().A06("count/"), str);
                    C77543iv c77543iv = c77553iw.A01;
                    C0M4 c0m4 = c77543iv.A00;
                    int iAtr = C18N.A0Q(c0m4).Atr(c28051CdA0S, 0);
                    C48c c48cA0V = C18P.A0V(c0m4);
                    int i = iAtr + 1;
                    c48cA0V.Ck8(c28051CdA0S, i);
                    c48cA0V.commit();
                    if (i >= ((Integer) map.get(str)).intValue()) {
                        c77543iv.A01(str, false);
                    }
                }
            }
        }
    }

    public boolean A02() {
        if (A05("autoflex_enable_upsell") || !C18P.A1Q(114732)) {
            return false;
        }
        return A05("zero_balance_auto_switch");
    }

    public boolean A03() {
        return A05("product_free_messenger") || A05("product_semi_free_messenger");
    }

    public boolean A04(FbUserSession fbUserSession, String str) {
        this.A00.get();
        if (!((C41771sF) this.A01.get()).A0R(fbUserSession, str)) {
            return false;
        }
        if (str.equals("manual_switcher_mode")) {
            return !A06("zero_state");
        }
        return true;
    }

    public boolean A05(String str) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        return A04(C1BN.A06(interfaceC90234Iy), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A06(String str) {
        if (!A05(str)) {
            return false;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (A03()) {
            C0M4 c0m4 = this.A03;
            if (((C77523it) c0m4.get()).A03.A00.contains(str)) {
                C77523it c77523it = (C77523it) c0m4.get();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (!mobileConfigUnsafeContext.Ac4(36314077336772679L)) {
                    return C77523it.A00(c77523it);
                }
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36314077336969288L);
                boolean zA00 = ((C64592wF) c77523it.A00.get()).A00();
                if (!zAc4) {
                    return zA00;
                }
                if (!zA00 || !C77523it.A00(c77523it)) {
                    return false;
                }
            } else {
                C77543iv c77543iv = (C77543iv) this.A02.get();
                C77543iv.A00(c77543iv);
                C28051Cd c28051CdA01 = ((C28991He) AbstractC272018e.A05(69206)).A01(str);
                Map map = c77543iv.A02;
                if (map.containsKey(c28051CdA01)) {
                    return ((Boolean) map.get(c28051CdA01)).booleanValue();
                }
            }
        }
        return true;
    }

    public boolean A07(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (A05(AnonymousClass001.A0h(it))) {
                return true;
            }
        }
        return false;
    }
}
