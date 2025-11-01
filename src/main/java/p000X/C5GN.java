package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5GN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5GN {
    public final C5GO A00;

    public C5GN(FbUserSession fbUserSession, String str) {
        if (!str.equals("Badge")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C5GO(fbUserSession);
    }
}
