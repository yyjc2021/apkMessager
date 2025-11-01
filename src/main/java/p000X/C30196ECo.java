package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ECo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30196ECo {
    public final InterfaceC36367HPs A00;

    public C30196ECo(FbUserSession fbUserSession, String str) {
        InterfaceC36367HPs c34705Gdx;
        if (str.equals("XApp")) {
            c34705Gdx = new C34705Gdx(fbUserSession);
        } else {
            if (!str.equals("AiBotPluginImplementations")) {
                throw C18P.A0h(str);
            }
            c34705Gdx = new C30197ECp(fbUserSession);
        }
        this.A00 = c34705Gdx;
    }
}
