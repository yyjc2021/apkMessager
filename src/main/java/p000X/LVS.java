package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.businessextension.jscalls.SaveAutofillDataJSBridgeCall;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LVS extends MOS implements OW3 {
    public MTH A00;
    public C48336MzW A01;
    public C48425N4n A02;
    public SaveAutofillDataJSBridgeCall A03;
    public C47099McH A04;
    public C32895FeF A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public InterfaceC76673fl A09;
    public C47168MdY A0A;
    public N3V A0B;
    public MQU A0C;
    public User A0D;

    @Override // p000X.OW3
    public String Auo() {
        return "saveAutofillData";
    }

    @Override // p000X.OW3
    public void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        if (C18N.A1X(C1CO.A08(), 36313871178473346L)) {
            SaveAutofillDataJSBridgeCall saveAutofillDataJSBridgeCall = (SaveAutofillDataJSBridgeCall) businessExtensionJSBridgeCall;
            if (mot == null || mot.A00 == null || saveAutofillDataJSBridgeCall.A03("JS_BRIDGE_PAGE_ID") == null || C0C4.A04(saveAutofillDataJSBridgeCall.A06).toString() == null) {
                AbstractC48424N4m.A01(saveAutofillDataJSBridgeCall, C0RG.A0J);
            }
            C32895FeF c32895FeF = this.A05;
            Preconditions.checkNotNull(mot);
            c32895FeF.A00(fbUserSession, new C49175Nhz(fbUserSession, this, saveAutofillDataJSBridgeCall), mot.A00, (String) saveAutofillDataJSBridgeCall.A03("JS_BRIDGE_PAGE_ID"), C0C4.A04(saveAutofillDataJSBridgeCall.A06).toString());
        }
    }
}
