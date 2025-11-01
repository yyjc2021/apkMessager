package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26711CiK {
    public final C27343Ct2 A00;

    public C26711CiK(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C4CP c4cp, String str) {
        if (!str.equals("Navigation")) {
            throw C18P.A0h(str);
        }
        C27343Ct2 c27343Ct2 = new C27343Ct2();
        c27343Ct2.A02 = C1Y9.A02;
        c27343Ct2.A06 = C1YE.A01;
        c27343Ct2.A00 = context;
        c27343Ct2.A03 = interfaceC875145m;
        c27343Ct2.A01 = fbUserSession;
        c27343Ct2.A05 = c4cp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27343Ct2;
    }
}
