package p000X;

import android.app.KeyguardManager;
import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.android.gms.common.GoogleApiAvailability;

/* renamed from: X.Lzk */
/* loaded from: classes9.dex */
public final class C46415Lzk extends AbstractC1519779e {
    public final Context A00 = FbInjector.A00();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        Context context = this.A00;
        int iA00 = AbstractC44810L6p.A00(context, googleApiAvailability);
        if (iA00 != 0 && iA00 != 2) {
            return false;
        }
        Object systemService = context.getSystemService("keyguard");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        return ((KeyguardManager) systemService).isDeviceSecure();
    }
}
