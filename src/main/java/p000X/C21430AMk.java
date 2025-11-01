package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21430AMk implements InterfaceC22152Agc {
    public final MigColorScheme A00;
    public final InterfaceC21903AcN A01;

    @NeverInline
    public C21430AMk(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A00 = migColorScheme;
        this.A01 = AnonymousClass709.A0g;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        int iA04 = AbstractC93754aD.A04(c44101wk, interfaceC21908AcS, 0);
        C6Fb c6Fb = (C6Fb) ((C131016Ek) interfaceC21908AcS).A00;
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
        MigColorScheme migColorScheme = this.A00;
        C24750yX.A0G(fbUserSessionA09, 1);
        C24750yX.A0G(c6Fb, iA04);
        C195689Kp c195689Kp = new C195689Kp();
        c195689Kp.A01 = fbUserSessionA09;
        c195689Kp.A03 = c6Fb;
        c195689Kp.A02 = migColorScheme;
        c195689Kp.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195689Kp;
    }
}
