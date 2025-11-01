package p000X;

import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCU extends AbstractC1519779e {
    public final C273418w A00 = C273318u.A00(98706);

    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean z;
        C24750yX.A0G(contextualFilter, 1);
        GIN gin = (GIN) C273418w.A0D(this.A00);
        FbSharedPreferences fbSharedPreferences = gin.A01;
        if (fbSharedPreferences.AxM(GIN.A02, -1L) + 43200000 >= gin.A00.now()) {
            C28051Cd c28051Cd = GIN.A03;
            z = (!fbSharedPreferences.BRj(c28051Cd) ? TriState.UNSET : TriState.valueOf(C18N.A1W(fbSharedPreferences, c28051Cd))) == TriState.NO;
        }
        return z == ECJ.A1b(contextualFilter);
    }
}
