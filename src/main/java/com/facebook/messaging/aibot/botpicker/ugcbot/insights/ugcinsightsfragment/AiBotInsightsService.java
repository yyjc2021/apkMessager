package com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BDJ;
import p000X.BDK;
import p000X.BDL;
import p000X.BDM;
import p000X.BDN;
import p000X.BDO;
import p000X.BDP;
import p000X.BDQ;
import p000X.BDR;
import p000X.BDS;
import p000X.BDT;
import p000X.BRC;
import p000X.BSX;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C22460Am0;
import p000X.C23579BDs;
import p000X.C23580BDt;
import p000X.C23581BDu;
import p000X.C23582BDv;
import p000X.C23864BOr;
import p000X.C24750yX;
import p000X.C29009Dkz;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.CMI;
import p000X.EnumC25983CMd;
import p000X.EnumC25989CMj;
import p000X.EnumC25990CMk;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiBotInsightsService {
    /* JADX WARN: Removed duplicated region for block: B:114:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        C22460Am0 c22460Am0;
        SettableFuture settableFutureA0T;
        Object obj;
        Object objA0u;
        Throwable thA00;
        int i3;
        ArrayList arrayListA0t;
        String message;
        HT4 ht4;
        HT4 ht4A0J;
        Object next;
        int intValue;
        Iterator<E> it;
        Object obj2 = str2;
        if (C22460Am0.A02(44, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i4 = c22460Am0.A00;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i4 - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 44);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i5 = c22460Am0.A00;
        if (i5 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            boolean zA1E = AbstractC22364AkP.A1E(graphQlQueryParamSetA0U, str);
            graphQlQueryParamSetA0U.A05("start_iso_time", Integer.valueOf(i));
            graphQlQueryParamSetA0U.A05("end_iso_time", Integer.valueOf(i2));
            try {
                settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23582BDv.class, null, "MSGAIPersonaInsights", null, "fbandroid", null, 1163010110, zA1E ? 1 : 0, 1349745482L, 1349745482L, zA1E, true)));
            } catch (Throwable th) {
                th = th;
            }
            try {
                c22460Am0.A01 = obj2;
                c22460Am0.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                obj = obj2;
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                obj = obj2;
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                BRC brc = new BRC();
                brc.A02 = i3;
                brc.A01 = i3;
                brc.A00 = i3;
                brc.A03 = i3;
                brc.A05 = arrayListA0t;
                brc.A04 = message;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return brc;
            }
        } else {
            if (i5 != 1) {
                throw AnonymousClass001.A0N();
            }
            obj2 = c22460Am0.A01;
            obj = obj2;
            try {
                C0AX.A01(objA00);
            } catch (Throwable th3) {
                th = th3;
                objA0u = AbstractC22352AkD.A0u(th);
                obj = obj2;
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                BRC brc2 = new BRC();
                brc2.A02 = i3;
                brc2.A01 = i3;
                brc2.A00 = i3;
                brc2.A03 = i3;
                brc2.A05 = arrayListA0t;
                brc2.A04 = message;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return brc2;
            }
        }
        objA0u = (GraphQLResult) objA00;
        thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            message = thA00.getMessage();
            if (message == null) {
                message = "";
            }
            i3 = -1;
            arrayListA0t = AnonymousClass001.A0t();
        } else {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C23581BDu.class, 1687843531, 9954552)) != null) {
                C24750yX.A0G(obj, 1);
                int intValue2 = ht4A0J.getIntValue(-462094004);
                Iterator<E> it2 = AbstractC165607oQ.A0x(ht4A0J, C23580BDt.class, 1549652383, -46299306).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    CMI cmi = (CMI) ((HT4) next).A0h(CMI.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 103118019);
                    if (C24750yX.areEqual(cmi != null ? cmi.name() : null, obj)) {
                        break;
                    }
                }
                TreeJNI treeJNI = (TreeJNI) next;
                if (treeJNI != null) {
                    intValue = treeJNI.getIntValue(111972721);
                    int i6 = intValue > 0 ? intValue2 / intValue : 0;
                    int intValue3 = ht4A0J.getIntValue(1370729227);
                    ImmutableList immutableListA0c = ht4A0J.A0c(298312497, C23579BDs.class, -913462653);
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                    it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        String strA0t = ht4A0V.A0t(3076014);
                        if (strA0t != null) {
                            arrayListA0y.add(C18O.A0y(strA0t, ht4A0V.getIntValue(111972721)));
                        }
                    }
                    ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0y);
                    BRC brc3 = new BRC();
                    brc3.A02 = intValue2;
                    brc3.A01 = intValue;
                    brc3.A00 = i6;
                    brc3.A03 = intValue3;
                    brc3.A05 = arrayListA0v;
                    brc3.A04 = "";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return brc3;
                }
                intValue = 0;
                int intValue32 = ht4A0J.getIntValue(1370729227);
                ImmutableList immutableListA0c2 = ht4A0J.A0c(298312497, C23579BDs.class, -913462653);
                ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0c2);
                it = immutableListA0c2.iterator();
                while (it.hasNext()) {
                }
                ArrayList arrayListA0v2 = AnonymousClass001.A0v(arrayListA0y2);
                BRC brc32 = new BRC();
                brc32.A02 = intValue2;
                brc32.A01 = intValue;
                brc32.A00 = i6;
                brc32.A03 = intValue32;
                brc32.A05 = arrayListA0v2;
                brc32.A04 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return brc32;
            }
            i3 = -1;
            arrayListA0t = AnonymousClass001.A0t();
            message = "";
        }
        BRC brc22 = new BRC();
        brc22.A02 = i3;
        brc22.A01 = i3;
        brc22.A00 = i3;
        brc22.A03 = i3;
        brc22.A05 = arrayListA0t;
        brc22.A04 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return brc22;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        String strA0l;
        String strA0t;
        String strA0l2;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        String strA0t2;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        Enum enumA0g;
        Enum enumA0h;
        Enum enumA0h2;
        HT4 ht4A0I;
        HT4 ht4A0I2;
        HT4 ht4A0J6;
        HT4 ht4A0J7;
        HT4 ht4A0J8;
        HT4 ht4A0J9;
        if (C29009Dkz.A03(34, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 34);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("search_query", "");
                objA00 = C29009Dkz.A00(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BDT.class, null, "MSGAIFetchViewerCreatedGenaiPersonas", null, "fbandroid", null, 809752845, 0, 3241710506L, 3241710506L, false, true)), c29009DkzA01);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (C0AW.A00(objA0u) == null) {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, BDS.class, -1285826590, -1797481904)) != null) {
                ImmutableList immutableListA0b = ht4A0J.A0b(1859756022, BDR.class);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                Iterator<E> it = immutableListA0b.iterator();
                while (it.hasNext()) {
                    C23864BOr c23864BOr = (C23864BOr) AbstractC93734aB.A0V(it).A0T(C23864BOr.class, 1808453918);
                    if (c23864BOr != null) {
                        String strA0m = c23864BOr.A0m();
                        BDM bdmA0w = c23864BOr.A0w();
                        if (bdmA0w == null || (strA0l = bdmA0w.A0l()) == null) {
                            BDQ bdqA0x = c23864BOr.A0x();
                            strA0l = bdqA0x != null ? bdqA0x.A0l() : null;
                        }
                        BDM bdmA0w2 = c23864BOr.A0w();
                        if (bdmA0w2 == null || (strA0t = bdmA0w2.A0t(-174080651)) == null) {
                            BDQ bdqA0x2 = c23864BOr.A0x();
                            strA0t = bdqA0x2 != null ? bdqA0x2.A0t(-174080651) : null;
                        }
                        BDM bdmA0w3 = c23864BOr.A0w();
                        if (bdmA0w3 == null || (ht4A0J8 = C18N.A0J(bdmA0w3, BDL.class, -678441044, -1862178251)) == null || (ht4A0J9 = C18N.A0J(ht4A0J8, BDK.class, 554498791, -2097724131)) == null || (strA0l2 = ht4A0J9.A0l()) == null) {
                            BDQ bdqA0x3 = c23864BOr.A0x();
                            strA0l2 = (bdqA0x3 == null || (ht4A0J2 = C18N.A0J(bdqA0x3, BDP.class, -678441044, -1483212518)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, BDO.class, 554498791, -77537149)) == null) ? null : ht4A0J3.A0l();
                        }
                        BDM bdmA0w4 = c23864BOr.A0w();
                        if (bdmA0w4 == null || (ht4A0J6 = C18N.A0J(bdmA0w4, BDL.class, -678441044, -1862178251)) == null || (ht4A0J7 = C18N.A0J(ht4A0J6, BDK.class, 554498791, -2097724131)) == null || (strA0t2 = ht4A0J7.A0t(178029014)) == null) {
                            BDQ bdqA0x4 = c23864BOr.A0x();
                            strA0t2 = (bdqA0x4 == null || (ht4A0J4 = C18N.A0J(bdqA0x4, BDP.class, -678441044, -1483212518)) == null || (ht4A0J5 = C18N.A0J(ht4A0J4, BDO.class, 554498791, -77537149)) == null) ? null : ht4A0J5.A0t(178029014);
                        }
                        BDM bdmA0w5 = c23864BOr.A0w();
                        if (bdmA0w5 == null || (enumA0g = AbstractC22363AkO.A0g(bdmA0w5)) == null) {
                            BDQ bdqA0x5 = c23864BOr.A0x();
                            enumA0g = bdqA0x5 != null ? AbstractC22363AkO.A0g(bdqA0x5) : null;
                        }
                        boolean zA1W = C18O.A1W(enumA0g, EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED);
                        BDM bdmA0w6 = c23864BOr.A0w();
                        if (bdmA0w6 == null || (enumA0h = bdmA0w6.A0h(EnumC25990CMk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1826673693)) == null) {
                            BDQ bdqA0x6 = c23864BOr.A0x();
                            enumA0h = bdqA0x6 != null ? bdqA0x6.A0h(EnumC25990CMk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1826673693) : null;
                        }
                        BDM bdmA0w7 = c23864BOr.A0w();
                        if (bdmA0w7 == null || (ht4A0I2 = AbstractC22364AkP.A0I(bdmA0w7, BDJ.class, 1651845194)) == null || (enumA0h2 = ht4A0I2.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -390933201)) == null) {
                            BDQ bdqA0x7 = c23864BOr.A0x();
                            enumA0h2 = (bdqA0x7 == null || (ht4A0I = AbstractC22364AkP.A0I(bdqA0x7, BDN.class, -708419589)) == null) ? null : ht4A0I.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -390933201);
                        }
                        boolean zA1W2 = C18O.A1W(enumA0h, EnumC25990CMk.YES);
                        boolean z = enumA0h2 == EnumC25983CMd.ONLY_ME;
                        if (strA0m != null && strA0m.length() != 0 && strA0l != null && strA0l.length() != 0) {
                            arrayListA0y.add(new BSX(Boolean.valueOf(zA1W), Boolean.valueOf(zA1W2), Boolean.valueOf(z), strA0l, strA0m, strA0t, strA0l2, strA0t2));
                        }
                    }
                }
                return arrayListA0y;
            }
        }
        return C17700kr.A00;
    }
}
