package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.NlR */
/* loaded from: classes9.dex */
public final class C49291NlR implements OWC {
    public final C273418w A00 = AbstractC93734aB.A0d();

    @Override // p000X.OWC
    public /* bridge */ /* synthetic */ TLC AT5(GraphQLResult graphQLResult) {
        HT4 ht4A0J;
        ImmutableList immutableListA0c;
        Tree result;
        TreeBuilderJNI treeBuilderJNI;
        HT4 ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, -555067158, 425189280)) == null || (immutableListA0c = ht4A0J.A0c(100526016, C58462jc.class, -810852926)) == null) {
            TLC tlc = TLC.A05;
            C24750yX.A0K(tlc, "null cannot be cast to non-null type com.facebook.controller.connectioncontroller.common.ConnectionPage<com.facebook.musicpicker.download.FBMusicPickerDisplayableContainerFragmentInterfaces.FBMusicPickerDisplayableContainerFragment>");
            return tlc;
        }
        String strA0t = ht4A0J.A0t(-757853179);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableListA0c);
        while (c4ggA0e.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(c4ggA0e);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            C64Z c64zA00 = C45914LmM.A00(c58462jcA0S.A1C());
            if (c64zA00 != null) {
                c64zA00.setString("alacorn_session_id", strA0t);
                result = c64zA00.getResult(C45914LmM.class, -1445189448);
            } else {
                result = null;
            }
            C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jcA0S, C45914LmM.class, -52143871, -1445189448);
            C24750yX.A0C(c4ggA0T);
            while (c4ggA0T.hasNext()) {
                C64Z c64zA002 = C45914LmM.A00((C45914LmM) c4ggA0T.next());
                if (c64zA002 != null) {
                    c64zA002.setString("alacorn_session_id", strA0t);
                    arrayListA0t2.add(c64zA002.getResult(C45914LmM.class, -1445189448));
                }
            }
            if ((c58462jcA0S instanceof Tree) && c58462jcA0S.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MusicPickerDisplayableContainer", C64Z.class, -810852926, c58462jcA0S)) != null) {
                treeBuilderJNI.setTree("item", result);
                treeBuilderJNI.setTreeList("sub_items", (Iterable) ImmutableList.copyOf((Collection) arrayListA0t2));
                arrayListA0t.add(treeBuilderJNI.getResult(C58462jc.class, -810852926));
            }
        }
        HT4 ht42 = (HT4) ht4A0J.A0S(C58462jc.class, 601031759);
        TLC tlc2 = TLC.A05;
        return ht42 != null ? new TLC(ImmutableList.copyOf((Collection) arrayListA0t), ht42.A0t(-439748141), ht42.A0t(-77796550), ht42.getBooleanValue(1547858418), ht42.getBooleanValue(-1575811850)) : new TLC(immutableListA0c, null, null, false, false);
    }

    @Override // p000X.OWC
    public /* bridge */ /* synthetic */ C84783ws AqV(C57180Si2 c57180Si2, Object obj) {
        C48697NLb c48697NLb = (C48697NLb) obj;
        C24750yX.A0G(c57180Si2, 0);
        C64352vo c64352voA00 = C64352vo.A00(88);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (c48697NLb != null) {
            InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(this.A00);
            C24750yX.A0H(fbUserSessionA02, 0, interfaceC17960lN);
            C58472je c58472jeA00 = c48697NLb.A00(fbUserSessionA02, interfaceC17960lN);
            String str = c48697NLb.A05;
            if (str != null) {
                c58472jeA00.A0A("browse_session_id", str);
            }
            String str2 = c48697NLb.A0B;
            if (str2 != null) {
                c58472jeA00.A0A("music_picker_mode", str2);
            }
            c58472jeA00.A09("first", Integer.valueOf(c57180Si2.A00));
            c58472jeA00.A0A("end_cursor", c57180Si2.A04);
            c64352voA00.A02(c58472jeA00, "params");
        }
        return c64352voA00;
    }
}
