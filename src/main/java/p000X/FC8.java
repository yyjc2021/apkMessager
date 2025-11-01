package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class FC8 extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        Set<String> setKeySet = contextualFilter.extraData.keySet();
        ArrayList arrayListA1S = AnonymousClass177.A1S(setKeySet);
        Iterator<String> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(C24750yX.A04(AnonymousClass001.A0h(it)));
        }
        Set setA0x = AbstractC12100Xa.A0x(arrayListA1S);
        if (!setA0x.isEmpty() && interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            String strA00 = interstitialTriggerContext.A00("post_attachment_style_list");
            if (strA00.length() != 0) {
                List listA0w = C18O.A0w(strA00, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0w);
                Iterator it2 = listA0w.iterator();
                while (it2.hasNext()) {
                    arrayListA1S2.add(C24750yX.A04(AbstractC93744aC.A0r(AnonymousClass001.A0h(it2))));
                }
                if ((arrayListA1S2 instanceof Collection) && arrayListA1S2.isEmpty()) {
                    return false;
                }
                Iterator it3 = arrayListA1S2.iterator();
                while (it3.hasNext()) {
                    if (setA0x.contains(it3.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
