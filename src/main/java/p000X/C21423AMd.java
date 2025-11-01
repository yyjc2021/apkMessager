package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21423AMd implements InterfaceC22152Agc {
    public FbUserSession A00;
    public AnonymousClass713 A01;
    public InterfaceC22290AjA A02;
    public boolean A03;

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return AnonymousClass709.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        boolean z;
        String strA0u;
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, c6ba);
        C18O.A1M(interfaceC21908AcS, 2, list);
        AbstractC187088rA abstractC187088rAA0w = AbstractC165607oQ.A0w(interfaceC21908AcS);
        FbUserSession fbUserSession = this.A00;
        boolean z2 = this.A03;
        AnonymousClass713 anonymousClass713 = this.A01;
        if (anonymousClass713 != null) {
            z = anonymousClass713.A02(abstractC187088rAA0w);
        }
        InterfaceC22290AjA interfaceC22290AjA = this.A02;
        Context contextA00 = C41681s6.A00(c44101wk);
        int iAzL = interfaceC22290AjA.AzL(contextA00, abstractC187088rAA0w);
        int iAzQ = interfaceC22290AjA.AzQ(contextA00, abstractC187088rAA0w);
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A0j, Integer.valueOf(EnumC49692Gu.A06.asInt), 0);
        if (abstractC187088rAA0w.A0F) {
            strA0u = c44101wk.A0P(2132032900);
        } else {
            C5W0 c5w0 = abstractC187088rAA0w.A05;
            String str = c5w0.A0A;
            if (str == null) {
                str = c5w0.A07;
                C24750yX.A0C(str);
            }
            strA0u = AbstractC165617oR.A0u(c44101wk, str, 2132031447);
        }
        C29X c29xA0R = AbstractC165637oT.A0R(C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0U(c29xA0V, strA0u, 0), C0RG.A00, 0, AbstractC165617oR.A08(c44101wk, C01882._name_removed__res_0x7f190052)), C0RG.A0C, 0, AbstractC165617oR.A08(c44101wk, C01882._name_removed__res_0x7f190015)), C0RG.A0u, 2, zA0Q);
        C24750yX.A0G(fbUserSession, zA0Q ? 1 : 0);
        C9MC c9mc = new C9MC();
        c9mc.A02 = fbUserSession;
        c9mc.A05 = interfaceC21908AcS;
        c9mc.A07 = z2;
        c9mc.A06 = z;
        c9mc.A00 = iAzL;
        c9mc.A01 = iAzQ;
        c9mc.A04 = c6ba;
        c9mc.A03 = c29xA0R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9mc;
    }
}
