package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7XK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7XK {
    public final C7Su A00;

    public C7XK(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C7Su c7Su = new C7Su();
        c7Su.A02 = C1Y9.A02;
        c7Su.A07 = C1YE.A01;
        c7Su.A00 = context;
        c7Su.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c7Su;
    }
}
