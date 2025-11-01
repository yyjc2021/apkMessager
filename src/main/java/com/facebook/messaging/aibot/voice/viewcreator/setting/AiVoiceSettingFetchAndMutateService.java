package com.facebook.messaging.aibot.voice.viewcreator.setting;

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
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BQM;
import p000X.BTJ;
import p000X.BV6;
import p000X.BV7;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C22613AoX;
import p000X.C23476B9t;
import p000X.C23477B9u;
import p000X.C23478B9v;
import p000X.C23479B9w;
import p000X.C23480B9x;
import p000X.C23481B9y;
import p000X.C23918BQv;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CMF;
import p000X.CMH;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiVoiceSettingFetchAndMutateService {
    /* JADX WARN: Removed duplicated region for block: B:66:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, BQM bqm, AiVoiceSettingFetchAndMutateService aiVoiceSettingFetchAndMutateService, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        Object objA0u;
        String str;
        int i;
        HT4 ht4;
        HT4 ht4A0J;
        BQM bqm2 = bqm;
        Object obj = null;
        if (C22613AoX.A03(31, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i2 = c22613AoXA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(aiVoiceSettingFetchAndMutateService, interfaceC09350Kg, 31);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c22613AoXA00.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("ai_voice_selection", bqm != null ? bqm2.A02 : null);
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23481B9y.class, "UpdateOrCreateVoiceSettingMutation", null, null, "fbandroid", 431216772, 0, 728828471L, 728828471L, false, true)));
                C22613AoX.A01(bqm2, null, c22613AoXA00, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                obj = c22613AoXA00.A02;
                bqm2 = (BQM) c22613AoXA00.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C23480B9x.class, 1464190647, -1068145070)) != null) {
            boolean z = ht4A0J.hasFieldValue(1259256400) && ht4A0J.getBooleanValue(1259256400);
            str = "Inconsistent value after mutation";
            if ((obj == null || obj.equals(Boolean.valueOf(z))) && (bqm2 == null || C24750yX.areEqual(bqm2.A02, ht4A0J.A0t(1829111976)))) {
                str = "transcription or voice setting successfully changed";
                i = 1;
            }
            return new C23918BQv(str, i);
        }
        str = "GraphQL response is null";
        i = 0;
        return new C23918BQv(str, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        Object next;
        BV7 bv7;
        if (C29006Dkw.A02(8, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 8);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        boolean z = true;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23479B9w.class, null, "MetaAIVoiceFBUserSettingFetchQuery", null, "fbandroid", null, -1195773752, 0, 3270208628L, 3270208628L, false, true)));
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
            String strA0e = AbstractC22364AkP.A0e(thA00);
            C24750yX.A0G(strA0e, 1);
            BV6 bv6 = new BV6();
            bv6.A00 = strA0e;
            bv7 = bv6;
        } else {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C23478B9v.class, 1043077637, -1969545690)) == null) {
                BV6 bv62 = new BV6();
                bv62.A00 = "GraphQL response is null";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bv62;
            }
            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C23477B9u.class, -1850360687, -1697397209);
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
            Iterator<E> it = immutableListA0x.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                CMH cmh = (CMH) ht4A0V.A0h(CMH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 50511102);
                String strA0t = ht4A0V.A0t(-1618432855);
                String strA0l = ht4A0V.A0l();
                String strA0t2 = ht4A0V.A0t(-1793746639);
                String strA0i = ht4A0V.A0i();
                String strA0t3 = ht4A0V.A0t(1825632156);
                String strA0t4 = ht4A0V.A0t(782193775);
                String strA0t5 = ht4A0V.A0t(736925844);
                BQM bqm = new BQM();
                bqm.A00 = cmh;
                bqm.A02 = strA0t;
                bqm.A03 = strA0l;
                bqm.A05 = strA0t2;
                bqm.A06 = strA0i;
                bqm.A07 = strA0t3;
                bqm.A01 = strA0t4;
                bqm.A04 = strA0t5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1R.add(bqm);
            }
            Iterator it2 = arrayListA1R.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String str = ((BQM) next).A02;
                HT4 ht4A0J2 = C18N.A0J(ht4A0J, C23476B9t.class, 1985941072, -978754031);
                if (C24750yX.areEqual(str, ht4A0J2 != null ? ht4A0J2.A0t(1829111976) : null)) {
                    break;
                }
            }
            TreeJNI treeJNIA0L = ht4A0J.A0L(1985941072, C23476B9t.class, -978754031);
            if (treeJNIA0L != null && (!treeJNIA0L.hasFieldValue(1259256400) || !treeJNIA0L.getBooleanValue(1259256400))) {
                z = false;
            }
            HT4 ht4A0J3 = C18N.A0J(ht4A0J, C23476B9t.class, 1985941072, -978754031);
            BTJ btj = new BTJ(1, ht4A0J3 != null ? ht4A0J3.A0h(CMF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -239088677) : null, next, z);
            BV7 bv72 = new BV7();
            bv72.A00 = btj;
            bv72.A01 = arrayListA1R;
            bv7 = bv72;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bv7;
    }
}
