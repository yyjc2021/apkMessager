package com.facebook.presence.note.graphql.customaudience;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC22356AkH;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BTS;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C31514Enu;
import p000X.C31515Env;
import p000X.C31516Enw;
import p000X.C31517Enx;
import p000X.C31518Eny;
import p000X.C5L7;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.ECI;
import p000X.EZI;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class GraphQLNotesCustomAudienceMutator {
    public FbUserSession A00;

    /* JADX WARN: Removed duplicated region for block: B:105:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(NotesAudienceListType notesAudienceListType, ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        String str;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ArrayList arrayListA0y;
        ArrayList arrayListA0y2;
        if (C23000AvB.A01(11, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 11);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlCallInput ezi = new EZI(82);
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                C18N.A1L(it.next(), arrayListA1R);
            }
            ezi.A0B("user_ids", arrayListA1R);
            C24750yX.A0G(notesAudienceListType, 0);
            int iOrdinal = notesAudienceListType.ordinal();
            if (iOrdinal == 0) {
                str = "ALLOWLIST";
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                str = "BLOCKLIST";
            }
            ezi.A0A("audience_list_type", str);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "data");
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A00, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31518Eny.class, "MessengerNotesCustomAudienceMutation", null, "data", "fbandroid", 1019029121, 128, 1330064513L, 1330064513L, false, true)));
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
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C31517Enx.class, -767330313, -1147702313)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C31516Enw.class, 1079612022, 2106278935)) != null) {
            HT4 ht4A0J3 = C18N.A0J(ht4A0J2, C31515Env.class, -1415901392, -398015064);
            if (ht4A0J3 != null) {
                ImmutableList immutableListA0a = ht4A0J3.A0a(956379542, C31514Enu.class);
                arrayListA0y = AbstractC22356AkH.A0y(immutableListA0a);
                Iterator<E> it2 = immutableListA0a.iterator();
                while (it2.hasNext()) {
                    String strA12 = ECI.A12(it2);
                    if (strA12 != null) {
                        arrayListA0y.add(new Long(Long.parseLong(strA12)));
                    }
                }
            } else {
                arrayListA0y = null;
            }
            HT4 ht4A0J4 = C18N.A0J(ht4A0J2, C31515Env.class, -1415901392, -398015064);
            if (ht4A0J4 != null) {
                ImmutableList immutableListA0a2 = ht4A0J4.A0a(956379542, C31514Enu.class);
                arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0a2);
                Iterator<E> it3 = immutableListA0a2.iterator();
                while (it3.hasNext()) {
                    String strA122 = ECI.A12(it3);
                    if (strA122 != null) {
                        arrayListA0y2.add(new Long(Long.parseLong(strA122)));
                    }
                }
            } else {
                arrayListA0y2 = null;
            }
            if (arrayListA0y != null || arrayListA0y2 != null) {
                return new BTS(arrayListA0y, arrayListA0y2, 36);
            }
        }
        return null;
    }
}
