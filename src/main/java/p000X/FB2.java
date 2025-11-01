package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class FB2 extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        InterstitialTriggerContext interstitialTriggerContext;
        User userA0f;
        C24750yX.A0G(contextualFilter, 1);
        try {
            float f = Float.parseFloat(contextualFilter._value);
            if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA04 = C273418w.A04(this.A01);
                String strA00 = interstitialTriggerContext.A00("thread_type");
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if ("ONE_TO_ONE".equals(strA00)) {
                    arrayListA0t.add(interstitialTriggerContext.A00("target_user_id"));
                } else if ("GROUP".equals(strA00)) {
                    try {
                        ThreadSummary threadSummaryA0p = ECF.A0p(ECH.A0M(interstitialTriggerContext.A00("thread_id")), AbstractC165617oR.A0m(this.A00, fbUserSessionA04, 16671));
                        if (threadSummaryA0p != null) {
                            C4GG c4ggA0e = C18N.A0e(threadSummaryA0p.A1B);
                            while (c4ggA0e.hasNext()) {
                                String str = C2NN.A00(ECH.A0O(c4ggA0e)).f3830id;
                                C24750yX.A0C(str);
                                arrayListA0t.add(str);
                            }
                        }
                    } catch (NullPointerException | NumberFormatException unused) {
                    }
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                C48332Ba c48332Ba = (C48332Ba) AbstractC165617oR.A0m(this.A00, fbUserSessionA04, 65744);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    float f2 = 0.0f;
                    if (strA0h != null && (userA0f = ECI.A0f(c48332Ba, strA0h)) != null) {
                        f2 = userA0f.A0A;
                    }
                    mapA0w.put(strA0h, Float.valueOf(f2));
                }
                Iterator itA10 = AnonymousClass001.A10(mapA0w);
                while (itA10.hasNext()) {
                    if (((Number) C18P.A0g(itA10)).floatValue() >= f) {
                        return true;
                    }
                }
            }
        } catch (NumberFormatException unused2) {
        }
        return false;
    }
}
