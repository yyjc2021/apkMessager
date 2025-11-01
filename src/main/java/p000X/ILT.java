package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ILT extends C1H4 {
    public FbUserSession A00;
    public J7O A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        J7O j7o = this.A01;
        InterfaceC09780Mr interfaceC09780Mr = j7o.A00;
        List listAnV = interfaceC09780Mr.AnV();
        C24750yX.A0C(listAnV);
        C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(AbstractC51872Rq.A04, "open");
        c51932RwA0L.A01(((HTD) C272118f.A01(67301)).A03());
        C2S1.A00(c479229a, c51932RwA0L);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C06R c06rB6V = interfaceC09780Mr.B6V();
        if (c06rB6V != null) {
            int iA09 = 0;
            while (iA09 < c06rB6V.A01) {
                long millis = TimeUnit.NANOSECONDS.toMillis(c06rB6V.A03[iA09]);
                String str = c06rB6V.A06[iA09];
                C24750yX.A0G(str, 3);
                FbUserSession fbUserSession = this.A00;
                C24750yX.A0G(fbUserSession, 1);
                ILR ilr = new ILR();
                ilr.A01 = fbUserSession;
                ilr.A00 = millis;
                ilr.A02 = str;
                iA09 = ECK.A09(ilr, arrayListA0t, iA09);
            }
        }
        if (arrayListA0t.size() > 1) {
            C0VB.A02(arrayListA0t, new HZX(1));
        }
        C29Y c29y = C29X.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C123305rI(c41681s6, EnumC51922Rv.LOCAL, "open"));
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new IPP(j7o, this.A02, null));
        long jA0F = AbstractC165627oS.A0F();
        long jA06 = AbstractC165617oR.A06();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s62, true);
        AbstractC22361AkM.A1L(c2h4A0V, c6g4A0O, -1, jA06);
        AbstractC22360AkL.A1H(c2h4A0V, c6g4A0O, jA0F);
        c6g4A0O.A2X(0);
        c6g4A0O.A2R();
        c6g4A0O.A2Q();
        AbstractC22361AkM.A1N(c6g4A0O, false);
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(C0RG.A08, 0, jA06), num, 100.0f, 0);
        long jA04 = AbstractC165617oR.A04();
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession2 = this.A00;
        C43769Kkr c43769Kkr = new C43769Kkr(arrayListA0t, 32);
        C24750yX.A0G(fbUserSession2, 1);
        ILQ ilq = new ILQ();
        ilq.A00 = fbUserSession2;
        ilq.A01 = "Points";
        ilq.A02 = c43769Kkr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(ilq);
        C43769Kkr c43769Kkr2 = new C43769Kkr(listAnV, 33);
        ILQ ilq2 = new ILQ();
        ilq2.A00 = fbUserSession2;
        ilq2.A01 = "Annotations";
        ilq2.A02 = c43769Kkr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c6g4A0O.A2d(new C22828AsM(AbstractC165617oR.A0H(ilq2, c41681s62, c2h4A0V2), c29xA0M, null, null, null, null, jA04, jA04, false, false, false, false, true, true));
        return AbstractC165607oQ.A0Y(c6g4A0O.A2N(), c41681s6, c2h4A0V, c29xA00);
    }
}
