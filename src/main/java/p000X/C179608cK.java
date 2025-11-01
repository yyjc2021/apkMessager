package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179608cK {
    public final C179618cL A00;

    public C179608cK(FbUserSession fbUserSession, C2QM c2qm, String str, boolean z) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C179618cL(fbUserSession, c2qm, z);
    }
}
