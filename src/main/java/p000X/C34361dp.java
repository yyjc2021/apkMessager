package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34361dp {
    public final C34371dq A00;

    public C34361dp(Context context, FbUserSession fbUserSession, String str, long j) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C34371dq(context, fbUserSession, j);
    }
}
