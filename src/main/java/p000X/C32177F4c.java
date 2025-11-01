package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* renamed from: X.F4c */
/* loaded from: classes7.dex */
public final class C32177F4c extends GSH {
    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        String strError;
        C24750yX.A0G(fbUserSession, 3);
        CallModel callModelA01 = AbstractC186988qx.A01(((C40561pr) C1C7.A02(null, fbUserSession, 68177)).A01());
        if (callModelA01 == null || callModelA01.inCallState != 2) {
            strError = GSH.error(FN3.A0B);
        } else {
            AbstractC272018e.A05(68444);
            C1929998q.A00(fbUserSession, FLG.A07.toString());
            strError = GSH.success(null);
        }
        return ECF.A18(strError);
    }
}
