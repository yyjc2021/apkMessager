package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCv */
/* loaded from: classes7.dex */
public final class C32367FCv extends AbstractC1519779e {
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = AbstractC93734aB.A0d();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        String str = contextualFilter._value;
        if (str != null && str.length() != 0) {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A01);
            C28061Ce c28061Ce = C1DM.A6V;
            C0M4 c0m4 = this.A00.A00;
            long jAxM = fbSharedPreferencesA0B.AxM(c28061Ce, C18P.A0F(c0m4));
            if (C18P.A0F(c0m4) - jAxM > Long.parseLong(contextualFilter._value) * 60000) {
                return true;
            }
        }
        return false;
    }
}
