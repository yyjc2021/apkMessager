package p000X;

import com.facebook.user.model.User;
import org.json.JSONObject;

/* renamed from: X.MXc */
/* loaded from: classes9.dex */
public final class C46938MXc {
    public C1Ae A00;
    public C273418w A01;
    public NH0 A02;
    public User A03;

    public final JSONObject A00(String str, String str2, String str3) {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("view_type", str);
        if (str2 != null) {
            jSONObjectA15.put("promise_id", str2);
        }
        if (str3 != null) {
            jSONObjectA15.put("sdk_version", str3);
        }
        NH0 nh0 = this.A02;
        C48215Mw4 c48215Mw4 = nh0.A09;
        if (c48215Mw4 != null) {
            jSONObjectA15.put("game_id", c48215Mw4.A0f);
        }
        jSONObjectA15.put("context_token_id", nh0.A0G);
        jSONObjectA15.put("game_session_id", nh0.A0K);
        User user = this.A03;
        if (user != null) {
            jSONObjectA15.put("user_id", user.A17);
        }
        C273418w.A0G(this.A01);
        jSONObjectA15.put("should_use_armadillo_custom_update_e2ee", NPR.A06());
        return jSONObjectA15;
    }
}
