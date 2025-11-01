package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.google.common.base.Platform;

/* renamed from: X.NhS, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49142NhS implements OW3 {
    @Override // p000X.OW3
    public String Auo() {
        return "requestCredentials";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        if (Platform.stringIsNullOrEmpty((String) businessExtensionJSBridgeCall.A03("JS_BRIDGE_PAGE_POLICY_URL"))) {
            AbstractC48424N4m.A01(businessExtensionJSBridgeCall, C0RG.A0j);
            return;
        }
        Bundle bundle = businessExtensionJSBridgeCall.A01;
        if (bundle == null || !bundle.containsKey("JS_BRIDGE_BROWSER_DISPLAY_HEIGHT_RATIO")) {
            return;
        }
        double d = bundle.getDouble("JS_BRIDGE_BROWSER_DISPLAY_HEIGHT_RATIO");
        if (d <= 0.0d || d >= 1.0d) {
            return;
        }
        Bundle bundleA09 = AbstractC44814L6t.A09(businessExtensionJSBridgeCall.AdQ());
        bundleA09.putParcelable("userInfo", null);
        businessExtensionJSBridgeCall.AH7(bundleA09);
    }
}
