package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3uE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83513uE {
    public final C83523uF A00;

    public C83513uE(FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C83523uF(fbUserSession);
    }
}
