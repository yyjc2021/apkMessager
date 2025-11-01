package com.facebook.presence.note.p096ui.consumption.reactions;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BMC;
import p000X.BMD;
import p000X.BME;
import p000X.BMF;
import p000X.BMW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NotePromptResponseReactionsManager {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        NotePromptResponseReactionsManager notePromptResponseReactionsManager;
        GraphQLResult graphQLResult;
        ImmutableList immutableListA0x;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0K;
        if (C28995Dkl.A00(40, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 40);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("prompt_response_id", str);
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A01, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BMF.class, null, "MessengerNotesPromptResponseLightweightReactionsQuery", null, "fbandroid", null, -537237532, 0, 2258460083L, 2258460083L, false, true)));
                c28995Dkl.A01 = this;
                c28995Dkl.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
                if (objA00 != c0ay) {
                    notePromptResponseReactionsManager = this;
                }
            } catch (Exception e) {
                e = e;
                notePromptResponseReactionsManager = this;
                C18960nH.A0H("NotePromptResponseReactionsManager", AbstractC93724aA.A00(685), e);
                graphQLResult = null;
                if (graphQLResult == null) {
                    if (immutableListA0x != null) {
                    }
                    return C17700kr.A00;
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
            return objA00;
        }
        notePromptResponseReactionsManager = (NotePromptResponseReactionsManager) c28995Dkl.A01;
        try {
            C0AX.A01(objA00);
        } catch (Exception e2) {
            e = e2;
            C18960nH.A0H("NotePromptResponseReactionsManager", AbstractC93724aA.A00(685), e);
            graphQLResult = null;
            if (graphQLResult == null) {
            }
        }
        graphQLResult = (GraphQLResult) objA00;
        immutableListA0x = (graphQLResult == null || (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) == null || (ht4A0J = C18N.A0J(ht4, BME.class, 1386270718, -1708923653)) == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0J, BMD.class, -793845249, 106213907)) == null) ? null : AbstractC165607oQ.A0x(ht4A0K, BMC.class, 444092406, -1161952298);
        if (immutableListA0x != null || immutableListA0x.isEmpty()) {
            return C17700kr.A00;
        }
        ReactionsUtils reactionsUtils = (ReactionsUtils) C273418w.A0D(notePromptResponseReactionsManager.A02);
        Context context = notePromptResponseReactionsManager.A00;
        FbUserSession fbUserSession = notePromptResponseReactionsManager.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
        Iterator<E> it = immutableListA0x.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(it), BMW.class, 1639965631, 109770076));
        }
        c28995Dkl.A01 = null;
        c28995Dkl.A00 = 2;
        Object objA01 = reactionsUtils.A01(context, fbUserSession, arrayListA1R, c28995Dkl);
        return objA01 == c0ay ? c0ay : objA01;
    }
}
