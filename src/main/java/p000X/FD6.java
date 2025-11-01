package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FD6 extends AbstractC1519779e {
    public final C273418w A00;
    public final Context A01;
    public final String A02;

    public FD6() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A02 = (String) AbstractC165607oQ.A13(contextA00, 66274);
        this.A00 = C18N.A0L();
    }

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str = this.A02;
        if (str == null) {
            return false;
        }
        return ECG.A1Z(C273418w.A0B(this.A00), C18O.A0K(C1YC.A0w, str));
    }
}
