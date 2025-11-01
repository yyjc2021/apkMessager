package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* renamed from: X.F4d */
/* loaded from: classes7.dex */
public final class C32178F4d extends GSH {
    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 3);
        C1C7.A05(fbUserSession, 66124);
        String strA00 = AbstractC165597oP.A00(395);
        boolean z = true;
        if (((C49W) C1C7.A05(fbUserSession, 65713)).BV1()) {
            ((C8BY) C1C7.A05(fbUserSession, 66419)).A0e(1, strA00);
        } else {
            z = false;
        }
        return C2AA.A01(C35911H7b.A00, AbstractC76803hP.A0E(z));
    }
}
