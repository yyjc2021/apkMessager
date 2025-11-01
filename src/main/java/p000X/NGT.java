package p000X;

import android.app.Activity;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NGT {
    public InterstitialTrigger A00;
    public QuickPromotionDefinition A01;
    public boolean A02;
    public final Set A04 = AbstractC165607oQ.A1B();
    public final Map A03 = C18N.A10();

    public static final void A00(NGT ngt) {
        Iterator it = ngt.A04.iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
            it.remove();
        }
        ngt.A03.clear();
    }

    public final synchronized void A01() {
        this.A01 = null;
        A00(this);
        this.A00 = null;
        this.A02 = false;
    }

    public final synchronized void A02(Activity activity) {
        C24750yX.A0G(activity, 0);
        this.A04.add(activity);
    }

    public final synchronized void A03(QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(quickPromotionDefinition, 0);
        QuickPromotionDefinition quickPromotionDefinition2 = this.A01;
        if (quickPromotionDefinition2 != null) {
            Map map = this.A03;
            if (!map.containsKey(quickPromotionDefinition2._promotionId) && !map.containsKey(quickPromotionDefinition._promotionId) && !C24750yX.areEqual(quickPromotionDefinition2._promotionId, quickPromotionDefinition._promotionId)) {
                map.put(quickPromotionDefinition2._promotionId, quickPromotionDefinition);
            }
        }
        this.A01 = quickPromotionDefinition;
    }
}
