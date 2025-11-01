package p000X;

import com.facebook.auth.usersession.FbUserSession;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class A21 {
    public final C273418w A00 = C273518x.A00(16436);

    public static final String A00(String str) {
        String string = null;
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(str);
                if (jSONObjectA18.has("ui_component")) {
                    string = jSONObjectA18.get("ui_component").toString();
                    return string;
                }
            } catch (Exception e) {
                C18960nH.A0Q("MarketplaceMessagingLogger", e, AbstractC10760Rg.A0a("Could not parse uiComponent from actionContentBlob for logging: ", str, '.'));
                return string;
            }
        }
        return null;
    }

    public final void A01(FbUserSession fbUserSession, Long l, Long l2) {
        C24750yX.A0G(fbUserSession, 1);
        if (l2 != null) {
            C273418w.A0E(this.A00).execute(new RunnableC21648AUu(fbUserSession, this, l2, l));
        }
    }

    public final void A02(Long l, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        C273418w.A0E(this.A00).execute(new ATF(l, str));
    }
}
