package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FAx */
/* loaded from: classes7.dex */
public final class C32317FAx extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        C24750yX.A0G(contextualFilter, 1);
        C40351pV c40351pV = (C40351pV) C272118f.A01(68117);
        C271918d c271918dA0W = ECF.A0W(this.A00.A00.A00, 16689);
        int i = Integer.parseInt(contextualFilter._value);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A01);
        if (c40351pV.A03()) {
            return (((C40321pS) c271918dA0W.get()).A08(i) && ((C40321pS) c271918dA0W.get()).A09(i)) ? false : true;
        }
        return false;
    }
}
