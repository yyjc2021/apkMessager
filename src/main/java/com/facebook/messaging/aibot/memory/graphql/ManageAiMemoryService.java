package com.facebook.messaging.aibot.memory.graphql;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.aibot.memory.model.MemoryData;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.B9G;
import p000X.B9H;
import p000X.B9I;
import p000X.B9J;
import p000X.B9K;
import p000X.B9L;
import p000X.B9M;
import p000X.B9N;
import p000X.B9O;
import p000X.B9P;
import p000X.B9Q;
import p000X.B9R;
import p000X.B9S;
import p000X.B9T;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C29009Dkz;
import p000X.C4GG;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ManageAiMemoryService {
    /* JADX WARN: Removed duplicated region for block: B:53:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, ManageAiMemoryService manageAiMemoryService, ImmutableList immutableList, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        if (C29009Dkz.A03(44, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(manageAiMemoryService, interfaceC09350Kg, 44);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1V = AbstractC22360AkL.A1V(graphQlQueryParamSetA0U, str);
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((MemoryData) it.next()).A00);
                }
                graphQlQueryParamSetA0U.A07("fact_ids", C18N.A0d(arrayListA1R));
                objA00 = C29009Dkz.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B9Q.class, "ManageAiMemoryAIStudioDeleteMemoryMutation", null, null, "fbandroid", -481734491, zA1V ? 1 : 0, 890907288L, 890907288L, zA1V, true)), c29009DkzA01);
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
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
        return (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, B9P.class, -734257789, 816431795)) == null) ? C17700kr.A00 : AbstractC93764aE.A0R(ht4A0J, -1089432629);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(FbUserSession fbUserSession, ManageAiMemoryService manageAiMemoryService, ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        if (C29009Dkz.A03(45, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(manageAiMemoryService, interfaceC09350Kg, 45);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((MemoryData) it.next()).A00);
                }
                graphQlQueryParamSetA0U.A07("fact_ids", C18N.A0d(arrayListA1R));
                objA00 = C29009Dkz.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B9T.class, "ManageAiMemoryDeleteMemoryMutation", null, null, "fbandroid", 1594422388, 0, 3842452735L, 3842452735L, false, true)), c29009DkzA01);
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
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
        return (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, B9S.class, -1853919819, 1858966852)) == null) ? C17700kr.A00 : AbstractC93764aE.A0R(ht4A0J, -1089432629);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(FbUserSession fbUserSession, ManageAiMemoryService manageAiMemoryService, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        TreeJNI treeJNI;
        if (C29009Dkz.A03(42, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(manageAiMemoryService, interfaceC09350Kg, 42);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1V = AbstractC22360AkL.A1V(graphQlQueryParamSetA0U, str);
                objA00 = C29009Dkz.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B9O.class, "ManageAiMemoryAIStudioDeleteAllMemoryMutation", null, null, "fbandroid", 1068942818, zA1V ? 1 : 0, 2955733316L, 2955733316L, zA1V, true)), c29009DkzA01);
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
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
        return Boolean.valueOf((abstractC1519679d == null || (treeJNI = (TreeJNI) abstractC1519679d.A03) == null) ? false : treeJNI.getBooleanValue(-2038006286));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(FbUserSession fbUserSession, ManageAiMemoryService manageAiMemoryService, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        TreeJNI treeJNI;
        if (C29009Dkz.A03(43, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(manageAiMemoryService, interfaceC09350Kg, 43);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1V = AbstractC22360AkL.A1V(graphQlQueryParamSetA0U, str);
                objA00 = C29009Dkz.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B9R.class, "ManageAiMemoryDeleteAllMemoryMutation", null, null, "fbandroid", -1263508277, zA1V ? 1 : 0, 1915119145L, 1915119145L, zA1V, true)), c29009DkzA01);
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
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
        return Boolean.valueOf((abstractC1519679d == null || (treeJNI = (TreeJNI) abstractC1519679d.A03) == null) ? false : treeJNI.getBooleanValue(-2074124416));
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ac, code lost:
    
        if (r5 == r4) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0026  */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(FbUserSession fbUserSession, ManageAiMemoryService manageAiMemoryService, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        if (C29009Dkz.A03(46, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(manageAiMemoryService, interfaceC09350Kg, 46);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        Object objA0t = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1V = AbstractC22360AkL.A1V(graphQlQueryParamSetA0U, str);
                objA00 = C29009Dkz.A00(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(B9J.class, null, "GenAIManageAIStudioMemoryQuery", null, "fbandroid", null, -1278838455, zA1V ? 1 : 0, 3722854443L, 3722854443L, zA1V, true)), c29009DkzA01);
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
        objA0t = AnonymousClass001.A0t();
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, B9I.class, -1783942507, 2012826781)) == null) {
            return C17700kr.A00;
        }
        C4GG c4ggA0e = C18N.A0e(AbstractC22354AkF.A0q(ht4A0J, B9H.class, 448329166));
        while (c4ggA0e.hasNext()) {
            A06(AbstractC93734aB.A0V(c4ggA0e), B9G.class, objA0t, 942529001);
        }
        return objA0t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00aa, code lost:
    
        if (r5 == r4) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0026  */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(FbUserSession fbUserSession, ManageAiMemoryService manageAiMemoryService, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        if (C29009Dkz.A03(47, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(manageAiMemoryService, interfaceC09350Kg, 47);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        Object objA0t = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1V = AbstractC22360AkL.A1V(graphQlQueryParamSetA0U, str);
                objA00 = C29009Dkz.A00(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(B9N.class, null, "GenAIManageMemoryQuery", null, "fbandroid", null, 2073070744, zA1V ? 1 : 0, 330840333L, 330840333L, zA1V, true)), c29009DkzA01);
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
        objA0t = AnonymousClass001.A0t();
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, B9M.class, 1020772295, -526979222)) == null) {
            return C17700kr.A00;
        }
        C4GG c4ggA0e = C18N.A0e(AbstractC22354AkF.A0q(ht4A0J, B9L.class, 812107455));
        while (c4ggA0e.hasNext()) {
            A06(AbstractC93734aB.A0V(c4ggA0e), B9K.class, objA0t, -878147832);
        }
        return objA0t;
    }

    public static void A06(HT4 ht4, Class cls, AbstractCollection abstractCollection, int i) {
        String strA0m;
        HT4 ht42;
        String strA0k;
        HT4 ht43 = (HT4) ht4.A0T(cls, i);
        if (ht43 == null || (strA0m = ht43.A0m()) == null || (ht42 = (HT4) ht4.A0T(cls, i)) == null || (strA0k = ht42.A0k()) == null) {
            return;
        }
        MemoryData memoryData = new MemoryData();
        memoryData.A00 = strA0m;
        memoryData.A01 = strA0k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(memoryData);
    }
}
