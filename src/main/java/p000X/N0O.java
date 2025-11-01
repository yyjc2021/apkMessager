package p000X;

import com.fbpay.ptt.impl.javacpp.ServerCertsVerifierImpl;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N0O {
    public InterfaceC50570OZf A00;
    public NM4 A01;
    public C48170MvC A02;
    public NCU A03;

    public static NM4 A00() {
        N0O n0oA0A = C95914eP.A0A();
        C24750yX.A0C(n0oA0A);
        return n0oA0A.A01;
    }

    public NLX A01(OVD ovd, NGW ngw, C47993Mrj c47993Mrj) {
        C48170MvC c48170MvC = this.A02;
        String str = ngw.A01;
        String str2 = ngw.A02;
        String str3 = ngw.A03;
        String str4 = ngw.A04;
        String str5 = ngw.A00;
        N3G n3g = new N3G();
        n3g.A04 = str;
        n3g.A01 = str2;
        n3g.A02 = str3;
        n3g.A03 = str4;
        n3g.A00 = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map = c48170MvC.A03;
        if (!map.containsKey(n3g)) {
            Map map2 = c48170MvC.A03;
            OXC oxc = (OXC) map2.get(n3g);
            OXC oxc2 = oxc;
            if (oxc == null) {
                C158677cM c158677cM = c48170MvC.A00;
                NCU ncu = c48170MvC.A02;
                ServerCertsVerifierImpl serverCertsVerifierImpl = (ServerCertsVerifierImpl) c48170MvC.A04.get();
                boolean z = c48170MvC.A05;
                InterfaceC50570OZf interfaceC50570OZf = c48170MvC.A01;
                M7J m7j = new M7J(ncu);
                m7j.A00 = c158677cM;
                m7j.A03 = serverCertsVerifierImpl;
                m7j.A02 = n3g;
                m7j.A04 = z;
                m7j.A01 = interfaceC50570OZf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map2.put(n3g, m7j);
                oxc2 = m7j;
            }
            oxc2.AVM(n3g);
        }
        Object obj = map.get(n3g);
        C06D.A02(obj);
        Executor executor = this.A03.A00.A02;
        InterfaceC50570OZf interfaceC50570OZf2 = this.A00;
        NLX nlx = new NLX();
        nlx.A05 = "";
        nlx.A04 = c47993Mrj;
        nlx.A02 = ovd;
        nlx.A06 = executor;
        nlx.A01 = (OXC) obj;
        nlx.A03 = ngw;
        nlx.A00 = interfaceC50570OZf2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nlx;
    }
}
