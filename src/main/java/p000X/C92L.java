package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.92L */
/* loaded from: classes5.dex */
public final class C92L {
    public final FbUserSession A00;
    public final C0K4 A01;

    public C92L(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AnonymousClass016.A01(new C22603AoM(this, 39));
    }

    public final boolean A00() {
        return C18N.A1X((InterfaceC90164Io) this.A01.getValue(), 36325935741557602L);
    }

    @NeverInline
    public final boolean A01() {
        return ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.getValue())).Ac4(36325935741492065L);
    }
}
