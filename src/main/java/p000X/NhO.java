package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browserextensions.ipc.HasCapabilityJSBridgeCall;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.google.common.base.Preconditions;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NhO implements OW3 {
    public Context A00;
    public C47671MmH A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    @Override // p000X.OW3
    public String Auo() {
        return "hasCapability";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) throws JSONException {
        HasCapabilityJSBridgeCall hasCapabilityJSBridgeCall = (HasCapabilityJSBridgeCall) businessExtensionJSBridgeCall;
        C47671MmH c47671MmH = this.A01;
        c47671MmH.A00 = hasCapabilityJSBridgeCall;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            JSONArray jSONArray = new JSONArray((String) hasCapabilityJSBridgeCall.A04("capabilities"));
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).equals("hasCamera")) {
                    PackageManager packageManager = this.A00.getPackageManager();
                    Preconditions.checkNotNull(packageManager);
                    jSONObjectA15.put("hasCamera", packageManager.hasSystemFeature(AbstractC165597oP.A00(47)));
                } else if (jSONArray.getString(i).equals("supportsPayments")) {
                    jSONObjectA15.put("supportsPayments", Boolean.valueOf(AnonymousClass001.A1S(hasCapabilityJSBridgeCall.A03("JS_BRIDGE_PAGE_POLICY_URL"))));
                }
            }
            HasCapabilityJSBridgeCall hasCapabilityJSBridgeCall2 = c47671MmH.A00;
            Bundle bundleA09 = AbstractC44814L6t.A09(hasCapabilityJSBridgeCall2.AdQ());
            AbstractC44814L6t.A13(bundleA09, jSONObjectA15, "callback_result");
            hasCapabilityJSBridgeCall2.AH7(bundleA09);
        } catch (JSONException e) {
            C18N.A0I(this.A02).softReport("HasCapabilityJSBridgeHandler", e);
        }
    }
}
