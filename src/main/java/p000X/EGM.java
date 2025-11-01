package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.mapbox.mapboxsdk.BuildConfig;

/* loaded from: classes7.dex */
public abstract class EGM extends AbstractC1519779e {
    public final C27661Am A00;
    public final C51V A01;

    public EGM(C27661Am c27661Am, C51V c51v) {
        C18P.A1I(c27661Am, c51v);
        this.A00 = c27661Am;
        this.A01 = c51v;
    }

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return A04(this.A01.compare(BuildConfig.VERSION_NAME, contextualFilter._value));
    }

    public boolean A04(int i) {
        return ECH.A1Z(i);
    }
}
