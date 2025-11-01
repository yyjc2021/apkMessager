package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class P0C extends AbstractC878046y {
    @NeverInline
    public static final C52446PnW A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C52446PnW c52446PnW = new C52446PnW();
        c52446PnW.A00 = fbUserSessionA0A;
        c52446PnW.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52446PnW;
    }
}
