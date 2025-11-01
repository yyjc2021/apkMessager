package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.rewritenative.ZeroNativeRequestInterceptor;

/* renamed from: X.2mE */
/* loaded from: classes2.dex */
public final class C59322mE implements C46a {
    public ZeroNativeRequestInterceptor A00 = null;
    public C59332mF A01 = null;
    public final C0M4 A02 = new C271818c(68604);

    public C59332mF A00() {
        C59332mF c59332mF = this.A01;
        if (c59332mF != null) {
            return c59332mF;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C59332mF c59332mF2 = new C59332mF();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        String strBGE = mobileConfigUnsafeContext.BGE(36874231266541896L, "");
        c59332mF2.A01 = strBGE;
        if (strBGE.isEmpty()) {
            c59332mF2.A01 = null;
        }
        c59332mF2.A02 = mobileConfigUnsafeContext.BGD(36874231266607433L);
        String strBGE2 = mobileConfigUnsafeContext.BGE(36874231266672970L, "");
        c59332mF2.A00 = strBGE2;
        if (strBGE2.isEmpty()) {
            c59332mF2.A00 = null;
        }
        String strBGE3 = mobileConfigUnsafeContext.BGE(36874231266476359L, "");
        c59332mF2.A03 = strBGE3;
        if (strBGE3.isEmpty()) {
            c59332mF2.A03 = null;
        }
        this.A01 = c59332mF2;
        return c59332mF2;
    }

    @Override // p000X.C46a
    public int Afn() {
        return 5745;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        FbUserSession fbUserSessionA04 = C1BN.A04(FbInjector.A00());
        if (this.A00 != null) {
            this.A02.get();
            if (C18N.A1X(C1CO.A0A(fbUserSessionA04), 36313609185402338L)) {
                return;
            }
            ZeroNativeRequestInterceptor zeroNativeRequestInterceptor = this.A00;
            C59332mF c59332mFA00 = A00();
            zeroNativeRequestInterceptor.updateConfig(true, c59332mFA00.A01, c59332mFA00.A02, c59332mFA00.A00, c59332mFA00.A03);
        }
    }
}
