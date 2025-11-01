package com.facebook.messaging.msys.thread.aibot.nux.network;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22360AkL;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BH0;
import p000X.BH1;
import p000X.BH2;
import p000X.BH3;
import p000X.BH4;
import p000X.BH5;
import p000X.BH6;
import p000X.BH7;
import p000X.BTJ;
import p000X.BTR;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C113505Ud;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C23663BGy;
import p000X.C23664BGz;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29004Dku;
import p000X.C29006Dkw;
import p000X.C34781ei;
import p000X.C45401z8;
import p000X.C46116Lqj;
import p000X.C5L7;
import p000X.C5On;
import p000X.C5X2;
import p000X.C7Lr;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CMD;
import p000X.CMX;
import p000X.CQ1;
import p000X.EnumC25928CKa;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MetaAiNuxConsentStatusNetworkHelper {
    public static final MetaAiNuxConsentStatusNetworkHelper A02 = new MetaAiNuxConsentStatusNetworkHelper();
    public static final C273418w A00 = AbstractC22354AkF.A0G();
    public static final C273418w A01 = AbstractC22354AkF.A0H();

    public static final String A00(CQ1 cq1) {
        if (C24750yX.areEqual(cq1, C5On.A00)) {
            return "ROW";
        }
        if (cq1 instanceof C5X2) {
            return "BR_UK";
        }
        if (C24750yX.areEqual(cq1, C7Lr.A00)) {
            return "EU_V2";
        }
        if (cq1 instanceof C113505Ud) {
            return "EU";
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, EnumC25928CKa enumC25928CKa, CQ1 cq1, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        HT4 ht4;
        TreeJNI treeJNIA0L;
        String str;
        if (C29006Dkw.A02(37, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 37);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                switch (enumC25928CKa.ordinal()) {
                    case 0:
                    case 1:
                        str = "THREADVIEW_INLINE_DISCLOSURE";
                        break;
                    case 2:
                        str = "QUICK_PROMOTION";
                        break;
                    case 3:
                        str = "SEARCH_TOAST";
                        break;
                    case 4:
                    case 5:
                        str = "AI_VOICE";
                        break;
                    case 6:
                        str = "EU_THREADVIEW";
                        break;
                    case 7:
                        str = "EU_ADMIN_TEXT";
                        break;
                    case 8:
                        str = "EU_TRAINING_NUX";
                        break;
                    case 9:
                        str = "WRITE_WITH_AI";
                        break;
                    case 10:
                        str = "AI_THEMES";
                        break;
                    case 11:
                        str = "AI_IMAGINE_GROUP_PHOTOS";
                        break;
                    case 12:
                        str = "AI_IMAGINE";
                        break;
                    case 13:
                        str = "AI_IMAGINE_CANVAS_INSPIRATION";
                        break;
                    case 14:
                        str = "AI_IMAGINE_MENTIONS";
                        break;
                    case 15:
                        str = "AI_EDIT_WITH_AI";
                        break;
                    case 16:
                    case 23:
                        str = "SUMMARIZE_WITH_AI";
                        break;
                    case 17:
                    case 18:
                    case 19:
                        str = null;
                        break;
                    case 20:
                        str = "MARKETPLACE_META_AI_BUYER_AI_QUESTION_PILL";
                        break;
                    case 21:
                        str = "MARKETPLACE_META_AI_BULK_SMART_REPLY_PILL";
                        break;
                    case 22:
                        str = "MARKETPLACE_META_AI_SAFE_MEETUP_PILL";
                        break;
                    default:
                        throw C18N.A16();
                }
                int iA06 = (int) AnonymousClass001.A06();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "consent_source");
                C06T.A00(c06tA0Q, A00(cq1), "nux_scope");
                C0M4 c0m4 = A00.A00;
                c0m4.get();
                C06T.A00(c06tA0Q, C34781ei.A09(), "terms_of_service");
                C06T.A00(c06tA0Q, Boolean.valueOf(AbstractC22355AkG.A0R(c0m4).A0p()), "is_meta_ai_eligible");
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(A01);
                C06T.A00(c06tA0Q, C45401z8.A06(), "blocking_nux_preference_value");
                c0m4A0I.get();
                C06T.A00(c06tA0Q, C45401z8.A07(), "non_blocking_preference_value");
                c0m4.get();
                C06T.A00(c06tA0Q, A00(C34781ei.A04(fbUserSession)), "nux_scope_client_eligibility");
                C06T.A00(c06tA0Q, Integer.valueOf(iA06), "nux_ackd_client_timestamp");
                C06T.A00(c06tA0Q, AbstractC22353AkE.A0q(z), "is_client_fallback");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, Boolean.valueOf(z2), "is_unified_nux");
                graphQlQueryParamSetA0E.A06("nux_type", "GEN_AI_CHATS");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "metadata");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BH1.class, "ConsentStatusWriteMutation", null, null, "fbandroid", 1175866433, 0, 2530542045L, 2530542045L, false, true)));
                c29006DkwA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c29006DkwA00);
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
            C18960nH.A0O("MetaAiNuxConsentStatusNetworkHelper", "writing nux consent status failed with error: %s", thA00.getMessage());
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht4.A0L(-45472421, BH0.class, -7081511)) == null || !AbstractC22353AkE.A1X(treeJNIA0L)) {
            C18960nH.A0F("MetaAiNuxConsentStatusNetworkHelper", "writing nux consent status did not return with success");
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C29004Dku c29004DkuA00;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        Object c113505Ud;
        ?? A1S;
        if (C29004Dku.A02(19, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i2 = c29004DkuA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 19);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c29004DkuA00.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BH7.class, null, "GenAINuxConsentStatusQuery", null, "fbandroid", null, 2092395810, 0, 2296413745L, 2296413745L, false, true));
                c84793wtA0F.A0A(i);
                c84793wtA0F.A0C(86400L);
                ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
                c29004DkuA00.A01 = fbUserSession;
                c29004DkuA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c29004DkuA00);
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
            C18960nH.A0O("MetaAiNuxConsentStatusNetworkHelper", "nux consent status fetch failed with error: %s", thA00.getMessage());
            return null;
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, BH6.class, 1805194623, -1119693973)) != null) {
            ImmutableList immutableListA0p = AbstractC22353AkE.A0p(ht4A0J, BH5.class, -1361983719);
            ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0p);
            Iterator it = immutableListA0p.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                if (ht4A0V.A0h(CMX.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1573834968) == CMX.GEN_AI_CHATS) {
                    boolean booleanValue = ht4A0V.getBooleanValue(-435737031);
                    CMD cmd = (CMD) ht4A0V.A0h(CMD.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1545823194);
                    if (cmd != null) {
                        int iOrdinal = cmd.ordinal();
                        c113505Ud = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? C5On.A00 : C7Lr.A00 : new C113505Ud() : new C5X2();
                    } else {
                        c113505Ud = null;
                    }
                    if (booleanValue) {
                        C0M4 c0m4 = A01.A00;
                        C45401z8 c45401z8 = (C45401z8) c0m4.get();
                        AbstractC22360AkL.A1K(C45401z8.A02(c45401z8), C45401z8.A05(c45401z8), C45401z8.A07(), true);
                        C45401z8 c45401z82 = (C45401z8) c0m4.get();
                        AbstractC22360AkL.A1K(C45401z8.A02(c45401z82), C45401z8.A05(c45401z82), C45401z8.A06(), true);
                        return new BTJ(4, c113505Ud, null, true);
                    }
                    HT4 ht4A0J2 = C18N.A0J(ht4A0V, BH4.class, -1776785767, 358711649);
                    if (ht4A0J2 != null) {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J2, BH3.class, -938283306, -235118791);
                        A1S = AnonymousClass177.A1S(immutableListA0x);
                        Iterator it2 = immutableListA0x.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                            int intValue = ht4A0V2.getIntValue(-1019779949);
                            int intValue2 = ht4A0V2.getIntValue(-1106363674);
                            HT4 ht4A0J3 = C18N.A0J(ht4A0V2, BH2.class, -1298275357, 642830274);
                            A1S.add(new C46116Lqj(intValue, intValue2, ht4A0J3 != null ? ht4A0J3.A0o() : null));
                        }
                    } else {
                        A1S = C17700kr.A00;
                    }
                    return new BTJ(4, c113505Ud, new BTR(ht4A0J2 != null ? ht4A0J2.A0k() : null, (List) A1S, 12), false);
                }
                AbstractC22352AkD.A1X(arrayListA1S);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        HT4 ht4;
        if (C29006Dkw.A02(36, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 36);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("nux_type", "GEN_AI_CHATS");
                graphQlQueryParamSetA0U.A04("should_simulate_remediation", Boolean.valueOf(z));
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23664BGz.class, "ConsentStatusResetMutation", null, null, "fbandroid", -321375506, 0, 2945176789L, 2945176789L, false, true)));
                c29006DkwA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c29006DkwA00);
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
            C18960nH.A0O("MetaAiNuxConsentStatusNetworkHelper", "resetting nux consent status failed with error: %s", thA00.getMessage());
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        HT4 ht4A0J = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, C23663BGy.class, 1805654534, 445712535);
        if (ht4A0J == null || ht4A0J.getBooleanValue(-1874986161)) {
            String strA0j = ht4A0J != null ? ht4A0J.A0j() : null;
            if (strA0j == null) {
                strA0j = "";
            }
            C18960nH.A0O("MetaAiNuxConsentStatusNetworkHelper", "resetting nux consent status did not go through: %s", strA0j);
        }
        return C0Es.A00;
    }
}
