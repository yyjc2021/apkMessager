package com.facebook.messaging.msys.thread.aibot.nullstate.network;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC1519679d;
import p000X.AbstractC16250gj;
import p000X.AbstractC18180ln;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C194579Fx;
import p000X.C194589Fy;
import p000X.C194599Fz;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C9HX;
import p000X.C9YZ;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes5.dex */
public final class AISuggestedPromptsFetcher {
    public static final AISuggestedPromptsFetcher A00 = new AISuggestedPromptsFetcher();

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, Integer num, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C29006Dkw c29006Dkw;
        Object c0ak;
        List listA0a;
        C9HX c9hx;
        HT4 ht4;
        HT4 ht4A0J;
        String str;
        if (C29006Dkw.A02(35, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i2 = c29006Dkw.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(this, interfaceC09350Kg, 35);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c29006Dkw.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    str = "META_AI_BOOKMARK";
                } else if (iIntValue == 1) {
                    str = "META_AI_FAB";
                } else if (iIntValue == 2) {
                    str = "META_AI_TAB";
                } else if (iIntValue == 3) {
                    str = "INTERSTITIAL_QP";
                } else {
                    if (iIntValue != 4) {
                        throw C18N.A16();
                    }
                    str = "GROUPS_UGC_NULL_STATE";
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "use_case"), graphQlQueryParamSetA0U, "params");
                long j = i * 3600;
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194599Fz.class, null, "GenAISuggestedPromptsQuery", null, "fbandroid", null, -1403721081, 0, 1123720140L, 1123720140L, false, true));
                c84793wtA0F.A0C(j);
                c84793wtA0F.A0B(j);
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
                c29006Dkw.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c29006Dkw);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            c0ak = (GraphQLResult) objA00;
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            C18960nH.A0O("AISuggestedPromptsFetcher", "suggested prompts fetch failed with error: %s", thA00.getMessage());
            return C17700kr.A00;
        }
        if (c0ak instanceof C0AK) {
            c0ak = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) c0ak;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C194589Fy.class, -783196533, -147557423)) == null) {
            listA0a = null;
        } else {
            listA0a = ht4A0J.A0a(539571471, C194579Fx.class);
            C24750yX.A0C(listA0a);
        }
        if (listA0a == null) {
            listA0a = C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i4 = 0;
        for (Object obj : listA0a) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            HT4 ht42 = (HT4) obj;
            String strA0m = ht42.A0m();
            Long lA0g = strA0m != null ? AbstractC18180ln.A0g(strA0m) : null;
            String strA0k = ht42.A0k();
            if (lA0g == null || strA0k == null) {
                c9hx = null;
            } else {
                long jLongValue = lA0g.longValue();
                C9YZ c9yz = C9YZ.A06;
                String strA0t = ht42.A0t(870694330);
                if (strA0t == null) {
                    strA0t = strA0k;
                }
                c9hx = new C9HX(null, null, c9yz, null, strA0k, null, null, null, strA0t, null, i4, jLongValue);
            }
            if (c9hx != null) {
                arrayListA0t.add(c9hx);
            }
            i4 = i5;
        }
        return arrayListA0t;
    }
}
