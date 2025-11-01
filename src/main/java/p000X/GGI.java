package p000X;

import android.view.View;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.RestrictNuxFragment;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GGI {
    public static final void A00(View view, E8N e8n, User user) {
        C24750yX.A0G(view, 0);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        if (interfaceC875145mA00.Baj()) {
            RestrictNuxFragment restrictNuxFragmentA00 = Cf8.A00(user);
            if (e8n != null) {
                restrictNuxFragmentA00.A00 = e8n;
            }
            interfaceC875145mA00.DA6(restrictNuxFragmentA00, C0RG.A01, AbstractC22351AkC.A00(186));
        }
    }
}
