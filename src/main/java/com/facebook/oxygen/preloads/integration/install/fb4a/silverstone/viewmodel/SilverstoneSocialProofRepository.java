package com.facebook.oxygen.preloads.integration.install.fb4a.silverstone.viewmodel;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC41827JoK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BLB;
import p000X.BLC;
import p000X.BLD;
import p000X.BLE;
import p000X.BRZ;
import p000X.BTF;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C1OB;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.JGU;

/* loaded from: classes6.dex */
public final class SilverstoneSocialProofRepository {
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C23000AvB c23000AvB;
        BTF btf;
        HT4 ht4A0J;
        if (C23000AvB.A01(8, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i2 = c23000AvB.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 8);
            }
        }
        Object objA01 = c23000AvB.A01;
        Object c25860CHg = C0AY.A02;
        int i3 = c23000AvB.A00;
        if (i3 == 0) {
            C0AX.A01(objA01);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A05("profile_picture_size", AbstractC22352AkD.A0k(i));
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BLE.class, null, "SilverstoneOnboardedBFFsFbQuery", null, "fbandroid", null, 1470574942, 0, 3935592039L, 3935592039L, false, true));
            C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
            C24750yX.A0F(c84793wtA0F);
            c23000AvB.A00 = 1;
            objA01 = AbstractC41827JoK.A01(c1obA0M, c84793wtA0F, c23000AvB);
            if (objA01 != c25860CHg) {
            }
            return c25860CHg;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA01);
        c25860CHg = (JGU) objA01;
        if (c25860CHg instanceof C25860CHg) {
            HT4 ht4 = (HT4) JGU.A01(c25860CHg);
            if (ht4 == null || (ht4A0J = C18N.A0J(ht4, BLD.class, 580247969, -86864397)) == null) {
                btf = null;
            } else {
                int intValue = ht4A0J.getIntValue(-1310734675);
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, BLC.class, -1513641622, -1273755949);
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                Iterator<E> it = immutableListA0x.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    String strA0t = ht4A0V.A0t(-265713450);
                    String strA0l = ht4A0V.A0l();
                    HT4 ht42 = (HT4) ht4A0V.A0P(BLB.class, -801090383);
                    arrayListA1R.add(new BRZ(strA0t, strA0l, ht42 != null ? ht42.A0t(816450959) : null, 6));
                }
                btf = new BTF(intValue, 9, arrayListA1R);
            }
            c25860CHg = new C25860CHg(btf);
        } else if (!(c25860CHg instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (!(c25860CHg instanceof C25860CHg)) {
            if (c25860CHg instanceof C39433Iox) {
                return new C39433Iox(C18N.A0g());
            }
            throw C18N.A16();
        }
        return c25860CHg;
    }
}
