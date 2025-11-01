package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.41W, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C41W {
    public final C41X A00;

    public C41W(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C41X(fbUserSession, context);
    }
}
