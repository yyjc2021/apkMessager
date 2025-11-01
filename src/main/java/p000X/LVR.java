package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCall;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LVR extends MOS implements OW3 {
    public C48086MtO A00;
    public C48336MzW A01;
    public C48425N4n A02;
    public RequestAutofillJSBridgeCall A03;
    public C47099McH A04;
    public C32895FeF A05;
    public C0M4 A06;
    public C0M4 A07;
    public InterfaceC76673fl A08;
    public C47168MdY A09;
    public N3V A0A;

    @Override // p000X.OW3
    public String Auo() {
        return "requestAutoFill";
    }

    @Override // p000X.OW3
    public void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        if (C18N.A1X(C1CO.A08(), 36313871178407809L)) {
            RequestAutofillJSBridgeCall requestAutofillJSBridgeCall = (RequestAutofillJSBridgeCall) businessExtensionJSBridgeCall;
            if (mot == null || mot.A00 == null || requestAutofillJSBridgeCall.A03("JS_BRIDGE_PAGE_ID") == null || C0C4.A04(requestAutofillJSBridgeCall.A06).toString() == null) {
                AbstractC48424N4m.A01(requestAutofillJSBridgeCall, C0RG.A0J);
            }
            C32895FeF c32895FeF = this.A05;
            Preconditions.checkNotNull(mot);
            c32895FeF.A00(fbUserSession, new C49174Nhy(fbUserSession, this, requestAutofillJSBridgeCall), mot.A00, (String) requestAutofillJSBridgeCall.A03("JS_BRIDGE_PAGE_ID"), C0C4.A04(requestAutofillJSBridgeCall.A06).toString());
        }
    }
}
