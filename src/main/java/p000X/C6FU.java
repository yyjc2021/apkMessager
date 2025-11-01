package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6FU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6FU {
    public final C6FV A00;

    public C6FU(FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C6FV(fbUserSession);
    }
}
