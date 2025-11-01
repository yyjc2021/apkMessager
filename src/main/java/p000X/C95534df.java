package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.4df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95534df {
    public final C95544dg A00;

    public C95534df(FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C95544dg(fbUserSession);
    }
}
