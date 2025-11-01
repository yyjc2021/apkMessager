package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.72v, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C72v {
    public static final void A00(C140626hx c140626hx) {
        final InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.A00.Af7();
        C24750yX.A0G(interfaceC22348Ak9Af7, 0);
        InterfaceC164847mr interfaceC164847mr = ((C149256xQ) c140626hx.A07).A0V;
        final AnonymousClass713 anonymousClass713 = (AnonymousClass713) interfaceC164847mr.AzV().getValue();
        C24750yX.A0G(anonymousClass713, 0);
        final C1514572w c1514572wBDe = interfaceC164847mr.BDe();
        C24750yX.A0G(c1514572wBDe, 0);
        final InterfaceC22050Aem interfaceC22050Aem = (InterfaceC22050Aem) interfaceC164847mr.B8k().getValue();
        C24750yX.A0G(interfaceC22050Aem, 0);
        c140626hx.A08.add(new InterfaceC22149AgZ(c1514572wBDe, interfaceC22050Aem, anonymousClass713, interfaceC22348Ak9Af7) { // from class: X.74A
            public final InterfaceC44355KvI A00;
            public final InterfaceC22050Aem A01;
            public final AnonymousClass713 A02;
            public final InterfaceC22290AjA A03;

            {
                this.A02 = anonymousClass713;
                this.A00 = c1514572wBDe;
                this.A03 = interfaceC22348Ak9Af7;
                this.A01 = interfaceC22050Aem;
            }

            @Override // p000X.InterfaceC22149AgZ
            public C1GB AfM(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
                C24750yX.A0G(fbUserSession, 0);
                AbstractC93764aE.A0k(1, c44101wk, c1gb, interfaceC21908AcS);
                C24750yX.A0G(list, 6);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                ITO ito = new ITO();
                C7KX c7kx = new C7KX(ito, c44101wk, 0, 0);
                c7kx.A03 = new String[]{"maxTextSize", "message", "messageLifetimeCalculator", "renderedMessage"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                c7kx.A02 = bitSetA1D;
                c7kx.A01 = ito;
                c7kx.A00 = c44101wk;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ito.A05 = interfaceC164647mX;
                bitSetA1D.set(1);
                ito.A04 = this.A00;
                ito.A00 = ((AbstractC88894Cm) c7kx).A02.A05(C01882._name_removed__res_0x7f190030);
                BitSet bitSet = c7kx.A02;
                bitSet.set(0);
                AnonymousClass713 anonymousClass7132 = this.A02;
                ITO ito2 = c7kx.A01;
                ito2.A06 = anonymousClass7132;
                bitSet.set(2);
                ito2.A03 = c1gb.makeShallowCopy();
                c7kx.A02.set(3);
                InterfaceC22290AjA interfaceC22290AjA = this.A03;
                Context contextA00 = C41681s6.A00(c44101wk);
                c7kx.A01.A01 = interfaceC22290AjA.BHM(contextA00);
                c7kx.A01.A02 = this.A01.CsF(C18N.A0F(contextA00), fbUserSession, interfaceC164647mX, null, list, i);
                AbstractC88894Cm.A02(c7kx.A02, c7kx.A03);
                c7kx.A0D();
                ITO ito3 = c7kx.A01;
                C24750yX.A0C(ito3);
                return ito3;
            }

            @Override // p000X.InterfaceC22149AgZ
            public boolean BVM(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 1);
                return !this.A02.A01(((C131016Ek) interfaceC21908AcS).A00);
            }
        });
    }
}
