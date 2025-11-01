package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes6.dex */
public final class CEI extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        ((D9I) C273418w.A0D(this.A02)).A04(C0RG.A0C, C0RG.A0u);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A04);
        CZS czs = (CZS) C273418w.A0D(this.A03);
        boolean zAc7 = C273418w.A0B(czs.A01).Ac7(AbstractC93754aD.A0a(czs.A04, C1DM.A71), false);
        if (!zAc7) {
            ((D9I) C273418w.A0D(this.A02)).A06("LOW_DISKSPACE_QP_FILTER_FAILED");
            return zAc7;
        }
        AbstractC165617oR.A19(this.A01, fbUserSessionA04, 0);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320661524136609L);
        D9I d9i = (D9I) C273418w.A0D(this.A02);
        if (zA1X) {
            d9i.A06("LOW_DISKSPACE_QP_FILTER_PASSED_FORCE_SKIP");
            ((CZS) C273418w.A0D(this.A03)).A02();
            return false;
        }
        d9i.A07("LOW_DISKSPACE_QP_FILTER_PASSED");
        ((D9I) C273418w.A0D(this.A02)).A03();
        return zAc7;
    }
}
