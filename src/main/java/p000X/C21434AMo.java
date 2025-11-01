package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21434AMo implements InterfaceC22152Agc {
    public final InterfaceC21903AcN A00;
    public final InterfaceC22290AjA A01;
    public final InterfaceC22152Agc A02;

    @NeverInline
    public C21434AMo(InterfaceC22290AjA interfaceC22290AjA, InterfaceC22152Agc interfaceC22152Agc) {
        C18P.A1I(interfaceC22152Agc, interfaceC22290AjA);
        this.A02 = interfaceC22152Agc;
        this.A01 = interfaceC22290AjA;
        this.A00 = AnonymousClass709.A06;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        InterfaceC22152Agc interfaceC22152Agc = this.A02;
        int iBHJ = this.A01.BHJ(context);
        C24750yX.A0G(fbUserSessionA0G, 1);
        C195879Li c195879Li = new C195879Li();
        c195879Li.A01 = fbUserSessionA0G;
        c195879Li.A02 = c44101wk;
        c195879Li.A03 = c6ba;
        c195879Li.A04 = interfaceC21908AcS;
        c195879Li.A05 = interfaceC22152Agc;
        c195879Li.A00 = iBHJ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195879Li;
    }
}
