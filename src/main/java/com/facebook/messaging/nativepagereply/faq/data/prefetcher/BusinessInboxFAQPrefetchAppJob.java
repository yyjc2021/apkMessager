package com.facebook.messaging.nativepagereply.faq.data.prefetcher;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseSuggestedQuestionListModel;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass237;
import p000X.C153927Hf;
import p000X.C179398by;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C29931Lm;
import p000X.C32987Fgk;
import p000X.C3M4;
import p000X.C84783ws;
import p000X.C84793wt;

/* loaded from: classes4.dex */
public final class BusinessInboxFAQPrefetchAppJob {
    public static final void A00() {
        ImmutableList immutableList;
        AbstractC272018e.A05(68091);
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        C24750yX.A0G(fbUserSessionA02, 1);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSessionA02, 66612);
        if (AnonymousClass237.A00()) {
            C32987Fgk c32987Fgk = (C32987Fgk) AbstractC29061Hl.A06(fbUserSessionA02, 100674);
            c32987Fgk.A01("prefetch_job");
            AutomatedResponseSuggestedQuestionListModel automatedResponseSuggestedQuestionListModelA01 = ((C179398by) c29931Lm.get()).A01();
            if (automatedResponseSuggestedQuestionListModelA01 == null || (immutableList = automatedResponseSuggestedQuestionListModelA01.A00) == null || immutableList.isEmpty()) {
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, c32987Fgk.A07, "page_id"), graphQlQueryParamSetA0U, "input");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C153927Hf.class, null, "BusinessInboxCustomFAQSuggestedQuestionsQuery", null, "fbandroid", null, -1583360090, 0, 2778213199L, 2778213199L, false, true));
                C1OB c1obA02 = C1O9.A02(c32987Fgk.A01);
                AbstractC93734aB.A1N(c84793wtA0F, 367103207806489L);
                C273418w.A0J(c32987Fgk.A02, c32987Fgk.A05, c1obA02.A06(c84793wtA0F));
            }
            if (C18P.A1O()) {
                if (C18N.A1V(C1DO.A07, C1CO.A08(), 36317375871660454L)) {
                    FbSharedPreferences fbSharedPreferences = ((C3M4) AbstractC272018e.A05(82342)).A00;
                    if (fbSharedPreferences.Ac7(C3M4.A01(fbUserSessionA02), false)) {
                        return;
                    }
                    if (fbSharedPreferences.Ac7(C3M4.A00(fbUserSessionA02), false) && !fbSharedPreferences.Ac7(C3M4.A01(fbUserSessionA02), false)) {
                        C18N.A1I(fbSharedPreferences.edit(), C3M4.A00(fbUserSessionA02), false);
                    }
                    C18N.A1I(fbSharedPreferences.edit(), C3M4.A00(fbUserSessionA02), true);
                }
            }
        }
    }
}
