package com.facebook.messaging.business.plugins.contextualsuggestions.threadviewlifecycle;

import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC119455kA;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.BLL;
import p000X.C02P;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C181488gO;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1CL;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C26775CjM;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C27360CtO;
import p000X.C28534DcO;
import p000X.C2AA;
import p000X.C43961wV;
import p000X.C4GG;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.DGJ;
import p000X.H77;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC22329Ajq;
import p000X.Q5B;

/* loaded from: classes6.dex */
public final class InThreadContextualSuggestionsLifeCycleController {
    public LithoView A00;
    public InterfaceC165037nE A01;
    public Q5B A02;
    public C43961wV A03;
    public boolean A04;
    public boolean A05;
    public final FbUserSession A09;
    public final C0M4 A0A = C271818c.A00(131141);
    public final Observer A06 = new DGJ(this, 0);
    public final C26775CjM A08 = new C26775CjM(this);
    public final C0M4 A07 = C271918d.A00(83320);

    public InThreadContextualSuggestionsLifeCycleController(FbUserSession fbUserSession) {
        this.A09 = fbUserSession;
    }

    public static C181488gO A00(ImmutableList immutableList, boolean z) {
        C4GG it = immutableList.reverse().iterator();
        while (it.hasNext()) {
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) it.next();
            if (interfaceC22329Ajq instanceof C181488gO) {
                C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
                if (z ? c181488gO.A0e : c181488gO.A0d) {
                    return c181488gO;
                }
            }
        }
        return null;
    }

    public static void A01(InThreadContextualSuggestionsLifeCycleController inThreadContextualSuggestionsLifeCycleController, ThreadKey threadKey, Integer num, String str, String str2) {
        if (threadKey != null) {
            inThreadContextualSuggestionsLifeCycleController.A03.A01();
            inThreadContextualSuggestionsLifeCycleController.A03.A04();
            C27360CtO c27360CtO = (C27360CtO) inThreadContextualSuggestionsLifeCycleController.A07.get();
            String string = Long.toString(threadKey.A05);
            String string2 = Long.toString(threadKey.A0w());
            String str3 = inThreadContextualSuggestionsLifeCycleController.A0A.get().equals(C02P.A0Q) ? "BIIM" : "MESSENGER";
            boolean zA0Q = C24750yX.A0Q(0, string, string2);
            C273418w.A0G(c27360CtO.A07);
            FbUserSession fbUserSession = c27360CtO.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("page_id", string);
            graphQlQueryParamSetA0U.A06("thread_id", string2);
            graphQlQueryParamSetA0U.A06("trigger", str);
            graphQlQueryParamSetA0U.A06("platform", str3);
            graphQlQueryParamSetA0U.A06("message_id", str2);
            graphQlQueryParamSetA0U.A05(AbstractC76793hO.A00(45), num);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BLL.class, null, "ContextualSuggestionQuery", null, "fbandroid", null, 1297057199, 0, 1060638045L, 1060638045L, false, zA0Q));
            c84793wtA0F.A00 = C1CL.A02(fbUserSession);
            C273418w.A0J(c27360CtO.A08, C28534DcO.A00(c27360CtO, 71), C2AA.A01(new H77(string2, str3, str), AbstractC119455kA.A00(((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(c84793wtA0F))));
        }
    }
}
