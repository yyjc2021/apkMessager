package p000X;

import android.content.Context;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.meta.common.appcontext.AppContext;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class FCI extends AbstractC1519779e {
    public final Context A00 = AppContext.A01();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        Object next;
        C24750yX.A0G(contextualFilter, 1);
        Context context = this.A00;
        C24750yX.A0G(context, 0);
        context.getPackageName();
        Iterator it = AbstractC16250gj.A1H("FACEBOOK_ANDROID_NATIVE_RELEASE", "FACEBOOK_ANDROID_NATIVE_DEBUG").iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (GR2.A03(context, (String) next)) {
                break;
            }
        }
        return AnonymousClass001.A1S(next) == ECJ.A1b(contextualFilter);
    }
}
