package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1rF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41261rF {
    public final C41271rG A00;

    public C41261rF(FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C41271rG(fbUserSession);
    }
}
