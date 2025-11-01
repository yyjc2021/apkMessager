package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browserextensions.ipc.messengerplatform.permission.GetGrantedPermissionsJSBridgeCall;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.NhM */
/* loaded from: classes9.dex */
public final class C49138NhM implements OW3 {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.OW3
    public String Auo() {
        return "getGrantedPermissions";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        GetGrantedPermissionsJSBridgeCall getGrantedPermissionsJSBridgeCall = (GetGrantedPermissionsJSBridgeCall) businessExtensionJSBridgeCall;
        AbstractC93754aD.A1K(getGrantedPermissionsJSBridgeCall, fbUserSession);
        ThreadKey threadKeyA0T = ECG.A0T((String) getGrantedPermissionsJSBridgeCall.A03("JS_BRIDGE_THREAD_KEY_STRING"));
        String strA0r = threadKeyA0T != null ? AbstractC165617oR.A0r(threadKeyA0T.A0w()) : null;
        Object objA03 = getGrantedPermissionsJSBridgeCall.A03("JS_BRIDGE_PAGE_ID");
        MXC mxc = (MXC) C273418w.A0D(this.A01);
        C47926Mqb c47926Mqb = new C47926Mqb(fbUserSession, getGrantedPermissionsJSBridgeCall);
        C64352vo c64352voA00 = C64352vo.A00(30);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA0r, "thread_id");
        C06T.A00(c06tA0Q, objA03, "page_id");
        GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "params");
        C273418w.A0G(mxc.A01);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        AbstractC93754aD.A1B(c84793wtA00, false);
        C1E6.A0D(new C45184LWe(mxc, c47926Mqb, 7), c1obA02.A03(c84793wtA00));
    }
}
