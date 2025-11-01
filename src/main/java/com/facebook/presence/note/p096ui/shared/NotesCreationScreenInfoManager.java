package com.facebook.presence.note.p096ui.shared;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC1519679d;
import p000X.AbstractC22352AkD;
import p000X.AbstractC26562Cfl;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BMT;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C126815yE;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22416AlG;
import p000X.C23000AvB;
import p000X.C23785BLq;
import p000X.C23786BLr;
import p000X.C273418w;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CLO;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;

/* loaded from: classes6.dex */
public final class NotesCreationScreenInfoManager {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C126815yE A03;
    public InterfaceC880948m A04;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(NotesAudienceControlType notesAudienceControlType, NotesCreationScreenInfoManager notesCreationScreenInfoManager, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(18, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(notesCreationScreenInfoManager, interfaceC09350Kg, 18);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                String strA00 = AbstractC26562Cfl.A00(notesAudienceControlType);
                C06T c06tA02 = GraphQlCallInput.A02.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strA00, "new_audience_setting");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "params");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(notesCreationScreenInfoManager.A01, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BMT.class, "MessengerNotesUpdateAudienceSettingMutation", null, null, "fbandroid", -797183022, 0, 2029661176L, 2029661176L, false, true)));
                c23000AvB.A00 = 1;
                if (C5L7.A00(settableFutureA0T, c23000AvB) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
        } catch (Exception e) {
            C18960nH.A0H("NotesCreationScreenInfoManager", "Error updating audience settings", e);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(NotesCreationScreenInfoManager notesCreationScreenInfoManager, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        GraphQLResult graphQLResult;
        HT4 ht4;
        if (C23000AvB.A01(17, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(notesCreationScreenInfoManager, interfaceC09350Kg, 17);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(67);
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((CLO) it.next()).value);
                }
                graphQlCallInputA0H.A0B("notes_nux_types", arrayListA1R);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(graphQlCallInputA0H, "params");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(notesCreationScreenInfoManager.A01, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23786BLr.class, null, "MessengerNotesCreationScreenInfoQuery", null, "fbandroid", null, 797654470, 0, 88060150L, 88060150L, false, true)));
                c23000AvB.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c23000AvB);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            graphQLResult = (GraphQLResult) objA00;
        } catch (Exception e) {
            C18960nH.A0H("NotesCreationScreenInfoManager", "Failed to fetch creation screen info", e);
            graphQLResult = null;
        }
        if (graphQLResult == null || (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) == null) {
            return null;
        }
        return ht4.A0L(-428739358, C23785BLq.class, 1251843202);
    }

    public final void A02() {
        InterfaceC880948m interfaceC880948m = this.A04;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
    }

    public final void A03(NotesAudienceControlType notesAudienceControlType) {
        this.A03.A02(notesAudienceControlType);
        C273418w.A0G(this.A02);
        if (C18N.A1X(C1CO.A05(this.A01), 72340576553932313L)) {
            AbstractC42681u7.A02(null, new C0229xfef703e6(CoroutineExceptionHandler.Key), new C22416AlG(notesAudienceControlType, this, null, 12), AbstractC93754aD.A10(), 2);
        }
    }
}
