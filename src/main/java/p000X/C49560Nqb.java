package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.Nqb */
/* loaded from: classes9.dex */
public final class C49560Nqb implements OWS {
    public C0M4 A00;
    public InterfaceC76673fl A01;

    @Override // p000X.OWS
    public String Az0() {
        return "ACTION_REPORT";
    }

    @Override // p000X.OWS
    public void BQS(Context context, Bundle bundle, Map map) {
        if (map.containsKey("url") && (map.get("url") instanceof String)) {
            String strA0t = AbstractC93744aC.A0t("screenshot_uri", map);
            String strA0t2 = AbstractC93744aC.A0t("html_source_uri", map);
            String strA0t3 = AbstractC93744aC.A0t("image_urls", map);
            String string = bundle != null ? bundle.getString("thread_id") : null;
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            C48641NDw c48641NDw = (C48641NDw) this.A00.get();
            N4N.A00(c48641NDw.A00, null, "ACTION_REPORT_START", false);
            ((Executor) c48641NDw.A02.get()).execute(new RunnableC50172OFg(fbUserSessionA0N, c48641NDw, strA0t, strA0t2, strA0t3, string));
        }
    }
}
