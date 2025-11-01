package com.facebook.presence.note.p096ui.shared;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.note.p096ui.nux.model.NuxStatus;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BM6;
import p000X.BM7;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C28995Dkl;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.CLO;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NotesNuxStatusManager {
    public Context A00;
    public FbUserSession A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(List list, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        if (C28995Dkl.A00(43, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 43);
            }
        }
        Object objA00 = c28995Dkl.A02;
        Object objA1R = C0AY.A02;
        int i2 = c28995Dkl.A00;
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
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A01, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BM7.class, null, "MessengerNotesNuxStatus", null, "fbandroid", null, -1360720681, 0, 513365642L, 513365642L, false, true)));
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
            if (objA00 != objA1R) {
            }
            return objA1R;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA00;
        C24750yX.A0F(abstractC1519679d);
        HT4 ht4 = (HT4) abstractC1519679d.A03;
        if (ht4 == null) {
            return C17700kr.A00;
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4, BM6.class, -745596998, -1571187174);
        objA1R = AnonymousClass177.A1R(immutableListA0x);
        Iterator<E> it2 = immutableListA0x.iterator();
        while (it2.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it2);
            objA1R.add(new NuxStatus(Integer.valueOf(ht4A0V.getIntValue(83594556)), ht4A0V.A0t(392829670), ht4A0V.hasFieldValue(83594556)));
        }
        return objA1R;
    }
}
