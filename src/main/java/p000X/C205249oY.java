package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9oY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C205249oY {
    public final A4W A00;

    public C205249oY(FbUserSession fbUserSession, C200949g7 c200949g7, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        A4W a4w = new A4W();
        a4w.A01 = C1Y9.A02;
        a4w.A02 = C1YE.A01;
        a4w.A00 = fbUserSession;
        a4w.A03 = c200949g7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = a4w;
    }
}
