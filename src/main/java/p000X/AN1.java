package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class AN1 implements InterfaceC22152Agc {
    public final AnonymousClass709 A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final InterfaceC22290AjA A03;
    public final C167987tU A04;
    public final InterfaceC22192AhL A05;
    public final C08Q A06;

    @NeverInline
    public AN1(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22192AhL interfaceC22192AhL, C08Q c08q) {
        C24750yX.A0J(interfaceC22290AjA, fbUserSession);
        this.A02 = migColorScheme;
        this.A03 = interfaceC22290AjA;
        this.A01 = fbUserSession;
        this.A06 = c08q;
        this.A05 = interfaceC22192AhL;
        this.A04 = new C167987tU();
        this.A00 = AnonymousClass709.A0n;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        if (!this.A04.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        AbstractC187088rA abstractC187088rAA0w = AbstractC165607oQ.A0w(interfaceC21908AcS);
        C143026mR c143026mR = (C143026mR) abstractC187088rAA0w.B09(C1296468p.A00);
        boolean z = c143026mR != null ? c143026mR.A01 : false;
        return new C9OL(this.A01, this.A02, abstractC187088rAA0w, this.A03, this.A05, this.A06, z);
    }
}
