package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Myb */
/* loaded from: classes9.dex */
public final class C48284Myb {
    public final C0K4 A00 = AnonymousClass016.A01(OOE.A00);

    public final boolean A00(C121295nX c121295nX, C119195jf c119195jf, boolean z) {
        boolean z2;
        InterfaceC162767jK interfaceC162767jK;
        String str;
        C24750yX.A0G(c119195jf, 0);
        if (!z) {
            QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
            boolean zContains = quickPromotionDefinition.A01.contains(QuickPromotionDefinition.Attribute.A03);
            String str2 = quickPromotionDefinition._promotionId;
            if (zContains) {
                interfaceC162767jK = null;
                str = "client_nux_simple_pacing";
            } else {
                C24750yX.A0G(str2, 0);
                C46851MSv c46851MSv = (C46851MSv) this.A00.getValue();
                synchronized (c46851MSv) {
                    long jNow = c46851MSv.A02.now();
                    long j = c46851MSv.A01;
                    if (j == 0 || jNow > j + c46851MSv.A00) {
                        c46851MSv.A01 = jNow;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                interfaceC162767jK = null;
                str = "client_nux_simple_pacing";
                if (!z2) {
                    c121295nX.A01(null, str2, "client_nux_simple_pacing", null, false);
                    C18960nH.A0E("NuxSimplePacer", "Nux simple pacing in cooldown");
                    return false;
                }
            }
            c121295nX.A01(interfaceC162767jK, str2, str, interfaceC162767jK, true);
        }
        return true;
    }
}
