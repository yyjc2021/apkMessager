package p000X;

import android.content.Context;
import android.os.PowerManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.9TY */
/* loaded from: classes5.dex */
public final class C9TY extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        Object systemService = ((Context) C273418w.A0D(this.A01)).getSystemService("power");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isIgnoringBatteryOptimizations(((Context) C273418w.A0D(this.A01)).getPackageName()) == Boolean.parseBoolean(contextualFilter._value);
    }
}
