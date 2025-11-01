package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.35F */
/* loaded from: classes2.dex */
public final class C35F extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        Integer numA0e = AbstractC18180ln.A0e(contextualFilter._value);
        if (numA0e != null) {
            int iIntValue = numA0e.intValue();
            if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
                String strA00 = interstitialTriggerContext.A00("thread_capabilities_long_array");
                if (strA00.length() != 0) {
                    List listA0w = C18O.A0w(strA00, ", ", 0);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA0w);
                    Iterator it = listA0w.iterator();
                    while (it.hasNext()) {
                        Long lA0g = AbstractC18180ln.A0g(AnonymousClass001.A0h(it));
                        C18N.A1R(arrayListA1R, lA0g != null ? lA0g.longValue() : 0L);
                    }
                    return Capabilities.A01.A03(AbstractC12100Xa.A19(arrayListA1R)).A00(iIntValue);
                }
            }
        }
        return false;
    }
}
