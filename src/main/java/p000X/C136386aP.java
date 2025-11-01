package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.6aP */
/* loaded from: classes4.dex */
public final class C136386aP {
    public final C273418w A00 = C273518x.A00(131098);
    public final C273418w A01 = C273318u.A00(66216);

    public final QuickPromotionDefinition A00(Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger) {
        AbstractC120575mF abstractC120575mF;
        C0NX c0nx;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
        if ((interstitialTriggerContext != null && Boolean.parseBoolean((String) interstitialTriggerContext.A00.getOrDefault("thread_is_chat_entity", "false"))) || (abstractC120575mF = (AbstractC120575mF) ((C58342jQ) this.A00.A00.get()).A0T(fbUserSession, interstitialTrigger, C119395k1.class)) == null) {
            return null;
        }
        Intent intentAu6 = abstractC120575mF.Au6(context, fbUserSession);
        if (intentAu6 == null) {
            c0nx = (C0NX) C273418w.A0D(this.A01);
            str = "threadview_messages_fragment_qp_banner_null_intent";
        } else {
            String strA00 = AbstractC44809L6o.A00(67);
            if (intentAu6.hasExtra(strA00)) {
                Bundle extras = intentAu6.getExtras();
                Object obj = extras != null ? extras.get(strA00) : null;
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.quickpromotion.model.QuickPromotionDefinition");
                return (QuickPromotionDefinition) obj;
            }
            c0nx = (C0NX) C273418w.A0D(this.A01);
            str = "threadview_messages_fragment_qp_banner_miss_key";
        }
        c0nx.ACl(str, 817898008).report();
        return null;
    }
}
