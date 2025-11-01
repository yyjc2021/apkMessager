package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35891gn {
    public final C35901go A00;

    public C35891gn(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C35901go(fbUserSession, context);
    }
}
