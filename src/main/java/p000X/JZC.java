package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes8.dex */
public final class JZC {
    public final Context A00;
    public final C48314Mz8 A01;
    public final FbSharedPreferences A02;
    public final Boolean A03;

    public JZC() {
        Context contextA00 = FbInjector.A00();
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        C48314Mz8 c48314Mz8 = (C48314Mz8) AbstractC272018e.A05(115402);
        Boolean bool = (Boolean) AbstractC272018e.A05(100726);
        this.A00 = contextA00;
        this.A02 = fbSharedPreferencesA0W;
        this.A01 = c48314Mz8;
        this.A03 = bool;
    }

    public C37431HqW A00(C0X0 c0x0, InterfaceC44456Kwy interfaceC44456Kwy) {
        if (!A01() || !A02()) {
            return null;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("target_app", 2);
        bundleA0G.putString("sdk_dialog_reason", this.A02.BGI(AbstractC40583JJz.A01, null));
        C37431HqW c37431HqW = new C37431HqW();
        c37431HqW.setArguments(bundleA0G);
        c37431HqW.A00 = interfaceC44456Kwy;
        c37431HqW.A0x(c0x0, null);
        return c37431HqW;
    }

    public boolean A01() throws PackageManager.NameNotFoundException {
        Class<JZC> cls;
        String str;
        C48314Mz8 c48314Mz8 = this.A01;
        C28051Cd c28051Cd = AbstractC40583JJz.A03;
        C0M4 c0m4 = c48314Mz8.A00;
        boolean z = false;
        int iAtr = C18N.A0Q(c0m4).Atr(c28051Cd, 0);
        if (iAtr == 5 || iAtr == 2) {
            cls = JZC.class;
            str = "Tos send accept state cached, dialog not required.";
        } else {
            z = true;
            if (iAtr != 4) {
                C50d c50dA00 = C50c.A00(this.A00);
                boolean z2 = c50dA00.A01;
                C18960nH.A0C(JZC.class, "Tos send accept state queried, dialog required = %b", AbstractC93744aC.A1a(z2));
                int i = z2 ? 4 : 5;
                String strA00 = AbstractC40451JEu.A00(c50dA00.A00);
                C48c c48cA0V = C18P.A0V(c0m4);
                c48cA0V.Ck8(c28051Cd, i);
                c48cA0V.CkF(AbstractC40583JJz.A01, strA00);
                c48cA0V.commit();
                return z2;
            }
            cls = JZC.class;
            str = "Tos send accept state cached, dialog required.";
        }
        C18960nH.A03(cls, str);
        return z;
    }

    public boolean A02() throws PackageManager.NameNotFoundException {
        if (!this.A03.booleanValue() && !this.A02.Ac7(AbstractC40583JJz.A00, false)) {
            return false;
        }
        C18960nH.A03(JZC.class, "Tos Acceptance Dialog enabled, running checks.");
        C48314Mz8 c48314Mz8 = this.A01;
        C28051Cd c28051Cd = AbstractC40583JJz.A02;
        C0M4 c0m4 = c48314Mz8.A00;
        int iAtr = C18N.A0Q(c0m4).Atr(c28051Cd, 0);
        if (iAtr == 3 || iAtr == 2) {
            C18960nH.A03(JZC.class, "Tos Explicit dialog state cached, dialog not required.");
            return false;
        }
        if (iAtr == 1) {
            C18960nH.A03(JZC.class, "Tos Explicit dialog state cached, refreshing cache.");
        }
        C50d c50dA00 = C50c.A00(this.A00);
        boolean z = c50dA00.A02;
        C18960nH.A0C(JZC.class, "Tos Explicit dialog state queried, dialog required = %b", AbstractC93744aC.A1a(z));
        int i = z ? 1 : 3;
        String strA00 = AbstractC40451JEu.A00(c50dA00.A00);
        C48c c48cA0V = C18P.A0V(c0m4);
        c48cA0V.Ck8(c28051Cd, i);
        c48cA0V.CkF(AbstractC40583JJz.A01, strA00);
        c48cA0V.commit();
        return z;
    }
}
