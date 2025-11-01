package com.facebook.messaging.aibot.botpicker.ugcbot.remix.service;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC26263CaY;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.BE0;
import p000X.BE1;
import p000X.BE2;
import p000X.BE3;
import p000X.BE4;
import p000X.BE5;
import p000X.BFN;
import p000X.BFP;
import p000X.BSQ;
import p000X.BTD;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22381Akh;
import p000X.C23583BDw;
import p000X.C23584BDx;
import p000X.C23585BDy;
import p000X.C23586BDz;
import p000X.C23591BEe;
import p000X.C23594BEh;
import p000X.C23595BEi;
import p000X.C23939BRq;
import p000X.C23949BSm;
import p000X.C23957BSu;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29009Dkz;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CMC;
import p000X.D2S;
import p000X.D9M;
import p000X.EnumC25983CMd;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiBotRemixService {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0347  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        String message;
        C17700kr c17700kr;
        C22381Akh c22381Akh;
        C23939BRq c23939BRq;
        HT4 ht4;
        HT4 ht4A0J;
        String strA0m;
        String strA0l;
        String strA0l2;
        String strA0j;
        C23591BEe c23591BEe;
        String strA0t;
        String strA0t2;
        String strA0t3;
        ImmutableList immutableListA0R;
        List listA0t;
        List listA1R;
        String strA0t4;
        List listA0m;
        BSQ bsqA00;
        BFP bfp;
        BFN bfn;
        HT4 ht4A0O;
        HT4 ht4A0O2;
        if (C29009Dkz.A03(37, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 37);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str2, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str2, "input_description");
                C06T.A00(c06tA0Q, "REMIXED_AI_V0", "configuration_type");
                C06T.A00(c06tA0Q, UUID.randomUUID().toString(), "client_mutation_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, "remixed_persona_id");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                objA00 = C29009Dkz.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BE5.class, "MSGAIRemixCreationRemixQuickCreateAiMutation", null, "input", "fbandroid", 26675348, 384, 2959915836L, 2959915836L, false, true)), c29009DkzA01);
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
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            message = thA00.getMessage();
            if (message == null) {
                message = "";
            }
            c17700kr = C17700kr.A00;
            c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
            C24750yX.A0G(c17700kr, 12);
            c23939BRq = new C23939BRq();
            C23939BRq.A00(c23939BRq);
            c23939BRq.A01 = null;
        } else {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, BE4.class, 1865345030, 379255764)) != null) {
                HT4 ht4A0F = AbstractC22363AkO.A0F(ht4A0J, BE3.class, 495115469);
                String strA0m2 = ht4A0J.A0m();
                if (ht4A0F != null) {
                    strA0m = ht4A0F.A0m();
                    strA0l = ht4A0F.A0l();
                    strA0l2 = AbstractC22363AkO.A0l(ht4A0F);
                    strA0j = ht4A0F.A0j();
                    c23591BEe = (C23591BEe) ht4A0F.A0W(C23591BEe.class, -1296403423, 42196336, 84938181);
                    HT4 ht4A0O3 = AbstractC22353AkE.A0O(ht4A0F, BE2.class, -592467095, 42196336, 1056243213);
                    String strA0t5 = ht4A0O3 != null ? ht4A0O3.A0t(-1471857336) : null;
                    LinkedHashMap linkedHashMapA01 = D9M.A01(c23591BEe);
                    EnumC25983CMd enumC25983CMd = c23591BEe == null ? (EnumC25983CMd) c23591BEe.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -390933201) : null;
                    List listA02 = D9M.A02(c23591BEe, false);
                    if (ht4A0F == null) {
                        strA0t = ht4A0F.A0t(1494782724);
                        strA0t2 = ht4A0F.A0t(-1600778267);
                        strA0t3 = ht4A0F.A0t(662274248);
                        immutableListA0R = AbstractC93764aE.A0R(ht4A0F, 97187719);
                        int i3 = 0;
                        List listA1H = AbstractC16250gj.A1H(ht4A0F.A0t(348896008), ht4A0F.A0t(348896009), ht4A0F.A0t(348896010));
                        List listA1H2 = AbstractC16250gj.A1H(ht4A0F.A0t(844919522), ht4A0F.A0t(844919523), ht4A0F.A0t(844919524));
                        listA0t = AnonymousClass001.A0t();
                        for (Object obj : listA1H) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            if (obj != null && listA1H2.get(i3) != null) {
                                Object obj2 = listA1H2.get(i3);
                                if (obj2 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                AbstractC22356AkH.A1V(obj, obj2, listA0t);
                            }
                            i3 = i4;
                        }
                    } else {
                        strA0t = null;
                        strA0t2 = null;
                        strA0t3 = null;
                        immutableListA0R = null;
                        listA0t = C17700kr.A00;
                    }
                    if (ht4A0F != null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0F, C23595BEi.class, 971310463, 42196336, 1188398167)) == null || AbstractC165607oQ.A0x(ht4A0O, C23594BEh.class, -204096905, 709218936).isEmpty() || (ht4A0O2 = AbstractC22353AkE.A0O(ht4A0F, C23595BEi.class, 971310463, 42196336, 1188398167)) == null) {
                        listA1R = C17700kr.A00;
                    } else {
                        ImmutableList immutableListA0c = ht4A0O2.A0c(-204096905, C23594BEh.class, 709218936);
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                        Iterator it = immutableListA0c.iterator();
                        while (it.hasNext()) {
                            AbstractC22364AkP.A1B(arrayListA0y, it);
                        }
                        listA1R = AnonymousClass177.A1R(arrayListA0y);
                        Iterator it2 = arrayListA0y.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                            String strA0l3 = ht4A0V.A0l();
                            if (strA0l3 == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            String strA0j2 = ht4A0V.A0j();
                            CMC cmc = (CMC) ht4A0V.A0g(CMC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            if (cmc == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            listA1R.add(new C23949BSm(cmc, strA0l3, strA0j2, ht4A0V.getBooleanValue(-109284052)));
                        }
                    }
                    if (ht4A0F == null) {
                        strA0t4 = ht4A0F.A0t(1365360682);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        String strA0t6 = ht4A0F.A0t(-1807731308);
                        if (strA0t6 == null) {
                            strA0t6 = "";
                        }
                        arrayListA0t.add(strA0t6);
                        arrayListA0t.add(AbstractC22356AkH.A0r(ht4A0F, -1807731307));
                        String strA0t7 = ht4A0F.A0t(-1807731306);
                        arrayListA0t.add(strA0t7 != null ? strA0t7 : "");
                        listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                    } else {
                        strA0t4 = null;
                        listA0m = C17700kr.A00;
                    }
                    if (ht4A0F != null || (bfn = (BFN) ht4A0F.A0W(BFN.class, 1490472999, 42196336, 1110729959)) == null) {
                        bsqA00 = null;
                        if (ht4A0F != null) {
                            bfp = null;
                        }
                        List listA03 = D9M.A03(bfp);
                        if (strA0m2 == null && strA0m2.length() != 0 && strA0l != null && strA0l.length() != 0 && strA0j != null && strA0j.length() != 0 && strA0t3 != null && strA0t3.length() != 0 && strA0t != null && strA0t.length() != 0 && strA0t5 != null && strA0t5.length() != 0) {
                            C22381Akh c22381Akh2 = new C22381Akh(enumC25983CMd, strA0t4, listA02, immutableListA0R != null ? AbstractC12100Xa.A0m(immutableListA0R) : C17700kr.A00, listA0t, listA1R, listA0m, linkedHashMapA01, 256);
                            c23939BRq = new C23939BRq();
                            c23939BRq.A05 = strA0l;
                            c23939BRq.A04 = strA0j;
                            c23939BRq.A06 = strA0t;
                            c23939BRq.A03 = strA0t2;
                            c23939BRq.A09 = strA0m2;
                            c23939BRq.A0A = strA0m;
                            c23939BRq.A0C = strA0l2;
                            c23939BRq.A0B = strA0t5;
                            c23939BRq.A08 = strA0t5;
                            c23939BRq.A07 = strA0t3;
                            c23939BRq.A01 = bsqA00;
                            c23939BRq.A0D = listA03;
                            c23939BRq.A00 = c22381Akh2;
                            c23939BRq.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c23939BRq;
                        }
                        message = "";
                        c17700kr = C17700kr.A00;
                        c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
                        C24750yX.A0G(c17700kr, 12);
                        c23939BRq = new C23939BRq();
                        C23939BRq.A00(c23939BRq);
                        c23939BRq.A01 = null;
                    } else {
                        bsqA00 = D9M.A00(bfn);
                    }
                    bfp = (BFP) ht4A0F.A0W(BFP.class, -781714344, 42196336, 461431403);
                    List listA032 = D9M.A03(bfp);
                    if (strA0m2 == null) {
                    }
                    message = "";
                    c17700kr = C17700kr.A00;
                    c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
                    C24750yX.A0G(c17700kr, 12);
                    c23939BRq = new C23939BRq();
                    C23939BRq.A00(c23939BRq);
                    c23939BRq.A01 = null;
                } else {
                    strA0m = null;
                    strA0l = null;
                    strA0l2 = null;
                    strA0j = null;
                    c23591BEe = null;
                }
                LinkedHashMap linkedHashMapA012 = D9M.A01(c23591BEe);
                if (c23591BEe == null) {
                }
                List listA022 = D9M.A02(c23591BEe, false);
                if (ht4A0F == null) {
                }
                if (ht4A0F != null) {
                    listA1R = C17700kr.A00;
                    if (ht4A0F == null) {
                    }
                    if (ht4A0F != null) {
                        bsqA00 = null;
                        if (ht4A0F != null) {
                            bfp = (BFP) ht4A0F.A0W(BFP.class, -781714344, 42196336, 461431403);
                        }
                        List listA0322 = D9M.A03(bfp);
                        if (strA0m2 == null) {
                        }
                        message = "";
                        c17700kr = C17700kr.A00;
                        c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
                        C24750yX.A0G(c17700kr, 12);
                        c23939BRq = new C23939BRq();
                        C23939BRq.A00(c23939BRq);
                        c23939BRq.A01 = null;
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23939BRq;
            }
            message = null;
            c17700kr = C17700kr.A00;
            c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
            C24750yX.A0G(c17700kr, 12);
            c23939BRq = new C23939BRq();
            C23939BRq.A00(c23939BRq);
            c23939BRq.A01 = null;
        }
        c23939BRq.A0D = c17700kr;
        c23939BRq.A00 = c22381Akh;
        c23939BRq.A02 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23939BRq;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        boolean z;
        String strA0l;
        String strA0l2;
        int i;
        String str2;
        String message;
        if (C29009Dkz.A03(35, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i2 = c29009DkzA01.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 35);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c29009DkzA01.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1E = AbstractC22364AkP.A1E(graphQlQueryParamSetA0U, str);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23585BDy.class, null, "MSGAIRemixCreationFetchInitialPersona", null, "fbandroid", null, -241014536, zA1E ? 1 : 0, 3364734693L, 3364734693L, zA1E, true));
                C273418w.A0C(D2S.A00).markerStart(400885215, true);
                objA00 = C29009Dkz.A00(fbUserSession, c84793wtA0F, c29009DkzA01);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            String strValueOf = String.valueOf(thA00.getMessage());
            z = false;
            C24750yX.A0G(strValueOf, 0);
            C0M4 c0m4 = D2S.A00.A00;
            C18N.A0W(c0m4).markerAnnotate(400885215, "error", strValueOf);
            C18N.A0W(c0m4).markerEnd(400885215, AbstractC26263CaY.A00(C0RG.A01));
            Throwable thA002 = C0AW.A00(objA0u);
            message = thA002 != null ? thA002.getMessage() : null;
            if (message == null) {
                message = "";
            }
            i = 15;
            str2 = null;
        } else {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C23584BDx.class, -2139108459, -1962527463)) == null) {
                return new C23957BSu(null, null, null, null, 63, false);
            }
            Integer num = C0RG.A00;
            z = false;
            C24750yX.A0G(num, 0);
            C273418w.A0C(D2S.A00).markerEnd(400885215, AbstractC26263CaY.A00(num));
            HT4 ht4A0F = AbstractC22363AkO.A0F(ht4A0J, C23583BDw.class, -736965862);
            String strA0t = null;
            if (ht4A0F != null) {
                strA0l = ht4A0F.A0l();
                strA0l2 = AbstractC22363AkO.A0l(ht4A0F);
                strA0t = ht4A0F.A0t(-174080651);
            } else {
                strA0l = null;
                strA0l2 = null;
            }
            if (ht4A0J.hasFieldValue(-198775986)) {
                boolean z2 = ht4A0J.getBooleanValue(-198775986);
                if (strA0l != null && strA0l.length() != 0 && strA0t != null && strA0t.length() != 0 && strA0l2 != null && strA0l2.length() != 0) {
                    return new C23957BSu(strA0l, strA0l2, strA0t, null, 48, z2);
                }
                i = 15;
                str2 = null;
                message = "";
            }
        }
        return new C23957BSu(str2, str2, str2, message, i, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        if (C29009Dkz.A03(36, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 36);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1E = AbstractC22364AkP.A1E(graphQlQueryParamSetA0U, str);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BE1.class, null, "MSGAIRemixCreationFetchSuggestedPrompts", null, "fbandroid", null, -345994300, zA1E ? 1 : 0, 2932107201L, 2932107201L, zA1E, true));
                if (z) {
                    c84793wtA0F.A0C(C18N.A0B(AbstractC93734aB.A0o(fbUserSession, zA1E ? 1 : 0), 72622365060105245L));
                    c84793wtA0F.A0B(C18N.A0B(C1CO.A03(), 72622365060170782L));
                } else {
                    c84793wtA0F.A04 = 0L;
                    ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
                }
                C273418w.A0C(D2S.A00).markerStart(400886423, true);
                objA00 = C29009Dkz.A00(fbUserSession, c84793wtA0F, c29009DkzA01);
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
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            if (thA00 instanceof CancellationException) {
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 0);
                C273418w.A0C(D2S.A00).markerEnd(400886423, AbstractC26263CaY.A00(num));
            }
            String strValueOf = String.valueOf(thA00.getMessage());
            C24750yX.A0G(strValueOf, 0);
            C0M4 c0m4 = D2S.A00.A00;
            C18N.A0W(c0m4).markerAnnotate(400886423, "error", strValueOf);
            C18N.A0W(c0m4).markerEnd(400886423, AbstractC26263CaY.A00(C0RG.A01));
            String message = thA00.getMessage();
            if (message == null) {
                message = "";
            }
            return new BTD(message, (List) null, (List) null, 3, 0);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BE0.class, -2139108459, -922235009)) == null) {
            return new BTD((String) null, (List) null, (List) null, 15, 0);
        }
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 0);
        C273418w.A0C(D2S.A00).markerEnd(400886423, AbstractC26263CaY.A00(num2));
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C23586BDz.class, -1909553653, 700539737);
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x);
        Iterator<E> it = immutableListA0x.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(AbstractC93734aB.A0V(it).A0t(1175516778));
        }
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA0x);
        Iterator<E> it2 = immutableListA0x.iterator();
        while (it2.hasNext()) {
            arrayListA1S2.add(AbstractC93734aB.A0V(it2).A0t(632744736));
        }
        return (arrayListA1S.isEmpty() || arrayListA1S2.isEmpty()) ? new BTD("", (List) null, (List) null, 3, 0) : new BTD((String) null, arrayListA1S, arrayListA1S2, 12, 0);
    }
}
