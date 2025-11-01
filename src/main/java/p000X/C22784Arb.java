package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Arb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22784Arb {
    public final C22783Ara A00;

    public C22784Arb(FbUserSession fbUserSession, U9Q u9q, MigColorScheme migColorScheme, String str, int i, int i2, int i3) {
        if (!str.equals("OrbitBadgeOverlay")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C22783Ara(fbUserSession, u9q, migColorScheme, i, i2, i3);
    }
}
