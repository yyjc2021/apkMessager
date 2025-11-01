package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.5no */
/* loaded from: classes4.dex */
public final class C121465no implements InterfaceC163827l7 {
    @Override // p000X.InterfaceC163827l7
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        C24750yX.A0G(c119195jf, 0);
        C24750yX.A0G(c121415nj, 1);
        C121245nS c121245nS = c121415nj.A0H;
        QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
        int iIntValue = c121245nS.A00(quickPromotionDefinition._promotionId).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return new C124745u3(null, null, null, null, "Promotion set to Force Off", null, false, true, false);
            }
            if (!quickPromotionDefinition.A04) {
                return AbstractC124735u2.A00();
            }
        }
        return new C124745u3(null, null, null, null, null, null, true, true, false);
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "client_force_pass";
    }
}
