package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.google.common.base.Platform;

/* renamed from: X.NhQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49141NhQ implements OW3 {
    @Override // p000X.OW3
    public String Auo() {
        return "getUserID";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        String str = (String) businessExtensionJSBridgeCall.A03("JS_BRIDGE_ASID");
        String str2 = (String) businessExtensionJSBridgeCall.A03("JS_BRIDGE_PSID");
        if (Platform.stringIsNullOrEmpty(str2)) {
            AbstractC48424N4m.A01(businessExtensionJSBridgeCall, C0RG.A1G);
            return;
        }
        Bundle bundleA09 = AbstractC44814L6t.A09(businessExtensionJSBridgeCall.AdQ());
        bundleA09.putString("asid", str);
        bundleA09.putString("psid", str2);
        businessExtensionJSBridgeCall.AH7(bundleA09);
    }
}
