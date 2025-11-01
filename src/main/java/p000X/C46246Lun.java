package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.psi.util.PsiUtil;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Lun */
/* loaded from: classes9.dex */
public final class C46246Lun extends GSH {
    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        String strOptString = jSONObject != null ? jSONObject.optString("query", "") : "";
        String strOptString2 = jSONObject != null ? jSONObject.optString("contact_name", "") : "";
        SettableFuture settableFutureA0f = C18N.A0f();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            if (!TextUtils.isEmpty(strOptString2)) {
                JSONArray jSONArray = new JSONArray(strOptString2);
                for (int i = 0; i < jSONArray.length(); i++) {
                    AbstractC44813L6s.A1B(arrayListA0t, jSONArray, i);
                }
            }
            arrayListA0t.size();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if (TextUtils.isEmpty(strOptString)) {
                return C1E6.A09(GSH.error(FN3.A0B));
            }
            arrayListA0t2.add(strOptString);
            PsiUtil.A07(fbUserSession, Double.valueOf(2.0d), 10, 5, AbstractC36436HSr.A0m(), 2, 2, 0, 20, null, null, null, arrayListA0t, arrayListA0t2, new C50237OHx(strOptString, settableFutureA0f, 2));
            return settableFutureA0f;
        } catch (JSONException e) {
            C18960nH.A0H("RemotePSIRequestHandler", "/buildPSIRequest: failed to parse contact names %s", e);
            return C1E6.A09(GSH.error(FN3.A0B));
        }
    }
}
