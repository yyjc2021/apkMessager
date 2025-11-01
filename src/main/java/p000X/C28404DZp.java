package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.DZp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28404DZp implements InterfaceC90574Ko {
    public FbUserSession A00;

    @NeverInline
    public static void A00(FbUserSession fbUserSession, C30501Oc c30501Oc, InterfaceC90574Ko interfaceC90574Ko) {
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(interfaceC90574Ko);
        C28404DZp c28404DZp = new C28404DZp();
        c28404DZp.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30501Oc.A00(c28404DZp);
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        return C18N.A1X(C1CO.A08(), 36315099543381450L);
    }
}
