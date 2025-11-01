package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FD2 extends AbstractC1519779e {
    public final C273418w A00;
    public final Context A01;
    public final String A02;

    public FD2() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A02 = (String) AbstractC165607oQ.A13(contextA00, 66274);
        this.A00 = C18N.A0L();
    }

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String strA0c;
        Double dA0j;
        C24750yX.A0G(contextualFilter, 1);
        String str = this.A02;
        if (str != null && (strA0c = AnonymousClass001.A0c("key", contextualFilter.extraData)) != null && (dA0j = AbstractC18190lo.A0j(contextualFilter._value)) != null) {
            long jNow = C18P.A0P().now();
            long jAxM = C273418w.A0B(this.A00).AxM(C18O.A0K(C1YC.A09.A06(strA0c), str), -1L);
            if (jAxM != -1) {
                if (jAxM + (dA0j.doubleValue() * 1000.0d) < jNow) {
                }
            }
            return true;
        }
        return false;
    }
}
