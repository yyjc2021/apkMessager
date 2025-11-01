package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;

/* renamed from: X.Lzh */
/* loaded from: classes9.dex */
public final class C46412Lzh extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(quickPromotionDefinition, 0);
        C58462jc c58462jcA02 = quickPromotionDefinition.A02();
        if (!C24750yX.areEqual(c58462jcA02 != null ? c58462jcA02.A0t(123239026) : null, ConstantsKt.CAMERA_ID_BACK)) {
            List listA0t = AbstractC44814L6t.A0t(157, 118);
            if (interstitialTrigger == null || !listA0t.contains(Integer.valueOf(interstitialTrigger.A00))) {
                return false;
            }
        }
        return true;
    }
}
