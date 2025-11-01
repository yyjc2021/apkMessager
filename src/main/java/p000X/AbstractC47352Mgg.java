package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;

/* renamed from: X.Mgg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47352Mgg {
    public static final String A00(InterstitialTrigger interstitialTrigger, String str) {
        InterstitialTriggerContext interstitialTriggerContext;
        if (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null) {
            return null;
        }
        String strA00 = interstitialTriggerContext.A00("client_context_id");
        String strA002 = interstitialTriggerContext.A00("user_id");
        if (strA00.length() == 0 || strA002.length() == 0) {
            return null;
        }
        return AbstractC10760Rg.A12(str, "/", strA002, "/", strA00);
    }
}
