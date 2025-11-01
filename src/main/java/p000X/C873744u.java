package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.44u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C873744u {
    public final C4HY A00;

    @NeverInline
    public C873744u(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification, C1ZI c1zi, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C4HY(context, fbUserSession, messagingNotification, c1zi);
    }
}
