package com.meta.metaai.messaging.peoplesummary.repository;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C38093I7i;
import p000X.C39433Iox;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.EnumC84823wx;
import p000X.InterfaceC09350Kg;
import p000X.JGU;

/* loaded from: classes8.dex */
public final class PeopleSummaryRepository {
    public C4JT A00;
    public AnonymousClass473 A01;

    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        C43308Kcq c43308KcqA02;
        Object obj;
        Boolean boolValueOf;
        if (C43308Kcq.A04(15, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i2 = c43308KcqA02.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 15);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c43308KcqA02.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("contact_id", str);
            graphQlQueryParamSetA0U.A05("summary_last_seen_timestamp_in_sec", AbstractC22352AkD.A0k((int) j));
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38093I7i.class, null, "ContextualPillEligibilityQuery", null, "fbandroid", null, 462451985, 0, 3093056861L, 3093056861L, false, true));
            long jA04 = AbstractC22355AkG.A04(i);
            ((AbstractC91064Mx) c84793wtA0F).A03 = jA04;
            c84793wtA0F.A04 = jA04;
            c84793wtA0F.A08 = EnumC84823wx.A03;
            objA00 = C43308Kcq.A00(this.A00, c84793wtA0F, c43308KcqA02);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        if (jgu instanceof C25860CHg) {
            TreeJNI treeJNI = (TreeJNI) JGU.A01(jgu);
            obj = null;
            if (treeJNI != null && (boolValueOf = Boolean.valueOf(treeJNI.getBooleanValue(-2099855529))) != null) {
                return AbstractC36435HSq.A18(boolValueOf);
            }
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            obj = ((C39433Iox) jgu).A00;
        }
        return C39433Iox.A00(obj);
    }
}
