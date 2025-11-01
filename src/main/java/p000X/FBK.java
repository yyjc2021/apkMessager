package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class FBK extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        C24750yX.A0G(contextualFilter, 1);
        FbUserSession fbUserSession = C19p.A07;
        if (((InterfaceC76423fI) C273418w.A0D(this.A02)).BZq(((FbUserSessionImpl) C273418w.A04(this.A04)).A00)) {
            C273418w.A0G(this.A01);
            G30 g30 = (G30) C273418w.A0D(this.A03);
            C34318GHy c34318GHy = (C34318GHy) AbstractC272018e.A05(98652);
            User userAwz = ((C4BJ) C273418w.A0D(g30.A01)).Awz();
            if (userAwz == null || (str = userAwz.A17) == null || !C273418w.A0B(g30.A00).Ac7(C18O.A0K(c34318GHy.A00, str), false) || !(!g30.A03)) {
                return ECJ.A1b(contextualFilter);
            }
        }
        return !ECJ.A1b(contextualFilter);
    }
}
