package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FAz */
/* loaded from: classes7.dex */
public final class C32319FAz extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        return (((FbUserSessionImpl) ECJ.A0A(this.A00)).A04 || ((L77) C273418w.A0D(this.A01)).A08(AnonymousClass000.A00(0))) ? false : true;
    }
}
