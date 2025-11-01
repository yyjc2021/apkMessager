package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browserextensions.ipc.messengerplatform.permission.AskPermissionJSBridgeCall;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* renamed from: X.NhP, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49140NhP implements OW3 {
    public Context A00;
    public J6L A01;
    public HTL A02;
    public C1Ae A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    @Override // p000X.OW3
    public String Auo() {
        return "askPermission";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        AskPermissionJSBridgeCall askPermissionJSBridgeCall = (AskPermissionJSBridgeCall) businessExtensionJSBridgeCall;
        C24750yX.A0H(askPermissionJSBridgeCall, 0, fbUserSession);
        ThreadKey threadKeyA0T = ECG.A0T((String) askPermissionJSBridgeCall.A03("JS_BRIDGE_THREAD_KEY_STRING"));
        String strA0r = threadKeyA0T != null ? AbstractC165617oR.A0r(threadKeyA0T.A0w()) : null;
        Object objA03 = askPermissionJSBridgeCall.A03("JS_BRIDGE_PAGE_ID");
        String str = (String) askPermissionJSBridgeCall.A04("permission");
        MXC mxc = (MXC) C273418w.A0D(this.A05);
        List listA0y = AbstractC93744aC.A0y(str);
        C48096Mta c48096Mta = new C48096Mta(fbUserSession, askPermissionJSBridgeCall, this, str);
        C64352vo c64352voA00 = C64352vo.A00(29);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA0r, "thread_id");
        C06T.A00(c06tA0Q, objA03, "page_id");
        GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "params");
        c64352voA00.A04(listA0y, AbstractC22351AkC.A00(730));
        C273418w.A0G(mxc.A01);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        AbstractC93754aD.A1B(c84793wtA00, false);
        C1E6.A0D(new C45184LWe(mxc, c48096Mta, 6), c1obA02.A03(c84793wtA00));
    }
}
