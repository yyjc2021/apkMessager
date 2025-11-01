package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5H5 */
/* loaded from: classes4.dex */
public final class C5H5 {
    public final C32141Yf A00 = (C32141Yf) C272118f.A01(16639);
    public final C83233tX A01 = (C83233tX) C272118f.A01(32877);

    @NeverInline
    public C5H5() {
    }

    @Deprecated
    public String A00() {
        EnumC32161Yh enumC32161Yh;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C32141Yf c32141Yf = this.A00;
        C83233tX c83233tX = this.A01;
        if (C83233tX.A01()) {
            enumC32161Yh = EnumC32161Yh.ADM;
        } else if (C83233tX.A02()) {
            enumC32161Yh = EnumC32161Yh.NNA;
        } else {
            enumC32161Yh = c83233tX.A07;
            if (enumC32161Yh == null) {
                C0CO.A02(enumC32161Yh);
                throw C0RU.createAndThrow();
            }
        }
        C32171Yi c32171YiA00 = c32141Yf.A00(enumC32161Yh);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        return fbUserSessionImpl.A04 ? C18N.A0Q(c32171YiA00.A01).BGI(c32171YiA00.A02.A0D, "") : fbUserSessionImpl.A00;
    }
}
