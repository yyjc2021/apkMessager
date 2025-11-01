package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;

/* renamed from: X.8XJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8XJ {
    public final C8XK A00;

    public C8XJ(Context context, FbUserSession fbUserSession, Message message, ThreadKey threadKey, ThreadSummary threadSummary, UserKey userKey, String str, String str2, String str3, String str4) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C8XK(context, fbUserSession, message, threadKey, threadSummary, userKey, str2, str3, str4);
    }
}
