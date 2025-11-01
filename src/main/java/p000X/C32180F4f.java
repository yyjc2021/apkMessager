package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* renamed from: X.F4f */
/* loaded from: classes7.dex */
public final class C32180F4f extends GSH {
    /* JADX WARN: Removed duplicated region for block: B:33:0x0054  */
    @Override // p000X.GSH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) throws Exception {
        String strError;
        if (jSONObject != null) {
            C117575fp c117575fp = (C117575fp) C1C7.A04(fbUserSession, 49297);
            boolean zOptBoolean = jSONObject.optBoolean("is_group_thread", false);
            String strOptString = jSONObject.optString("thread_id");
            long jOptLong = jSONObject.optLong("message_timestamp", 0L);
            ThreadKey threadKeyA0Q = ThreadKey.A0Q(strOptString, true);
            if (!(threadKeyA0Q == null && (threadKeyA0Q = ECH.A0T(fbUserSession).A01(context, strOptString, zOptBoolean, false)) == null) && jOptLong > 0) {
                ThreadSummary threadSummaryA0p = ECF.A0p(threadKeyA0Q, c117575fp.A02.get());
                if (threadSummaryA0p != null) {
                    C117575fp.A00(threadSummaryA0p, c117575fp, jOptLong, true, true, true);
                }
                strError = GSH.success(null);
            } else {
                strError = GSH.error(FN3.A0B);
            }
        }
        return C1E6.A09(strError);
    }
}
