package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.82a, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82a {
    public final C82b A00;

    public C82a(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C82b(fbUserSession, context);
    }
}
