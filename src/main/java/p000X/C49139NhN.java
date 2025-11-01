package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browserextensions.ipc.messengerplatform.GetContextJSBridgeCall;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.NhN */
/* loaded from: classes9.dex */
public final class C49139NhN implements OW3 {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.OW3
    public String Auo() {
        return "getContext";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        GetContextJSBridgeCall getContextJSBridgeCall = (GetContextJSBridgeCall) businessExtensionJSBridgeCall;
        AbstractC93754aD.A1K(getContextJSBridgeCall, fbUserSession);
        ThreadKey threadKeyA0T = ECG.A0T((String) getContextJSBridgeCall.A03("JS_BRIDGE_THREAD_KEY_STRING"));
        String strA0r = threadKeyA0T != null ? AbstractC165617oR.A0r(threadKeyA0T.A0w()) : null;
        Object objA03 = getContextJSBridgeCall.A03("JS_BRIDGE_PAGE_ID");
        String string = C0C4.A04(getContextJSBridgeCall.A06).toString();
        Object objA04 = getContextJSBridgeCall.A04("appID");
        Object objA0D = C273418w.A0D(this.A01);
        C47927Mqc c47927Mqc = new C47927Mqc(fbUserSession, getContextJSBridgeCall);
        C45412LdV c45412LdV = new C45412LdV();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA0r, "thread_id");
        C06T.A00(c06tA0Q, objA03, "page_id");
        C06T.A00(c06tA0Q, string, ECE.A00(503));
        C06T.A00(c06tA0Q, objA04, "app_id");
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c45412LdV).A00, "input");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C99824lL c99824lL = new C99824lL(c45412LdV);
        AbstractC93734aB.A1N(c99824lL, 606440390061697L);
        C1E6.A0D(new C45184LWe(objA0D, c47927Mqc, 8), c1obA02.A04(c99824lL));
    }
}
