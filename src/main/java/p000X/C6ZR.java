package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6ZR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ZR {
    public final C6ZS A00;

    public C6ZR(Context context, C0X0 c0x0, FbUserSession fbUserSession, String str) {
        if (!str.equals("Listener")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C6ZS(context, c0x0, fbUserSession);
    }
}
