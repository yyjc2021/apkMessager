package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141396jV {
    public final C141406jW A00;

    public C141396jV(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C141406jW(fbUserSession, threadKey);
    }
}
