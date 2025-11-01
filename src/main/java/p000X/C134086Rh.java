package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134086Rh {
    public final C134096Ri A00;

    public C134086Rh(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, String str, int i) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C134096Ri(context, fbUserSession, threadSummary, i);
    }
}
