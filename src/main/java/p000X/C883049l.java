package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.49l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C883049l {
    public final C878447f A00;

    public C883049l(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C878447f c878447f = new C878447f();
        c878447f.A02 = C1Y9.A02;
        c878447f.A05 = C1YE.A01;
        c878447f.A01 = fbUserSession;
        c878447f.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c878447f;
    }
}
