package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.92f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1918892f {
    public final C1918992g A00;

    @NeverInline
    public C1918892f(Context context, FbUserSession fbUserSession, C8KB c8kb, String str, String str2) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C1918992g(context, fbUserSession, c8kb, str2);
    }
}
