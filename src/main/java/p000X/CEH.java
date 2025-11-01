package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes6.dex */
public final class CEH extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        ((D9I) C273418w.A0D(this.A01)).A04(C0RG.A00, C0RG.A0N);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A03);
        CZS czs = (CZS) C273418w.A0D(this.A02);
        boolean zA1W = C18N.A1W(C273418w.A0B(czs.A01), AbstractC93754aD.A0a(czs.A04, C1DM.A6y));
        D9I d9i = (D9I) C273418w.A0D(this.A01);
        if (!zA1W) {
            d9i.A06("EB_UPSELL_QP_FILTER_FAILED");
            return zA1W;
        }
        d9i.A07("EB_UPSELL_QP_FILTER_PASSED");
        ((D9I) C273418w.A0D(this.A01)).A03();
        return zA1W;
    }
}
