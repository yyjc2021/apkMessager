package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.AMz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21445AMz implements InterfaceC22152Agc {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final InterfaceC21903AcN A02;
    public final InterfaceC22290AjA A03;
    public final C168007tW A04;
    public final C08Q A05;

    @NeverInline
    public C21445AMz(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC22290AjA interfaceC22290AjA, C08Q c08q) {
        C24750yX.A0J(interfaceC22290AjA, fbUserSession);
        this.A01 = migColorScheme;
        this.A03 = interfaceC22290AjA;
        this.A00 = fbUserSession;
        this.A05 = c08q;
        this.A04 = new C168007tW();
        this.A02 = AnonymousClass709.A0o;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        if (!this.A04.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        AbstractC187088rA abstractC187088rAA0w = AbstractC165607oQ.A0w(interfaceC21908AcS);
        C143026mR c143026mR = (C143026mR) abstractC187088rAA0w.B09(C1296468p.A00);
        return new C9OL(this.A00, this.A01, abstractC187088rAA0w, this.A03, null, this.A05, c143026mR != null ? c143026mR.A01 : false);
    }
}
