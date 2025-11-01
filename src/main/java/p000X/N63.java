package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes9.dex */
public final class N63 {
    public static final QuickPromotionDefinition A00(Context context, FbUserSession fbUserSession, AbstractC120575mF abstractC120575mF) {
        C0NX c0nx;
        String str;
        AbstractC93764aE.A13(fbUserSession, context, abstractC120575mF);
        C271918d c271918dA00 = C271918d.A00(66216);
        Intent intentAu6 = abstractC120575mF.Au6(context, fbUserSession);
        if (intentAu6 != null) {
            if (!intentAu6.hasExtra("qp_definition")) {
                c0nx = (C0NX) c271918dA00.get();
                str = "threadlist_fragment_qp_banner_miss_key";
            } else {
                if (intentAu6.hasExtra("qp_trigger")) {
                    return (QuickPromotionDefinition) intentAu6.getParcelableExtra("qp_definition");
                }
                c0nx = (C0NX) c271918dA00.get();
                str = "threadlist_fragment_qp_banner_miss_trigger";
            }
            c0nx.ACl(str, 817898008).report();
        }
        return null;
    }
}
