package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FBE extends AbstractC1519779e {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        Account[] accountsByType = ((AccountManager) C273418w.A0D(this.A02)).getAccountsByType(AbstractC44809L6o.A00(19));
        C24750yX.A0C(accountsByType);
        return (AnonymousClass001.A1O(accountsByType.length) ^ true) == ECJ.A1b(contextualFilter);
    }
}
