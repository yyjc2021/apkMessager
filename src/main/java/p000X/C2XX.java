package p000X;

import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import java.util.Map;

/* renamed from: X.2XX */
/* loaded from: classes2.dex */
public final class C2XX extends C4ED {
    @Override // p000X.C4ED
    public String A00() {
        return "messenger_friending_content_interpolation_available";
    }

    @Override // p000X.C4ED
    public boolean A01(Boolean bool, Long l, String str, Map map) {
        String strA00;
        int i;
        if (bool == null) {
            return false;
        }
        boolean zBooleanValue = bool.booleanValue();
        InterstitialTriggerContext interstitialTriggerContext = AbstractC140736iB.A00;
        if (interstitialTriggerContext == null) {
            return false;
        }
        if (zBooleanValue) {
            strA00 = interstitialTriggerContext.A00(AbstractC165597oP.A00(545));
            i = 544;
        } else {
            strA00 = interstitialTriggerContext.A00(AbstractC165597oP.A00(543));
            i = 542;
        }
        return strA00.length() > 0 && interstitialTriggerContext.A00(AbstractC165597oP.A00(i)).length() > 0;
    }
}
