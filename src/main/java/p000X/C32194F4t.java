package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.F4t */
/* loaded from: classes7.dex */
public final class C32194F4t extends GSH implements CallerContextable {
    public static final String __redex_internal_original_name = "LoadThreadRequestHandler";
    public final C0M4 A01 = C271918d.A00(98420);
    public final C0M4 A00 = ECG.A0C();

    public static void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C32194F4t c32194F4t, SettableFuture settableFuture, JSONObject jSONObject) {
        threadKey.A0z();
        C1E6.A0C(c32194F4t.A00, new C30357EJp(12, c32194F4t, settableFuture, context, fbUserSession), ((Ff6) AbstractC272018e.A07(context, 100334)).A00(fbUserSession, new FetchThreadParams(jSONObject.optBoolean("is_user_action", false) ? EnumC28211Dd.A02 : EnumC28211Dd.A04, null, ThreadCriteria.A02.A00(threadKey), null, 5, 0L, false, false, true, false, false), null, "fetch_thread_v2", jSONObject.optLong("message_timestamp", -1L)));
    }

    @Override // p000X.GSH
    public synchronized ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        boolean z;
        ListenableFuture listenableFutureA01;
        if (jSONObject == null) {
            C18960nH.A0F(__redex_internal_original_name, "Empty payload provide");
            listenableFutureA01 = GSH.A01();
        } else {
            try {
                String string = jSONObject.getString("thread_id");
                ThreadKey threadKeyA0Q = ThreadKey.A0Q(string, true);
                SettableFuture settableFutureA0f = C18N.A0f();
                if (threadKeyA0Q != null) {
                    A00(context, fbUserSession, threadKeyA0Q, this, settableFutureA0f, jSONObject);
                    listenableFutureA01 = settableFutureA0f;
                } else if (string == null) {
                    C18960nH.A0P(__redex_internal_original_name, "Param %s, parsed to null and threadKey is still null. This should not happen by this point", "thread_id");
                    listenableFutureA01 = settableFutureA0f;
                } else {
                    C34667GdL c34667GdLA0T = ECH.A0T(fbUserSession);
                    boolean z2 = false;
                    try {
                        z = jSONObject.getBoolean("is_group_thread");
                    } catch (JSONException e) {
                        C18960nH.A0H(__redex_internal_original_name, "Failed to parse payload for group thread assuming false", e);
                        z = false;
                    }
                    try {
                        z2 = jSONObject.getBoolean("is_e2ee");
                    } catch (JSONException e2) {
                        C18960nH.A0H(__redex_internal_original_name, "Failed to parse payload is E2EE assuming false", e2);
                    }
                    SettableFuture settableFutureA03 = c34667GdLA0T.A03(context, string, z2, z);
                    C1E6.A0C(this.A00, new C30430EMt(11, context, fbUserSession, this, jSONObject, settableFutureA0f), settableFutureA03);
                    listenableFutureA01 = settableFutureA0f;
                }
            } catch (JSONException e3) {
                C18960nH.A0N(__redex_internal_original_name, "Failed to parse payload for require property %s", "thread_id", e3);
                listenableFutureA01 = GSH.A01();
            }
        }
        return listenableFutureA01;
    }
}
