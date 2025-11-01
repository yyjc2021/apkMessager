package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.3GE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3GE {
    public final C68603Bp A00;

    public C3GE(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C68603Bp c68603Bp = new C68603Bp();
        c68603Bp.A02 = C1Y9.A02;
        c68603Bp.A03 = C1YE.A01;
        c68603Bp.A01 = fbUserSession;
        c68603Bp.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c68603Bp;
    }
}
