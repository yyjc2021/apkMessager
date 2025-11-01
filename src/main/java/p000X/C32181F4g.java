package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* renamed from: X.F4g */
/* loaded from: classes7.dex */
public final class C32181F4g extends GSH {
    public final C0M4 A00 = ECG.A0C();

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        if (jSONObject == null) {
            return GSH.A01();
        }
        boolean zOptBoolean = jSONObject.optBoolean("is_group_thread", false);
        String strOptString = jSONObject.optString("recipient_id");
        ThreadKey threadKeyA01 = null;
        return ECI.A0o(this.A00, new EKH(4, context, fbUserSession, this), (TextUtils.isEmpty(strOptString) || (threadKeyA01 = ECH.A0T(fbUserSession).A01(context, strOptString, zOptBoolean, false)) != null) ? ((C34659GdD) AbstractC272018e.A07(context, 99941)).A00(fbUserSession, threadKeyA01, jSONObject.optInt("max_message_per_thread", -1)) : C1FJ.A01);
    }
}
