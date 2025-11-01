package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1Y6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Y6 {
    public final C1Y7 A00;

    public C1Y6(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C1Y7(fbUserSession, context);
    }
}
