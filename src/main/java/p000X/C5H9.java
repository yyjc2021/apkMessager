package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.endtoend.EndToEnd;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.IBlueService;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.common.ZeroTrafficEnforcementConfig;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.facebook.zero.protocol.params.FetchZeroTokenRequestParams;
import com.facebook.zero.protocol.params.ZeroRequestBaseParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.5H9 */
/* loaded from: classes4.dex */
public final class C5H9 implements CallerContextable {
    public static final String __redex_internal_original_name = "FbZeroRequestHandler";
    public InterfaceC76673fl A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A09 = new C271818c(65727);
    public final C0M4 A08 = new C271818c(16494);

    public C5H9(C45U c45u) {
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 66026);
        this.A04 = c271918d;
        this.A03 = new C271918d((InterfaceC76673fl) null, 65947);
        this.A05 = new C271818c(16414);
        this.A0A = new C271818c(16424);
        Context contextA00 = (Context) c271918d.get();
        if (contextA00 == null) {
            String strA00 = C18M.A00(814);
            C18960nH.A0S(C18M.A00(287), AnonymousClass001.A0L(strA00), strA00);
            contextA00 = FbInjector.A00();
        }
        this.A06 = new C271918d(contextA00, 49558);
        this.A07 = new C271818c(81950);
        this.A02 = new C271818c(99356);
        this.A0B = new C271918d((InterfaceC76673fl) null, 49261);
        this.A01 = new C271818c(65725);
        this.A00 = c45u.BBz();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ZeroToken A00(C31615Epe c31615Epe, C31621Epk c31621Epk) {
        String str;
        String strA0t = c31621Epk.A0t(2083788458);
        String strA0t2 = c31621Epk.A0t(-892481550);
        String strValueOf = String.valueOf(c31621Epk.A0v(GraphQLStringDefUtil.A00(), "GraphQLZeroTokenRegStatus", 2139817469));
        Locale locale = Locale.US;
        String lowerCase = strValueOf.toLowerCase(locale);
        String strA0l = c31615Epe.A0l();
        String strA0t3 = c31615Epe.A0t(806522818);
        String strA0t4 = c31615Epe.A0t(2027875547);
        int intValue = c31621Epk.getIntValue(115180);
        String lowerCase2 = String.valueOf(c31621Epk.A0h(MIU.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -806137560)).toLowerCase(locale);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = AbstractC93764aE.A0R(c31621Epk, -1023459958).iterator();
        while (it.hasNext()) {
            arrayListA0t.add(AbstractC42381tc.A01(AnonymousClass001.A0h(it)));
        }
        ImmutableSet immutableSetA08 = ImmutableSet.A08(arrayListA0t);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        ImmutableList immutableListA0c = c31621Epk.A0c(-290659267, C7IQ.class, -2129217935);
        C24750yX.A0C(immutableListA0c);
        if (immutableListA0c.isEmpty()) {
            str = null;
        } else {
            HT4 ht4 = (HT4) ((HT4) C18N.A0p(immutableListA0c)).A0W(C7IL.class, -1955878649, -723693855, -1777646395);
            if (ht4 == null) {
                ImmutableList.m410of();
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            str = null;
            C4GG c4ggA0h = AbstractC93754aD.A0h(ht4, C7IK.class, -12099033, -124105355);
            while (c4ggA0h.hasNext()) {
                HT4 ht42 = (HT4) AbstractC93734aB.A0V(c4ggA0h).A0M(-1100530040, C7IM.class, -1612506098);
                String strA0t5 = ht42.A0t(840862002);
                String strA0t6 = ht42.A0t(-430332866);
                if (strA0t5 != null && strA0t6 != null) {
                    if (strA0t5.contains("chatd_e2ee")) {
                        str = strA0t6;
                    }
                    arrayListA0t2.add(new ZeroUrlRewriteRule(strA0t5, strA0t6));
                }
            }
            C4GG c4ggA0h2 = AbstractC93754aD.A0h(ht4, C7II.class, 280343529, 1931593509);
            while (c4ggA0h2.hasNext()) {
                A02(AbstractC93734aB.A0V(c4ggA0h2), C7IT.class, arrayListA0t2, 257933287, 1000876020);
            }
            C4GG c4ggA0h3 = AbstractC93754aD.A0h(ht4, C7IJ.class, 3359524, 1665947674);
            while (c4ggA0h3.hasNext()) {
                A02(AbstractC93734aB.A0V(c4ggA0h3), C7IM.class, arrayListA0t2, -1100530040, -1612506098);
            }
            immutableListM410of = ImmutableList.copyOf((Collection) arrayListA0t2);
            if (immutableListA0c.size() == 2) {
                HT4 ht43 = (HT4) ((HT4) immutableListA0c.get(1)).A0W(C7IG.class, 1982161378, 978140390, 889240073);
                if (ht43 == null) {
                    immutableListM410of2 = ImmutableList.m410of();
                } else {
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    C4GG c4ggA0h4 = AbstractC93754aD.A0h(ht43, C7IF.class, -12099033, -1092271845);
                    while (c4ggA0h4.hasNext()) {
                        A02(AbstractC93734aB.A0V(c4ggA0h4), C7IM.class, arrayListA0t3, -1100530040, -1612506098);
                    }
                    C4GG c4ggA0h5 = AbstractC93754aD.A0h(ht43, C7ID.class, 280343529, -1075036379);
                    while (c4ggA0h5.hasNext()) {
                        A02(AbstractC93734aB.A0V(c4ggA0h5), C7IT.class, arrayListA0t3, 257933287, 1000876020);
                    }
                    C4GG c4ggA0h6 = AbstractC93754aD.A0h(ht43, C7IE.class, 3359524, 1422117977);
                    while (c4ggA0h6.hasNext()) {
                        A02(AbstractC93734aB.A0V(c4ggA0h6), C7IM.class, arrayListA0t3, -1100530040, -1612506098);
                    }
                    immutableListM410of2 = ImmutableList.copyOf((Collection) arrayListA0t3);
                }
            }
        }
        ImmutableList immutableListA0c2 = c31621Epk.A0c(1815465408, C7IR.class, 1396177866);
        C24750yX.A0C(immutableListA0c2);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        C4GG it2 = immutableListA0c2.iterator();
        while (it2.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it2);
            builderA0O.put(ht4A0V.A0t(1850663068), ht4A0V.A0t(-785178643));
        }
        String strA0t7 = c31621Epk.A0t(-1086799389);
        String strA0t8 = c31621Epk.A0t(1544412070);
        String strA0t9 = c31621Epk.A0t(1369184000);
        String strA0t10 = c31621Epk.A0t(101127060);
        String strA0t11 = c31621Epk.A0t(-27231471);
        String strA0t12 = c31621Epk.A0t(-808958336);
        ZeroTrafficEnforcementConfig zeroTrafficEnforcementConfig = ZeroTrafficEnforcementConfig.A00;
        HT4 ht4A0J = C18N.A0J(c31621Epk, C7IS.class, -2142136934, -1701604226);
        if (ht4A0J != null) {
            zeroTrafficEnforcementConfig = new ZeroTrafficEnforcementConfig(AbstractC93764aE.A0R(ht4A0J, -2065795074), ht4A0J.getDoubleValue(-950238130), ht4A0J.getBooleanValue(982346252));
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        HT4 ht4A0J2 = C18N.A0J(c31621Epk, C7IP.class, -1808505806, -1934734169);
        if (ht4A0J2 != null) {
            C4GG c4ggA0h7 = AbstractC93754aD.A0h(ht4A0J2, C7IO.class, 470933439, -824627914);
            while (c4ggA0h7.hasNext()) {
                HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0h7);
                HT4 ht4A0J3 = C18N.A0J(ht4A0V2, C7IN.class, 1649517590, -1408146515);
                if (ht4A0J3 != null) {
                    mapA0w.put(ht4A0V2.A0t(-979207434), new C42421tg(AbstractC93764aE.A0R(ht4A0J3, 77974297), AbstractC93764aE.A0R(ht4A0J3, 191301609)));
                }
            }
        }
        C41781sG c41781sG = new C41781sG(ImmutableMap.copyOf((Map) mapA0w));
        ZeroToken zeroToken = ZeroToken.A0N;
        return new ZeroToken(c41781sG, zeroTrafficEnforcementConfig, immutableListM410of, immutableListM410of2, ImmutableList.m410of(), builderA0O.build(), immutableSetA08, strA0t, strA0t2 != null ? strA0t2 : "", lowerCase, strA0l, strA0t3, strA0t4 != null ? strA0t4 : "", lowerCase2, strA0t10 != null ? strA0t10 : "", strA0t11 != null ? strA0t11 : "", strA0t7, strA0t8, strA0t12 != null ? strA0t12 : "", str, strA0t9, intValue, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2AH A01(RequestPriority requestPriority, C5H9 c5h9, ZeroRequestBaseParams zeroRequestBaseParams, C4LW c4lw, String str, boolean z) {
        boolean z2;
        Executor c47w;
        C30202ECv c30202ECv = new C30202ECv(c4lw, c5h9, 6);
        Bundle bundle = new Bundle();
        bundle.putParcelable(zeroRequestBaseParams.A01(), zeroRequestBaseParams);
        C1ER c1erA01 = C1EO.A01(bundle, ((C19p) C272118f.A01(66011)).A02(), CallerContext.A06(C5H9.class), (BlueServiceOperationFactory) c5h9.A03.get(), str, 1, 129273781);
        if (EndToEnd.isRunningEndToEndTest()) {
            z2 = AbstractC93734aB.A0O(c5h9.A01).A0X > 0;
        }
        C1EZ c1ezA00 = C1ER.A00(c1erA01, z2);
        if (!c1ezA00.isDone()) {
            C1ER c1er = c1ezA00.A00;
            try {
                IBlueService iBlueService = c1er.A06;
                String str2 = c1er.A07;
                if (iBlueService != null && str2 != null) {
                    iBlueService.AEZ(requestPriority, str2);
                }
            } catch (RemoteException e) {
                C18960nH.A0Q(C18M.A00(701), e, "Cannot changePriority because of a RemoteException.");
            }
        }
        if (z) {
            ((C1CI) c5h9.A0A.get()).A02(c30202ECv, c1ezA00);
            c47w = new C47W(new Handler());
        } else {
            c47w = (Executor) c5h9.A05.get();
            C1E6.A0E(c30202ECv, c1ezA00, c47w);
        }
        return C2AA.A02(new C187318rZ(c5h9, 17), c1ezA00, c47w);
    }

    public static void A02(HT4 ht4, Class cls, AbstractCollection abstractCollection, int i, int i2) {
        HT4 ht42 = (HT4) ht4.A0M(i, cls, i2);
        String strA0t = ht42.A0t(840862002);
        String strA0t2 = ht42.A0t(-430332866);
        if (strA0t == null || strA0t2 == null) {
            return;
        }
        abstractCollection.add(new ZeroUrlRewriteRule(strA0t, strA0t2));
    }

    public AbstractC62992t9 A03(FbUserSession fbUserSession, FetchZeroTokenRequestParams fetchZeroTokenRequestParams, C4LW c4lw) {
        this.A0B.get();
        if (!C5H7.A00(fetchZeroTokenRequestParams.A02).booleanValue()) {
            return A01(RequestPriority.NON_INTERACTIVE, this, fetchZeroTokenRequestParams, c4lw, "fetch_zero_token", false);
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A04("dialtone_enabled", Boolean.valueOf(fetchZeroTokenRequestParams.A04));
        graphQlQueryParamSetA0U.A06("hash", fetchZeroTokenRequestParams.A01);
        graphQlQueryParamSetA0U.A04("needs_backup_rules", Boolean.valueOf(fetchZeroTokenRequestParams.A03));
        graphQlQueryParamSetA0U.A06("request_reason", fetchZeroTokenRequestParams.A02);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C7IH.class, null, "FetchZeroTokenQuery", null, "fbandroid", null, 1814793331, 0, 4191112087L, 4191112087L, false, true));
        c84793wtA0F.A08 = EnumC84823wx.A05;
        c84793wtA0F.A04 = 0L;
        ((C95214d3) this.A06.get()).A08(fbUserSession, new C49367Nmr(settableFutureA0f, this, 1), new C44880L9w(fbUserSession, settableFutureA0f, 2), c84793wtA0F);
        C1E6.A0C(this.A05, c4lw, settableFutureA0f);
        return settableFutureA0f;
    }
}
