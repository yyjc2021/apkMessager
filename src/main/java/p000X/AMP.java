package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AMP implements InterfaceC22149AgZ {
    public MigColorScheme A00;
    public InterfaceC22072Af8 A01;
    public C61Y A02;

    @Override // p000X.InterfaceC22149AgZ
    public C1GB AfM(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0J(1, c44101wk, c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 6);
        boolean z = ((C131016Ek) interfaceC21908AcS).A01.A04;
        MigColorScheme migColorScheme = this.A00;
        InterfaceC22072Af8 interfaceC22072Af8 = this.A01;
        C166937rL c166937rL = new C166937rL(this.A02);
        C24750yX.A0G(migColorScheme, 4);
        C9MK c9mk = new C9MK();
        c9mk.A02 = fbUserSession;
        c9mk.A05 = interfaceC21908AcS;
        c9mk.A07 = z;
        c9mk.A03 = migColorScheme;
        c9mk.A06 = interfaceC22072Af8;
        c9mk.A04 = c166937rL;
        c9mk.A01 = 0;
        c9mk.A00 = 0;
        c9mk.A08 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9mk;
    }

    @Override // p000X.InterfaceC22149AgZ
    public boolean BVM(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        return !((AbstractC187088rA) AbstractC165617oR.A0f(interfaceC21908AcS, 1)).A0F;
    }
}
