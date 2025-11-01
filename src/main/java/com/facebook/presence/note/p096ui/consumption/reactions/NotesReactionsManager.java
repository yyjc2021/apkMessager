package com.facebook.presence.note.p096ui.consumption.reactions;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BMW;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C126805yC;
import p000X.C154047Hr;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C1O9;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C5yB;
import p000X.C5yD;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public final class NotesReactionsManager {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        NotesReactionsManager notesReactionsManager;
        GraphQLResult graphQLResult;
        ImmutableList immutableListA0c;
        HT4 ht4;
        if (C28995Dkl.A00(41, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 41);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C58472je c58472je = new C58472je(30);
            c58472je.A0B("note_ids", C24750yX.A07(str));
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(c58472je, "params");
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A01, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C5yB.class, null, "MessengerNoteReactions", null, "fbandroid", null, 1165310218, 0, 1093811933L, 1093811933L, false, true)));
                c28995Dkl.A01 = this;
                c28995Dkl.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
                if (objA00 != c0ay) {
                    notesReactionsManager = this;
                }
            } catch (Exception e) {
                e = e;
                notesReactionsManager = this;
                C18960nH.A0H("NotesReactionsManager", "Failed to fetch reactions", e);
                graphQLResult = null;
                if (graphQLResult != null) {
                    immutableListA0c = null;
                    if (immutableListA0c != null) {
                    }
                    return C17700kr.A00;
                }
                return c0ay;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
            return objA00;
        }
        notesReactionsManager = (NotesReactionsManager) c28995Dkl.A01;
        try {
            C0AX.A01(objA00);
        } catch (Exception e2) {
            e = e2;
            C18960nH.A0H("NotesReactionsManager", "Failed to fetch reactions", e);
            graphQLResult = null;
            if (graphQLResult != null) {
            }
            return c0ay;
        }
        graphQLResult = (GraphQLResult) objA00;
        if (graphQLResult != null && (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) != null) {
            ImmutableList immutableListA0c2 = ht4.A0c(-610966154, C126805yC.class, 1841725082);
            C24750yX.A0C(immutableListA0c2);
            HT4 ht42 = (HT4) AbstractC12100Xa.A0V(immutableListA0c2);
            if (ht42 != null) {
                immutableListA0c = ht42.A0c(444092406, C5yD.class, 1073667403);
                C24750yX.A0C(immutableListA0c);
            }
            if (immutableListA0c != null) {
            }
            return C17700kr.A00;
        }
        immutableListA0c = null;
        if (immutableListA0c != null || immutableListA0c.isEmpty()) {
            return C17700kr.A00;
        }
        ReactionsUtils reactionsUtils = (ReactionsUtils) C273418w.A0D(notesReactionsManager.A02);
        Context context = notesReactionsManager.A00;
        FbUserSession fbUserSession = notesReactionsManager.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC93734aB.A0V(it).A0M(1639965631, BMW.class, 109770076));
        }
        c28995Dkl.A01 = null;
        c28995Dkl.A00 = 2;
        Object objA01 = reactionsUtils.A01(context, fbUserSession, arrayListA1R, c28995Dkl);
        if (objA01 != c0ay) {
            return objA01;
        }
        return c0ay;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(String str, String str2) {
        String str3;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "note_id");
        C273418w.A0G(this.A02);
        String str4 = "ANGRY";
        switch (str.hashCode()) {
            case 377643:
                if (!str.equals("\u2764\ufe0f")) {
                    str4 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    break;
                } else {
                    str4 = "LOVE";
                    break;
                }
            case 1772464:
                if (str.equals("\u1f44d")) {
                    str4 = "LIKE";
                    break;
                }
                break;
            case 1772905:
                if (str.equals("\u1f606")) {
                    str4 = "HAHA";
                    break;
                }
                break;
            case 1772931:
                str3 = "\u1f620";
                if (!str.equals(str3)) {
                }
                break;
            case 1772932:
                str3 = "\u1f621";
                if (!str.equals(str3)) {
                }
                break;
            case 1772933:
                if (str.equals("\u1f622")) {
                    str4 = "SAD";
                    break;
                }
                break;
            case 1772945:
                if (str.equals("\u1f62e")) {
                    str4 = "WOW";
                    break;
                }
                break;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str4, "reaction_type");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "params");
        C1O9.A02(this.A01).A06(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C154047Hr.class, "FbMsgrNoteSendReactionMutation", null, null, "fbandroid", -624855668, 0, 335309838L, 335309838L, false, true)));
    }
}
