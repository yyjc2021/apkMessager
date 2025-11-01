package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209859yg {
    public static C9WN A00(Context context, FbUserSession fbUserSession, String str) {
        C18P.A1I(fbUserSession, context);
        C9WN c9wn = new C9WN();
        c9wn.A01 = fbUserSession;
        c9wn.A00 = context;
        c9wn.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9wn;
    }
}
