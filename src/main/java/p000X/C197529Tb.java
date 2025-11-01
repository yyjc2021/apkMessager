package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.9Tb */
/* loaded from: classes5.dex */
public final class C197529Tb extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (!new C165737od(fbUserSessionA02).A00(EnumC165757of.A02)) {
            return false;
        }
        C24750yX.A0G(fbUserSessionA02, 0);
        return C18P.A0W().Ac7(((C29071Hm) C1C7.A05(fbUserSessionA02, 131496)).A00("odnc_defaulted_on"), false) && C18N.A1X(C1CO.A03(), 72342809931228328L);
    }
}
