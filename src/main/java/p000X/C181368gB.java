package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8gB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181368gB {
    public final C181378gC A00;

    public C181368gB(FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C181378gC(fbUserSession);
    }
}
