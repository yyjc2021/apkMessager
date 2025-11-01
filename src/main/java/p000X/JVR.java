package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class JVR {
    public final /* synthetic */ C42016Jtr A00;

    public JVR(C42016Jtr c42016Jtr) {
        this.A00 = c42016Jtr;
    }

    public void A00() {
        C56332fO c56332fO;
        C42349K4c c42349K4c = this.A00.A09.A00;
        CallerContext callerContext = C42349K4c.A1j;
        ((E99) c42349K4c.A0w.get()).Bjf(c42349K4c.A06, c42349K4c.A1D.getChildFragmentManager());
        KDA kda = c42349K4c.A1L;
        boolean z = kda.A0W.A01;
        if (z) {
            int i = kda.A0Q.A0S == C0RG.A0C ? 2132035243 : 2132030463;
            c42349K4c.A0v.get();
            if (C18N.A1X(C1CO.A0A(c42349K4c.A06), 36323023756414719L)) {
                AbstractC165617oR.A1T((C133746Pz) c42349K4c.A0s.get(), i);
            }
        }
        C41883Jr4 c41883Jr4 = (C41883Jr4) c42349K4c.A0Y.get();
        String str = c42349K4c.A1b;
        C6HV c6hv = c42349K4c.A1D.A0A;
        C24750yX.A0G(c6hv, 1);
        if (str != null && !C18P.A1Z(c41883Jr4.A03)) {
            String strA00 = z ? "VIEW_ONCE" : AbstractC93724aA.A00(751);
            if (c6hv == C6HV.A16 || c6hv == C6HV.A17 || c6hv == C6HV.A0t || c6hv == C6HV.A0C || c6hv == C6HV.A0S || c6hv == C6HV.A0Q) {
                c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1857)), 162);
                C0JZ c0jz = c56332fO.A00;
                if (c0jz.isSampled()) {
                    c0jz.A69("minor_entry_point", 1);
                    c56332fO.A0C("creation_session_id", str);
                    c56332fO.A0C("ephemerality_type", strA00);
                    c56332fO.Beo();
                }
            } else {
                c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1836)), 160);
                if (C0JZ.A00(c56332fO)) {
                    c56332fO.A0C("creation_session_id", str);
                    AbstractC22363AkO.A19(c56332fO, "minor_entry_point", AbstractC41817JoA.A01(c6hv, true));
                    c56332fO.A0C("ephemerality_type", strA00);
                    c56332fO.Beo();
                }
            }
        }
        Iterator it = c42349K4c.A1G.A0A.iterator();
        while (it.hasNext()) {
            KD2.A01(AbstractC36435HSq.A0u(it));
        }
    }
}
