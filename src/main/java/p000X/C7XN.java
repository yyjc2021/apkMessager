package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7XN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7XN {
    public final C1517978j A00;

    public C7XN(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C1517978j c1517978j = new C1517978j();
        c1517978j.A02 = C1Y9.A02;
        c1517978j.A12 = C1YE.A01;
        c1517978j.A00 = context;
        c1517978j.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c1517978j;
    }
}
