package com.facebook.messaging.business.plugins.messengercontextualsuggestion.threadviewlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import p000X.AbstractC119455kA;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.C181488gO;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CL;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30616EWi;
import p000X.C30853Ed4;
import p000X.C33718FuS;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.ECH;
import p000X.ECJ;
import p000X.HIq;
import p000X.InterfaceC22329Ajq;

/* loaded from: classes7.dex */
public final class MessengerInThreadContextualSuggestionsLifeCycleController {
    public boolean A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final Context A04;

    @NeverInline
    public MessengerInThreadContextualSuggestionsLifeCycleController(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A04 = context;
        this.A02 = fbUserSession;
        this.A03 = C273318u.A00(99505);
    }

    public static final C181488gO A00(ImmutableList immutableList, boolean z) {
        ImmutableList immutableListReverse = immutableList.reverse();
        C24750yX.A0C(immutableListReverse);
        Iterator<E> it = immutableListReverse.iterator();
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

    public static final void A01(FbUserSession fbUserSession, MessengerInThreadContextualSuggestionsLifeCycleController messengerInThreadContextualSuggestionsLifeCycleController, ThreadKey threadKey, Integer num, String str, String str2) {
        if (threadKey != null) {
            C33718FuS c33718FuS = (C33718FuS) C273418w.A0D(messengerInThreadContextualSuggestionsLifeCycleController.A03);
            String strValueOf = String.valueOf(threadKey.A05);
            String strA0g = C18O.A0g(threadKey);
            HIq hIq = new HIq(messengerInThreadContextualSuggestionsLifeCycleController, 0);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("page_id", strValueOf);
            graphQlQueryParamSetA0U.A06("thread_id", strA0g);
            graphQlQueryParamSetA0U.A06("trigger", str);
            graphQlQueryParamSetA0U.A06("platform", "BIIM");
            graphQlQueryParamSetA0U.A06("message_id", str2);
            graphQlQueryParamSetA0U.A05(AbstractC76793hO.A00(45), num);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30853Ed4.class, null, "MessengerContextualSuggestionQuery", null, "fbandroid", null, 2118548059, 0, 908706011L, 908706011L, false, true));
            c84793wtA0F.A00 = C1CL.A02(fbUserSession);
            ECH.A0d(c33718FuS.A00).A04(new C30616EWi(c33718FuS, hIq, 5), AbstractC119455kA.A00(ECJ.A0a(c84793wtA0F, fbUserSession)), "MessengerContextualSuggestionFetcher");
        }
    }
}
