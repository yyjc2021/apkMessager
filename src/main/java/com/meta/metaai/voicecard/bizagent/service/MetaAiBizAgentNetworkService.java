package com.meta.metaai.voicecard.bizagent.service;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AbstractC36435HSq;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C39690ItI;
import p000X.C39692ItK;
import p000X.C40338JAh;
import p000X.C40941JYv;
import p000X.C41079Jbo;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.HT4;
import p000X.IDO;
import p000X.IDP;
import p000X.IDQ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC89604Fx;
import p000X.J09;
import p000X.J1J;
import p000X.JGU;
import p000X.K8E;
import p000X.L5G;
import p000X.L5H;
import p000X.L5I;
import p000X.L5J;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MetaAiBizAgentNetworkService {
    public C4JT A00;

    /* JADX WARN: Removed duplicated region for block: B:63:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, List list, InterfaceC09350Kg interfaceC09350Kg, int i) throws Exception {
        C43308Kcq c43308KcqA02;
        List list2;
        J1J j1j;
        String strA0n;
        if (C43308Kcq.A04(36, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i2 = c43308KcqA02.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 36);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c43308KcqA02.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            long j = i * 3600000;
            try {
                Object objA0n = AbstractC93754aD.A0n(C41079Jbo.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.voicecard.bizagent.graphql.MetaAiBizAgentVoiceAttachmentsQuery.Builder");
                K8E k8e = (K8E) objA0n;
                GraphQlQueryParamSet graphQlQueryParamSet = k8e.A01;
                graphQlQueryParamSet.A07(AbstractC44809L6o.A00(66), list);
                graphQlQueryParamSet.A06("ad_id", str);
                InterfaceC89604Fx interfaceC89604FxACR = k8e.ACR();
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(j);
                interfaceC89604FxACR.setFreshCacheAgeMs(j);
                objA00 = C43308Kcq.A00(this.A00, interfaceC89604FxACR, c43308KcqA02);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA18 = (JGU) objA00;
        if (objA18 instanceof C25860CHg) {
            Object obj = (L5J) JGU.A01(objA18);
            List listA0x = obj != null ? AbstractC165607oQ.A0x((HT4) obj, IDQ.class, 123335791, -539638844) : C17700kr.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = listA0x.iterator();
            while (it.hasNext()) {
                HT4 ht4 = (HT4) ((L5H) AbstractC165607oQ.A0H((HT4) ((L5I) it.next()), IDP.class, -6272010, -1290769371));
                String strA0q = ht4.A0q();
                if (strA0q == null) {
                    strA0q = "";
                }
                String strA0i = ht4.A0i();
                if (strA0i == null) {
                    strA0i = "";
                }
                Object obj2 = (L5G) ht4.A0R(IDO.class, 2034932302);
                if (obj2 == null || (strA0n = ((HT4) obj2).A0n()) == null) {
                    strA0n = "";
                }
                String strA0t = ht4.A0t(1194530730);
                if (strA0t == null) {
                    strA0t = "";
                }
                String strA0i2 = ht4.A0i();
                if (strA0i2 == null) {
                    strA0i2 = "";
                }
                String strA0j = ht4.A0j();
                if (strA0j == null) {
                    strA0j = "";
                }
                String strA0t2 = ht4.A0t(1753008747);
                if (strA0t2 == null) {
                    strA0t2 = "";
                }
                if (strA0q.length() != 0 && strA0i.length() != 0 && strA0n.length() != 0 && strA0t.length() != 0 && strA0i2.length() != 0 && strA0j.length() != 0 && strA0t2.length() != 0) {
                    C40338JAh c40338JAh = new C40338JAh();
                    c40338JAh.A05 = strA0q;
                    c40338JAh.A04 = strA0i;
                    c40338JAh.A00 = strA0n;
                    c40338JAh.A01 = strA0t;
                    c40338JAh.A02 = strA0i2;
                    c40338JAh.A06 = strA0j;
                    c40338JAh.A03 = strA0t2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c40338JAh);
                }
            }
            objA18 = AbstractC36435HSq.A18(arrayListA0t);
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            list2 = (List) ((C25860CHg) objA18).A00;
            j1j = C39692ItK.A00;
        } else {
            if (!(objA18 instanceof C39433Iox)) {
                throw C18N.A16();
            }
            J09 j09 = new J09(((C39433Iox) objA18).A00.toString());
            C39690ItI c39690ItI = new C39690ItI();
            c39690ItI.A00 = j09;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list2 = C17700kr.A00;
            j1j = c39690ItI;
        }
        C24750yX.A0G(list2, 2);
        C40941JYv c40941JYv = new C40941JYv();
        c40941JYv.A00 = j1j;
        c40941JYv.A01 = list2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40941JYv;
    }
}
