package com.facebook.messaging.aibot.rpg;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC1519679d;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C22460Am0;
import p000X.C23433B8c;
import p000X.C23434B8d;
import p000X.C23470B9n;
import p000X.C23471B9o;
import p000X.C23472B9p;
import p000X.C23473B9q;
import p000X.C23474B9r;
import p000X.C23475B9s;
import p000X.C23951BSo;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.EnumC25904CJc;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class ScenesRPGInfoLoader {
    public FbUserSession A00;

    /* JADX WARN: Removed duplicated region for block: B:65:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(EnumC25904CJc enumC25904CJc, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C22460Am0 c22460Am0;
        Object objA0u;
        String str;
        String str2;
        String str3;
        HT4 ht4;
        Object obj = enumC25904CJc;
        if (C22460Am0.A02(48, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 48);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("id", String.valueOf(j));
                objA00 = C22460Am0.A00(this.A00, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23475B9s.class, null, "RPGIntroScreenQuery", null, "fbandroid", null, 1904687330, 0, 1267157749L, 1267157749L, false, true)), obj, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                obj = c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (C0AW.A00(objA0u) != null) {
            return null;
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        HT4 ht4A0J = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, C23474B9r.class, 1632566307, 1490224793);
        if (ht4A0J == null) {
            return null;
        }
        EnumC25904CJc enumC25904CJc2 = EnumC25904CJc.A04;
        String strA0q = ht4A0J.A0q();
        if (obj == enumC25904CJc2) {
            if (strA0q == null) {
                strA0q = "";
            }
            String strA0r = AbstractC22361AkM.A0r(ht4A0J, C23472B9p.class, -2065811413, 889146486);
            str = strA0r != null ? strA0r : "";
            str2 = "He's free!";
            str3 = "You were able to convince Sergeant Buckley to let your son go. Well done! ";
        } else {
            if (strA0q == null) {
                strA0q = "";
            }
            String strA0r2 = AbstractC22361AkM.A0r(ht4A0J, C23472B9p.class, -2065811413, 889146486);
            str = strA0r2 != null ? strA0r2 : "";
            str2 = "You ran out of time.";
            str3 = "You weren't able to convince Sergeant Buckley. Better luck next time!";
        }
        return new C23951BSo(strA0q, str2, str3, str, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        HT4 ht4;
        if (C29006Dkw.A02(5, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 5);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, AbstractC22352AkD.A0k(0), AbstractC50862Ofx.A00(225));
                C24750yX.A0G(str, 0);
                C06T.A00(c06tA0Q, str, "thread_fbid");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A00, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23471B9o.class, "RPGEndScreenMutation", null, null, "fbandroid", 1860455968, 0, 3953644619L, 3953644619L, false, true)));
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
        if (C0AW.A00(objA0u) != null) {
            return null;
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        HT4 ht4A0J = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, C23470B9n.class, -637900502, -223802376);
        if (ht4A0J == null) {
            return null;
        }
        String strA0q = ht4A0J.A0q();
        if (strA0q == null) {
            strA0q = "";
        }
        String strA0r = AbstractC22356AkH.A0r(ht4A0J, -1857640538);
        String strA0t = ht4A0J.A0t(-877823861);
        return new C23951BSo("Temp placeholder", strA0q, strA0r, strA0t != null ? strA0t : "", 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        TreeJNI treeJNIA0L;
        if (C29006Dkw.A02(7, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 7);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        boolean z = true;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str, 0);
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(anonymousClass067, str, "thread_fbid"), graphQlQueryParamSetA0U, "input");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A00, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23434B8d.class, "ImmersiveThreadAiGroupActivityChatReset", null, null, "fbandroid", -883907526, 0, 3007074259L, 3007074259L, false, true)));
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
        if (C0AW.A00(objA0u) == null) {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            HT4 ht4 = abstractC1519679d != null ? (HT4) abstractC1519679d.A03 : null;
            if (ht4 == null || (treeJNIA0L = ht4.A0L(-1345234942, C23433B8c.class, -1966091224)) == null || !AbstractC22353AkE.A1X(treeJNIA0L)) {
                C18960nH.A0E("ScenesRPGInfoLoader", "Failed to reset activity chat");
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg, long j) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        HT4 ht4;
        if (C29006Dkw.A02(6, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 6);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("id", String.valueOf(j));
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A00, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23475B9s.class, null, "RPGIntroScreenQuery", null, "fbandroid", null, 1904687330, 0, 1267157749L, 1267157749L, false, true)));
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
        if (C0AW.A00(objA0u) != null) {
            return null;
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        HT4 ht4A0J = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, C23474B9r.class, 1632566307, 1490224793);
        if (ht4A0J == null) {
            return null;
        }
        String strA0q = ht4A0J.A0q();
        if (strA0q == null) {
            strA0q = "";
        }
        String strA0q2 = ht4A0J.A0q();
        if (strA0q2 == null) {
            strA0q2 = "";
        }
        String strA0l = AbstractC22363AkO.A0l(ht4A0J);
        if (strA0l == null) {
            HT4 ht4A0N = AbstractC22360AkL.A0N(ht4A0J, C23473B9q.class, 1434652102, 1506879097);
            strA0l = ht4A0N != null ? ht4A0N.A0j() : null;
            if (strA0l == null) {
                strA0l = "";
            }
        } else {
            if (strA0l.length() <= 0) {
                strA0l = null;
            }
            if (strA0l == null) {
            }
        }
        String strA0r = AbstractC22361AkM.A0r(ht4A0J, C23472B9p.class, -2065811413, 889146486);
        return new C23951BSo(strA0q, strA0q2, strA0l, strA0r != null ? strA0r : "", 1);
    }
}
