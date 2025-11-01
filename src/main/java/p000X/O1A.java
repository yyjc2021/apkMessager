package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class O1A implements OZI {
    public final C1OB A00;
    public final FbUserSession A01;

    @NeverInline
    public O1A(FbUserSession fbUserSession, C1OB c1ob) {
        C18P.A1I(fbUserSession, c1ob);
        this.A01 = fbUserSession;
        this.A00 = c1ob;
    }
}
