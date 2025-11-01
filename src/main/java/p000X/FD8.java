package p000X;

import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FD8 extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    private final boolean A00() {
        return ((BubblesSettingsManager) C273418w.A0D(this.A02)).A00() != 0;
    }

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A03);
        return contextualFilter._value.length() != 0 && !(((C48202Ak) C273418w.A0D(this.A01)).A01() && Build.VERSION.SDK_INT >= 29 && A00()) && ECJ.A1P(this.A00, 98399) == ECJ.A1b(contextualFilter);
    }
}
