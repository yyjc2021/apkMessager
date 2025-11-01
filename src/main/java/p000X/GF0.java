package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GF0 {
    public static final void A00(Context context, FbUserSession fbUserSession, String str) {
        boolean zA1Y = AbstractC22357AkI.A1Y(str);
        LEO leo = new LEO("com.bloks.www.marketing.messages.optin", AbstractC93754aD.A0y(AbstractC76793hO.A00(201), "in_thread_banner_automation", C18N.A17("page_id", str)));
        LEM.A00(context, fbUserSession, new C45152LTs(zA1Y ? 1 : 0), (LEM) C272118f.A01(131715), leo, C05A.A0E());
    }
}
