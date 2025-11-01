package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FB6 extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ECJ.A0A(this.A00);
        return ((C34162G9z) C273418w.A0D(this.A01)).A00(fbUserSessionImpl.A04 ? null : fbUserSessionImpl.A00).A05 == ECJ.A1b(contextualFilter);
    }
}
