package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6V4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6V4 {
    public final C6V5 A00;

    public C6V4(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C6V5(fbUserSession, context);
    }
}
