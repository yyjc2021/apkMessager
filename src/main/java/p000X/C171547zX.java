package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.7zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171547zX {
    public final C171557zY A00;

    public C171547zX(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C171557zY(context, fbUserSession, threadSummary);
    }
}
