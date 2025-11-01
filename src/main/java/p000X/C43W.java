package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.43W */
/* loaded from: classes3.dex */
public final class C43W implements C45X {
    public C43Y A00 = (C43Y) C272118f.A01(32927);

    @NeverInline
    public C43W() {
    }

    @Override // p000X.C45X
    public String BEC() {
        return AbstractC44809L6o.A00(270);
    }

    @Override // p000X.C45X
    public void init() {
        int iA03 = C0DX.A03(221276747);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C43Y c43y = this.A00;
        ViewerContext viewerContextAx1 = c43y.A01.Ax1();
        if (viewerContextAx1 != ViewerContext.A01) {
            c43y.A00(viewerContextAx1.mSessionCookiesString);
        }
        C0DX.A09(-1455216626, iA03);
    }
}
