package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.NhU */
/* loaded from: classes9.dex */
public final class C49144NhU implements OW3 {
    @Override // p000X.OW3
    public String Auo() {
        return "getSupportedFeatures";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) throws JSONException {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(businessExtensionJSBridgeCall);
        arrayListA19.add("sharing_broadcast");
        arrayListA19.add("permissions");
        arrayListA19.add("context");
        arrayListA19.add("sharing_direct");
        arrayListA19.add("sharing_open_graph");
        arrayListA19.add("sharing_media_template");
        String str = (String) businessExtensionJSBridgeCall.A03("JS_BRIDGE_PAGE_POLICY_URL");
        if (str != null && str.length() != 0) {
            arrayListA19.add("payments");
        }
        Bundle bundleA09 = AbstractC44814L6t.A09(businessExtensionJSBridgeCall.AdQ());
        try {
            JSONArray jSONArray = new JSONArray((Collection) arrayListA19);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("supported_features", jSONArray);
            AbstractC44814L6t.A13(bundleA09, jSONObjectA15, "callback_result");
        } catch (JSONException e) {
            C18960nH.A0Q("getSupportedFeatures", e, "Exception serializing return params!");
        }
        businessExtensionJSBridgeCall.AH7(bundleA09);
    }
}
