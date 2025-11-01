package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1bX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33241bX {
    public final C33251bY A00;

    public C33241bX(FbUserSession fbUserSession, String str) {
        if (!str.equals("Registry")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C33251bY(fbUserSession);
    }
}
