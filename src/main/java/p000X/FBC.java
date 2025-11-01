package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class FBC extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws ExecutionException, InterruptedException {
        InterstitialTriggerContext interstitialTriggerContext;
        if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            String strA00 = interstitialTriggerContext.A00("current_page_id");
            FbUserSession fbUserSession = C19p.A07;
            try {
                Object obj = ((C32872Fdk) C273418w.A0D(this.A01)).A00(C273418w.A04(this.A02), strA00).get();
                if (obj != null && (obj.equals("MID_FLOW_2") || obj.equals("MID_FLOW_3"))) {
                    return true;
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return false;
    }
}
