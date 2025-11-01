package p000X;

import android.os.Bundle;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class G6Q {
    public final Bundle A00(String str) throws JSONException {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("app_id", "com.bloks.www.fxcal.link.async");
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        jSONObjectA15.put("flow", AbstractC93734aB.A1B(locale, str));
        jSONObjectA15.put(AbstractC93724aA.A00(1293), "linking_flow_initiated");
        jSONObjectA15.put("requested_screen_component_type", "2");
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("server_params", jSONObjectA15);
        bundleA0G.putSerializable("params", ECI.A15("params", jSONObjectA152.toString()));
        return bundleA0G;
    }
}
