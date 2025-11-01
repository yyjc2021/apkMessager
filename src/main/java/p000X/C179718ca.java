package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179718ca {
    public final C179728cb A00;

    public C179718ca(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadSummary threadSummary, User user, UserKey userKey, Capabilities capabilities, C33901cz c33901cz, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C179728cb(context, fbUserSession, abstractC90674Kz, threadSummary, user, userKey, capabilities, c33901cz);
    }
}
