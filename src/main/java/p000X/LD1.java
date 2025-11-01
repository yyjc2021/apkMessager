package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public abstract class LD1 {
    public String A00 = "";

    public Context A00() {
        return AbstractC44810L6p.A05(((C46391LzJ) this).A00);
    }

    public ImmutableList A01() {
        return ImmutableList.m411of((Object) "NO_LAUNCH_HOLD_ON_CLIENT");
    }

    public void A02() {
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
        C96474fV c96474fV = (C96474fV) C272118f.A01(49567);
        Executor executor = (Executor) C272118f.A01(16437);
        HashMap mapA0w = AnonymousClass001.A0w();
        C1BN.A0G(AbstractC272018e.A05(65552));
        String strA00 = C96474fV.A00(c96474fV, mapA0w);
        this.A00 = strA00;
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "privacy_flow_trigger_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(EnumC96704fv.CLIENT_SEND_REQUEST, "trigger_event");
            c62112rgA0A.A7f("extra_data_json", strA00);
            c62112rgA0A.Beo();
        }
        FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC272018e.A07(A00(), 65552));
        boolean zA1X = C18N.A1X(C1CO.A08(), 36325905676655434L);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        ImmutableList immutableListA01 = A01();
        C24750yX.A0G(immutableListA01, 0);
        graphQlQueryParamSetA0U.A07("supported_behaviors", immutableListA01);
        graphQlQueryParamSetA0U.A06("extra_data_json", this.A00);
        graphQlQueryParamSetA0U.A04("should_skip_if_unchanged", Boolean.valueOf(zA1X));
        C84783ws c84783ws = new C84783ws(C96714fw.class, null, "FBPrivacyFlowTriggerQuery", null, "fbandroid", null, 1152296901, 0, 1287805361L, 1287805361L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        AbstractC93754aD.A1B(c84793wtA00, false);
        AbstractC93734aB.A1N(c84793wtA00, 1883795328438252L);
        C1E6.A0E(L9u.A00(interfaceC12540aG, this, 34), ((C1OB) C1C7.A04(fbUserSessionA0A, 16586)).A06(c84793wtA00), executor);
    }

    public void A03(GraphQLResult graphQLResult) {
        Object obj;
        InterfaceC165307ni interfaceC165307ni;
        C46391LzJ c46391LzJ = (C46391LzJ) this;
        C46849MSt c46849MSt = (C46849MSt) C1C7.A04(((C19p) c46391LzJ.A02.get()).A02(), 131553);
        if (graphQLResult == null || (obj = ((AbstractC1519679d) graphQLResult).A03) == null) {
            return;
        }
        C96714fw c96714fw = (C96714fw) obj;
        if (c96714fw.A0w() == null || (interfaceC165307ni = (InterfaceC165307ni) c96714fw.A0w().A0L(1034957566, C97274gx.class, -978886642)) == null) {
            return;
        }
        AbstractC44810L6p.A1I(AbstractC272018e.A05(65552));
        String str = ((LD1) c46391LzJ).A00;
        C0M4 c0m4 = c46849MSt.A00;
        if (c0m4 != null && ((C97284gy) AbstractC272018e.A05(49453)).A02(interfaceC165307ni, str)) {
            C48146Muf c48146Muf = new C48146Muf();
            c48146Muf.A02 = interfaceC165307ni.ApB();
            c48146Muf.A01 = interfaceC165307ni.BL7();
            interfaceC165307ni.B0h();
            c48146Muf.A03 = interfaceC165307ni.B0j();
            boolean zBRx = interfaceC165307ni.BRx();
            c48146Muf.A04 = zBRx;
            if (zBRx) {
                c48146Muf.A00 = interfaceC165307ni.BLH();
            }
            MRE mre = (MRE) c0m4.get();
            String str2 = c46849MSt.A02;
            C28051Cd c28051Cd = AbstractC96454fT.A00;
            C47831Moy c47831Moy = (C47831Moy) new Gson().A06(C18N.A0Q(mre.A00).BGI(C18N.A0S(c28051Cd, str2), null), C47831Moy.class);
            if (c47831Moy == null) {
                c47831Moy = new C47831Moy();
            }
            List listA0t = c47831Moy.A00;
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                c47831Moy.A00 = listA0t;
            }
            if (listA0t.isEmpty()) {
                listA0t.add(c48146Muf);
                C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, mre.A01);
                C48c c48cA0V = C18P.A0V(mre.A00);
                c48cA0V.CkF(c28051CdA0S, new Gson().A09(c47831Moy, c47831Moy.getClass()));
                c48cA0V.commit();
            } else {
                Iterator it = listA0t.iterator();
                while (it.hasNext()) {
                    String str3 = ((C48146Muf) it.next()).A02;
                    if (str3 != null && str3.equals(c48146Muf.A02)) {
                        break;
                    }
                }
                listA0t.add(c48146Muf);
                C28051Cd c28051CdA0S2 = C18N.A0S(c28051Cd, mre.A01);
                C48c c48cA0V2 = C18P.A0V(mre.A00);
                c48cA0V2.CkF(c28051CdA0S2, new Gson().A09(c47831Moy, c47831Moy.getClass()));
                c48cA0V2.commit();
            }
        }
        c46391LzJ.A01.release();
    }
}
