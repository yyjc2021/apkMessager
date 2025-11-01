package com.facebook.presence.note.graphql.customaudience;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC18180ln;
import p000X.AbstractC22356AkH;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BTS;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C23000AvB;
import p000X.C31519Enz;
import p000X.C31520Eo2;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.ECI;
import p000X.Eo0;
import p000X.Eo1;
import p000X.Eo3;
import p000X.Eo4;
import p000X.Eo5;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class GraphQLNotesCustomAudienceFetcher {
    public FbUserSession A00;

    /* JADX WARN: Removed duplicated region for block: B:94:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ArrayList arrayListA0y;
        ArrayList arrayListA0y2;
        Long lA0g;
        Long lA0g2;
        if (C23000AvB.A01(10, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 10);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A00, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(Eo5.class, null, "MessengerNotesCustomAudienceQuery", null, "fbandroid", null, -1653756085, 0, 1831504615L, 1831504615L, false, true)));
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
        if (ht4 != null && (ht4A0J = C18N.A0J(ht4, Eo4.class, -820871339, -1602054189)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, Eo3.class, 634288632, -1325561415)) != null) {
            HT4 ht4A0J3 = C18N.A0J(ht4A0J2, Eo0.class, -1415901392, -583557326);
            if (ht4A0J3 != null) {
                ImmutableList immutableListA0a = ht4A0J3.A0a(799358170, C31519Enz.class);
                arrayListA0y = AbstractC22356AkH.A0y(immutableListA0a);
                Iterator<E> it = immutableListA0a.iterator();
                while (it.hasNext()) {
                    String strA12 = ECI.A12(it);
                    if (strA12 != null && (lA0g2 = AbstractC18180ln.A0g(strA12)) != null) {
                        arrayListA0y.add(lA0g2);
                    }
                }
            } else {
                arrayListA0y = null;
            }
            HT4 ht4A0J4 = C18N.A0J(ht4A0J2, C31520Eo2.class, 2045995892, 89683352);
            if (ht4A0J4 != null) {
                ImmutableList immutableListA0a2 = ht4A0J4.A0a(-267621607, Eo1.class);
                arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0a2);
                Iterator<E> it2 = immutableListA0a2.iterator();
                while (it2.hasNext()) {
                    String strA122 = ECI.A12(it2);
                    if (strA122 != null && (lA0g = AbstractC18180ln.A0g(strA122)) != null) {
                        arrayListA0y2.add(lA0g);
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
