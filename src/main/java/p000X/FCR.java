package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class FCR extends AbstractC1519779e {
    public final C273418w A00 = C273318u.A00(66756);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        Set<String> setKeySet = contextualFilter.extraData.keySet();
        int size = setKeySet.size();
        if (size != 0 && size <= 2) {
            Iterator<String> it = setKeySet.iterator();
            boolean z = true;
            while (it.hasNext()) {
                String strA00 = AbstractC33061bF.A00(AnonymousClass001.A0h(it));
                C0M4 c0m4 = this.A00.A00;
                C34214GCw c34214GCw = (C34214GCw) c0m4.get();
                C24750yX.A0F(strA00);
                try {
                } catch (InterruptedException | ExecutionException e) {
                    C18960nH.A0H("i18n_IntlRlxPromotedLanguageSwitchFilterPredicate", "Exception while checking if resources are cached.", e);
                    ((C34214GCw) c0m4.get()).A01(strA00);
                }
                if (!ECI.A1b(c34214GCw.A00(strA00))) {
                    ((C34214GCw) c0m4.get()).A01(strA00);
                    z = false;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }
}
