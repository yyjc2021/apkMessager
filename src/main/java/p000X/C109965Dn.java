package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Dn */
/* loaded from: classes4.dex */
public final class C109965Dn implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C109975Do c109975Do = (C109975Do) interfaceC162297iV;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c41681s6, c109975Do, c5ch);
        C38608ISa c38608ISa = new C38608ISa();
        C7K5 c7k5 = new C7K5(c38608ISa, c41681s6, 0, 0);
        c7k5.A03 = new String[]{"text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c7k5.A02 = bitSetA1D;
        c7k5.A01 = c38608ISa;
        c7k5.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38608ISa.A04 = c109975Do.A04;
        c38608ISa.A01 = c109975Do.A00;
        c38608ISa.A00 = c109975Do.A01;
        c38608ISa.A02 = ((AbstractC88894Cm) c7k5).A02.A01(c109975Do.A02);
        c7k5.A01.A03 = c109975Do.A03;
        C5CT c5ctA05 = C5CS.A05(c41681s6);
        c5ctA05.A2P(fbUserSession);
        c5ctA05.A2Q(((AbstractC158707cQ) c109975Do).A00);
        c5ctA05.A2R(c5ch);
        c7k5.A01.A05 = c5ctA05.A2N();
        c7k5.A02.set(0);
        C5CT c5ctA052 = C5CS.A05(c41681s6);
        c5ctA052.A2P(fbUserSession);
        c5ctA052.A2Q(c109975Do.A05);
        c5ctA052.A2R(c5ch);
        c7k5.A01.A06 = c5ctA052.A2N();
        c7k5.A0F();
        AbstractC88894Cm.A05(c7k5.A02, c7k5.A03, 1);
        c7k5.A0D();
        C38608ISa c38608ISa2 = c7k5.A01;
        C24750yX.A0C(c38608ISa2);
        return c38608ISa2;
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C109975Do.class;
    }
}
