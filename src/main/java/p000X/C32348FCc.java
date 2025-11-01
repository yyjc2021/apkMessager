package p000X;

import android.app.Activity;
import android.content.Intent;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.FCc */
/* loaded from: classes7.dex */
public final class C32348FCc extends AbstractC1519779e {
    public final C273418w A00 = AbstractC93734aB.A0Y();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        Activity activityA0C;
        Intent intent;
        String stringExtra;
        C24750yX.A0G(contextualFilter, 1);
        String str = contextualFilter._value;
        if (str != null && str.length() != 0 && (activityA0C = ((C1GO) C273418w.A0D(this.A00)).A0C()) != null && (intent = activityA0C.getIntent()) != null && intent.getExtras() != null && (stringExtra = activityA0C.getIntent().getStringExtra("trigger")) != null && stringExtra.length() != 0) {
            for (String str2 : AbstractC93764aE.A1M(contextualFilter._value, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) {
                if (stringExtra.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
