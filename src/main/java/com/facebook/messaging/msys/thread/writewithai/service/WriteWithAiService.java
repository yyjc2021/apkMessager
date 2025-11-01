package com.facebook.messaging.msys.thread.writewithai.service;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.controller.helper.ThreadSentMessagesFetcherHelper;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass804;
import p000X.BHH;
import p000X.BHI;
import p000X.BHJ;
import p000X.BHK;
import p000X.BHL;
import p000X.BHM;
import p000X.BHN;
import p000X.BHO;
import p000X.BHP;
import p000X.BHQ;
import p000X.BHS;
import p000X.BHT;
import p000X.BHU;
import p000X.BHV;
import p000X.BHW;
import p000X.BHY;
import p000X.BHZ;
import p000X.BRD;
import p000X.BVm;
import p000X.C03R;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0M4;
import p000X.C0MK;
import p000X.C146706t0;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C23665BHa;
import p000X.C23666BHb;
import p000X.C23667BHc;
import p000X.C23668BHd;
import p000X.C23669BHe;
import p000X.C23670BHf;
import p000X.C23972BVl;
import p000X.C24750yX;
import p000X.C27151Cpi;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28026DIx;
import p000X.C28027DIy;
import p000X.C29001Dkr;
import p000X.C29002Dks;
import p000X.C29003Dkt;
import p000X.C29004Dku;
import p000X.C29006Dkw;
import p000X.C29008Dky;
import p000X.C2JA;
import p000X.C42811uK;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C6SQ;
import p000X.C70z;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C92434Tx;
import p000X.DI9;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC89604Fx;
import p000X.S0M;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class WriteWithAiService {
    public final C273418w A02 = C273518x.A00(68070);
    public final C273418w A04 = C273518x.A00(83267);
    public final C273418w A01 = C273318u.A00(83266);
    public final C273418w A03 = C273318u.A00(83002);
    public final C2JA A06 = (C2JA) C272118f.A01(68515);
    public final C6SQ A05 = (C6SQ) C272118f.A01(68533);
    public final C273418w A00 = AbstractC22354AkF.A0N();

    /* JADX WARN: Removed duplicated region for block: B:60:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, BRD brd, WriteWithAiService writeWithAiService, InterfaceC09350Kg interfaceC09350Kg) {
        C29003Dkt c29003Dkt;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        C28027DIy c28027DIy;
        GraphQlCallInput graphQlCallInputA0H;
        FbUserSession fbUserSession2 = fbUserSession;
        WriteWithAiService writeWithAiService2 = writeWithAiService;
        BRD brd2 = brd;
        ThreadKey threadKey2 = threadKey;
        C70z c70z2 = c70z;
        if (C29003Dkt.A00(4, interfaceC09350Kg)) {
            c29003Dkt = (C29003Dkt) interfaceC09350Kg;
            int i = c29003Dkt.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29003Dkt.A00 = i - Integer.MIN_VALUE;
            } else {
                c29003Dkt = new C29003Dkt(writeWithAiService2, interfaceC09350Kg, 4);
            }
        }
        Object objA04 = c29003Dkt.A09;
        C0AY c0ay = C0AY.A02;
        int i2 = c29003Dkt.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (i2 == 0) {
            C0AX.A01(objA04);
            String strA03 = C24750yX.A03(writeWithAiService2.A06.A01);
            String strA032 = C24750yX.A03(writeWithAiService2.A05.A00);
            C273418w.A0G(writeWithAiService2.A02);
            boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession2), 36322976513150572L);
            c28027DIy = new C28027DIy();
            C273418w.A0G(writeWithAiService2.A02);
            String strA0k = C18O.A0k(C1CO.A08(), 36885926462752395L);
            GraphQlQueryParamSet graphQlQueryParamSet = c28027DIy.A01;
            graphQlQueryParamSet.A06("metagen_key", strA0k);
            C273418w.A0G(writeWithAiService2.A02);
            graphQlQueryParamSet.A06("agent_id", C18O.A0k(C1CO.A08(), 36885926462686858L));
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, brd2.A04, "content");
            C06T.A00(c06tA0Q, "USER", "role");
            C58472je c58472je = graphQlQueryParamSet.A00;
            AbstractC22354AkF.A1B(c06tA0Q, c58472je, "prompt");
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, "MSGR__THREAD__WRITE_WITH_AI", "entrypoint");
            C06T c06tA0Q3 = AbstractC93734aB.A0Q(anonymousClass067, strA03, "thread_session_id");
            C06T.A00(c06tA0Q3, strA032, AbstractC36434HSp.A00(23));
            c06tA0Q2.A0I(c06tA0Q3, AbstractC44809L6o.A00(57));
            AbstractC22354AkF.A1B(c06tA0Q2, c58472je, "runtime_params");
            graphQlCallInputA0H = AbstractC22352AkD.A0H(149);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(140);
            String str = brd2.A01;
            String str2 = brd2.A03;
            if (str2 != null) {
                str = null;
            }
            c58472jeA0H.A0A("custom_modifier", str);
            c58472jeA0H.A07("should_use_new_prompt", Boolean.valueOf(zA1X));
            c58472jeA0H.A0A("modifier_type", str2);
            c29003Dkt.A01 = writeWithAiService2;
            c29003Dkt.A02 = context;
            c29003Dkt.A03 = brd2;
            c29003Dkt.A04 = fbUserSession2;
            c29003Dkt.A05 = threadKey2;
            c29003Dkt.A06 = c70z2;
            c29003Dkt.A07 = c28027DIy;
            c29003Dkt.A08 = graphQlCallInputA0H;
            c29003Dkt.A00 = 1;
            objA04 = A04(fbUserSession2, c58472jeA0H, threadKey2, writeWithAiService2, c29003Dkt);
            if (objA04 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                objA0u = (GraphQLResult) objA04;
                Object obj = objA0u;
                if (objA0u instanceof C0AK) {
                    obj = null;
                }
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                TreeJNI treeJNIA0H = (abstractC1519679d != null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BHW.class, 492964680, -1986528466)) == null) ? null : AbstractC165607oQ.A0H(ht4A0J, BHV.class, -747238164, -1113875871);
                Throwable thA00 = C0AW.A00(objA0u);
                return C18N.A17(treeJNIA0H, thA00 != null ? thA00.getMessage() : null);
            }
            graphQlCallInputA0H = (GraphQlCallInput) c29003Dkt.A08;
            c28027DIy = (C28027DIy) c29003Dkt.A07;
            c70z2 = (C70z) c29003Dkt.A06;
            threadKey2 = (ThreadKey) c29003Dkt.A05;
            fbUserSession2 = (FbUserSession) c29003Dkt.A04;
            brd2 = (BRD) c29003Dkt.A03;
            writeWithAiService2 = (WriteWithAiService) c29003Dkt.A01;
            C0AX.A01(objA04);
        }
        graphQlCallInputA0H.A06((GraphQlCallInput) objA04, "write_with_ai");
        c28027DIy.A01.A01(graphQlCallInputA0H, "plugin_request_options");
        InterfaceC89604Fx interfaceC89604FxACR = c28027DIy.ACR();
        writeWithAiService2.A0A(fbUserSession2, threadKey2, c70z2, brd2.A02);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, interfaceC89604FxACR);
        c29003Dkt.A01 = null;
        c29003Dkt.A02 = null;
        c29003Dkt.A03 = null;
        c29003Dkt.A04 = null;
        c29003Dkt.A05 = null;
        c29003Dkt.A06 = null;
        c29003Dkt.A07 = null;
        c29003Dkt.A08 = null;
        c29003Dkt.A00 = 2;
        objA04 = C5L7.A00(settableFutureA0T, c29003Dkt);
        if (objA04 == c0ay) {
            return c0ay;
        }
        objA0u = (GraphQLResult) objA04;
        Object obj2 = objA0u;
        if (objA0u instanceof C0AK) {
        }
        AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj2;
        if (abstractC1519679d2 != null) {
        }
        Throwable thA002 = C0AW.A00(objA0u);
        return C18N.A17(treeJNIA0H, thA002 != null ? thA002.getMessage() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, BRD brd, WriteWithAiService writeWithAiService, InterfaceC09350Kg interfaceC09350Kg) {
        C29003Dkt c29003Dkt;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        Object objA03;
        Object objA032;
        Object obj;
        Object obj2;
        BRD brd2 = brd;
        FbUserSession fbUserSession2 = fbUserSession;
        if (C29003Dkt.A00(5, interfaceC09350Kg)) {
            c29003Dkt = (C29003Dkt) interfaceC09350Kg;
            int i = c29003Dkt.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29003Dkt.A00 = i - Integer.MIN_VALUE;
            } else {
                c29003Dkt = new C29003Dkt(writeWithAiService, interfaceC09350Kg, 5);
            }
        }
        Object objA04 = c29003Dkt.A09;
        C0AY c0ay = C0AY.A02;
        int i2 = c29003Dkt.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (i2 == 0) {
            C0AX.A01(objA04);
            objA03 = C24750yX.A03(writeWithAiService.A06.A01);
            objA032 = C24750yX.A03(writeWithAiService.A05.A00);
            writeWithAiService.A0A(fbUserSession2, threadKey, c70z, brd2.A02);
            C273418w.A0G(writeWithAiService.A02);
            boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession2), 36322976511708767L);
            C273418w.A0G(writeWithAiService.A02);
            boolean zA1X2 = C18N.A1X(C1CO.A08(), 36322976513150572L);
            C03R c03rA07 = writeWithAiService.A07();
            obj = c03rA07.first;
            obj2 = c03rA07.second;
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(140);
            String str = brd2.A01;
            String str2 = brd2.A03;
            if (str2 != null) {
                str = null;
            }
            c58472jeA0H.A0A("custom_modifier", str);
            c58472jeA0H.A0A("modifier_type", str2);
            c58472jeA0H.A09("num_options", brd2.A00);
            c58472jeA0H.A07("is_one_tap_rephrase_diverse_tones_enabled", Boolean.valueOf(zA1X));
            c58472jeA0H.A07("should_use_new_prompt", Boolean.valueOf(zA1X2));
            c29003Dkt.A01 = writeWithAiService;
            c29003Dkt.A02 = context;
            c29003Dkt.A03 = brd2;
            c29003Dkt.A04 = fbUserSession2;
            c29003Dkt.A05 = objA03;
            c29003Dkt.A06 = objA032;
            c29003Dkt.A07 = obj;
            c29003Dkt.A08 = obj2;
            c29003Dkt.A00 = 1;
            objA04 = A04(fbUserSession2, c58472jeA0H, threadKey, writeWithAiService, c29003Dkt);
            if (objA04 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                objA0u = (GraphQLResult) objA04;
                Object obj3 = objA0u;
                if (objA0u instanceof C0AK) {
                    obj3 = null;
                }
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj3;
                TreeJNI treeJNIA0H = (abstractC1519679d != null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BHJ.class, -1275611048, -1741304958)) == null) ? null : AbstractC165607oQ.A0H(ht4A0J, C23665BHa.class, 1047006344, 630997937);
                Throwable thA00 = C0AW.A00(objA0u);
                return new C0MK(treeJNIA0H, thA00 != null ? thA00.getMessage() : null, GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(C0AW.A00(objA0u)));
            }
            obj2 = c29003Dkt.A08;
            obj = c29003Dkt.A07;
            objA032 = c29003Dkt.A06;
            objA03 = c29003Dkt.A05;
            fbUserSession2 = (FbUserSession) c29003Dkt.A04;
            brd2 = (BRD) c29003Dkt.A03;
            C0AX.A01(objA04);
        }
        GraphQlCallInput graphQlCallInput = (GraphQlCallInput) objA04;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, obj, "caller");
        C06T.A00(c06tA0Q, brd2.A04, "content");
        C06T.A00(c06tA0Q, obj2, "entrypoint");
        if (graphQlCallInput != null) {
            c06tA0Q.A0I(graphQlCallInput.A03(), "plugin_request_options");
        }
        C06T.A00(c06tA0Q, objA03, "thread_session_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, objA032, AbstractC36434HSp.A00(23));
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "params");
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(BHK.class, null, "GenAIWriteWithAIQuery", null, "fbandroid", null, 1832294183, 0, 812592093L, 812592093L, false, true)));
        c29003Dkt.A01 = null;
        c29003Dkt.A02 = null;
        c29003Dkt.A03 = null;
        c29003Dkt.A04 = null;
        c29003Dkt.A05 = null;
        c29003Dkt.A06 = null;
        c29003Dkt.A07 = null;
        c29003Dkt.A08 = null;
        c29003Dkt.A00 = 2;
        objA04 = C5L7.A00(settableFutureA0T, c29003Dkt);
        if (objA04 == c0ay) {
            return c0ay;
        }
        objA0u = (GraphQLResult) objA04;
        Object obj32 = objA0u;
        if (objA0u instanceof C0AK) {
        }
        AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj32;
        if (abstractC1519679d2 != null) {
        }
        Throwable thA002 = C0AW.A00(objA0u);
        return new C0MK(treeJNIA0H, thA002 != null ? thA002.getMessage() : null, GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(C0AW.A00(objA0u)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0162 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, BRD brd, WriteWithAiService writeWithAiService, InterfaceC09350Kg interfaceC09350Kg) {
        C29001Dkr c29001Dkr;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        C28026DIx c28026DIx;
        GraphQlCallInput graphQlCallInputA0H;
        C92434Tx c92434Tx;
        FbUserSession fbUserSession2 = fbUserSession;
        ThreadKey threadKey2 = threadKey;
        WriteWithAiService writeWithAiService2 = writeWithAiService;
        BRD brd2 = brd;
        if (C29001Dkr.A00(3, interfaceC09350Kg)) {
            c29001Dkr = (C29001Dkr) interfaceC09350Kg;
            int i = c29001Dkr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29001Dkr.A00 = i - Integer.MIN_VALUE;
            } else {
                c29001Dkr = new C29001Dkr(writeWithAiService2, interfaceC09350Kg, 3);
            }
        }
        Object objA05 = c29001Dkr.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = c29001Dkr.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (i2 == 0) {
            C0AX.A01(objA05);
            writeWithAiService2.A0A(fbUserSession2, threadKey2, c70z, brd2.A02);
            c29001Dkr.A01 = writeWithAiService2;
            c29001Dkr.A02 = context;
            c29001Dkr.A03 = brd2;
            c29001Dkr.A04 = fbUserSession2;
            c29001Dkr.A05 = threadKey2;
            c29001Dkr.A00 = 1;
            objA05 = writeWithAiService2.A05(fbUserSession2, threadKey2, c70z, c29001Dkr);
            if (objA05 != c0ay) {
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                objA0u = (GraphQLResult) objA05;
                Object obj = objA0u;
                if (objA0u instanceof C0AK) {
                    obj = null;
                }
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                TreeJNI treeJNIA0H = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BHQ.class, 565165939, -972277922)) == null) ? null : AbstractC165607oQ.A0H(ht4A0J, BHV.class, -747238164, -1113875871);
                Throwable thA00 = C0AW.A00(objA0u);
                return C18N.A17(treeJNIA0H, thA00 != null ? thA00.getMessage() : null);
            }
            graphQlCallInputA0H = (GraphQlCallInput) c29001Dkr.A06;
            c28026DIx = (C28026DIx) c29001Dkr.A05;
            c92434Tx = (C92434Tx) c29001Dkr.A04;
            fbUserSession2 = (FbUserSession) c29001Dkr.A03;
            C0AX.A01(objA05);
            graphQlCallInputA0H.A06((GraphQlCallInput) objA05, "write_with_ai");
            c28026DIx.A01.A01(graphQlCallInputA0H, "plugin_request_options");
            C84793wt c84793wt = (C84793wt) c28026DIx.ACR();
            C92434Tx.A00(c92434Tx, c84793wt);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wt);
            c29001Dkr.A01 = null;
            c29001Dkr.A02 = null;
            c29001Dkr.A03 = null;
            c29001Dkr.A04 = null;
            c29001Dkr.A05 = null;
            c29001Dkr.A06 = null;
            c29001Dkr.A00 = 3;
            objA05 = C5L7.A00(settableFutureA0T, c29001Dkr);
            if (objA05 == c0ay) {
                return c0ay;
            }
            objA0u = (GraphQLResult) objA05;
            Object obj2 = objA0u;
            if (objA0u instanceof C0AK) {
            }
            AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj2;
            if (abstractC1519679d2 == null) {
            }
            Throwable thA002 = C0AW.A00(objA0u);
            return C18N.A17(treeJNIA0H, thA002 != null ? thA002.getMessage() : null);
        }
        threadKey2 = (ThreadKey) c29001Dkr.A05;
        fbUserSession2 = (FbUserSession) c29001Dkr.A04;
        brd2 = (BRD) c29001Dkr.A03;
        context = c29001Dkr.A02;
        writeWithAiService2 = (WriteWithAiService) c29001Dkr.A01;
        C0AX.A01(objA05);
        C92434Tx c92434Tx2 = (C92434Tx) objA05;
        C273418w.A0G(writeWithAiService2.A02);
        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession2), 36322976513150572L);
        c28026DIx = new C28026DIx();
        C273418w.A0G(writeWithAiService2.A02);
        String strA0k = C18O.A0k(C1CO.A08(), 36885926462752395L);
        GraphQlQueryParamSet graphQlQueryParamSet = c28026DIx.A01;
        graphQlQueryParamSet.A06("metagen_key", strA0k);
        C273418w.A0G(writeWithAiService2.A02);
        graphQlQueryParamSet.A06("agent_id", C18O.A0k(C1CO.A08(), 36885926462686858L));
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, brd2.A04, "content");
        C06T.A00(c06tA0Q, "USER", "role");
        C58472je c58472je = graphQlQueryParamSet.A00;
        AbstractC22354AkF.A1B(c06tA0Q, c58472je, "prompt");
        AbstractC22354AkF.A1B(AbstractC93734aB.A0Q(anonymousClass067, "MSGR__THREAD__WRITE_WITH_AI", "entrypoint"), c58472je, "runtime_params");
        graphQlCallInputA0H = AbstractC22352AkD.A0H(149);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(140);
        String str = brd2.A01;
        String str2 = brd2.A03;
        if (str2 != null) {
            str = null;
        }
        c58472jeA0H.A0A("custom_modifier", str);
        c58472jeA0H.A07("should_use_new_prompt", Boolean.valueOf(zA1X));
        c58472jeA0H.A0A("modifier_type", str2);
        c29001Dkr.A01 = writeWithAiService2;
        c29001Dkr.A02 = context;
        c29001Dkr.A03 = fbUserSession2;
        c29001Dkr.A04 = c92434Tx2;
        c29001Dkr.A05 = c28026DIx;
        c29001Dkr.A06 = graphQlCallInputA0H;
        c29001Dkr.A00 = 2;
        Object objA04 = A04(fbUserSession2, c58472jeA0H, threadKey2, writeWithAiService2, c29001Dkr);
        if (objA04 != c0ay) {
            c92434Tx = c92434Tx2;
            objA05 = objA04;
            graphQlCallInputA0H.A06((GraphQlCallInput) objA05, "write_with_ai");
            c28026DIx.A01.A01(graphQlCallInputA0H, "plugin_request_options");
            C84793wt c84793wt2 = (C84793wt) c28026DIx.ACR();
            C92434Tx.A00(c92434Tx, c84793wt2);
            SettableFuture settableFutureA0T2 = AbstractC93744aC.A0T(fbUserSession2, c84793wt2);
            c29001Dkr.A01 = null;
            c29001Dkr.A02 = null;
            c29001Dkr.A03 = null;
            c29001Dkr.A04 = null;
            c29001Dkr.A05 = null;
            c29001Dkr.A06 = null;
            c29001Dkr.A00 = 3;
            objA05 = C5L7.A00(settableFutureA0T2, c29001Dkr);
            if (objA05 == c0ay) {
            }
            objA0u = (GraphQLResult) objA05;
            Object obj22 = objA0u;
            if (objA0u instanceof C0AK) {
            }
            AbstractC1519679d abstractC1519679d22 = (AbstractC1519679d) obj22;
            if (abstractC1519679d22 == null) {
            }
            Throwable thA0022 = C0AW.A00(objA0u);
            return C18N.A17(treeJNIA0H, thA0022 != null ? thA0022.getMessage() : null);
        }
        return c0ay;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0177 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, BRD brd, WriteWithAiService writeWithAiService, InterfaceC09350Kg interfaceC09350Kg) {
        C29002Dks c29002Dks;
        String message;
        Object objA0u;
        Throwable thA00;
        HT4 ht4;
        HT4 ht4A0J;
        Object obj;
        Object obj2;
        C92434Tx c92434Tx;
        GraphQlCallInput graphQlCallInput;
        WriteWithAiService writeWithAiService2 = writeWithAiService;
        Object obj3 = context;
        BRD brd2 = brd;
        FbUserSession fbUserSession2 = fbUserSession;
        ThreadKey threadKey2 = threadKey;
        C70z c70z2 = c70z;
        if (C29002Dks.A00(3, interfaceC09350Kg)) {
            c29002Dks = (C29002Dks) interfaceC09350Kg;
            int i = c29002Dks.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29002Dks.A00 = i - Integer.MIN_VALUE;
            } else {
                c29002Dks = new C29002Dks(writeWithAiService2, interfaceC09350Kg, 3);
            }
        }
        Object objA05 = c29002Dks.A08;
        C0AY c0ay = C0AY.A02;
        int i2 = c29002Dks.A00;
        try {
        } catch (Throwable th) {
            th = th;
            message = null;
        }
        if (i2 == 0) {
            C0AX.A01(objA05);
            c29002Dks.A01 = writeWithAiService2;
            c29002Dks.A02 = obj3;
            c29002Dks.A03 = brd2;
            c29002Dks.A04 = fbUserSession2;
            c29002Dks.A05 = threadKey2;
            c29002Dks.A06 = c70z2;
            c29002Dks.A00 = 1;
            objA05 = writeWithAiService2.A05(fbUserSession2, threadKey2, c70z2, c29002Dks);
            if (objA05 != c0ay) {
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                message = null;
                objA0u = (GraphQLResult) objA05;
                Object obj4 = objA0u;
                if (objA0u instanceof C0AK) {
                    obj4 = message;
                }
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj4;
                Object objA0H = (abstractC1519679d != null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BHH.class, -1537749917, -1088630047)) == null) ? message : AbstractC165607oQ.A0H(ht4A0J, C23665BHa.class, 1047006344, 630997937);
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                    message = thA00.getMessage();
                }
                return new C0MK(objA0H, message, GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(C0AW.A00(objA0u)));
            }
            obj2 = c29002Dks.A07;
            obj = c29002Dks.A06;
            c92434Tx = (C92434Tx) c29002Dks.A05;
            fbUserSession2 = (FbUserSession) c29002Dks.A04;
            brd2 = (BRD) c29002Dks.A03;
            C0AX.A01(objA05);
            graphQlCallInput = (GraphQlCallInput) objA05;
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, obj, "caller");
            C06T.A00(c06tA0Q, brd2.A04, "content");
            C06T.A00(c06tA0Q, obj2, "entrypoint");
            if (graphQlCallInput != null) {
                c06tA0Q.A0I(graphQlCallInput.A03(), "plugin_request_options");
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "params");
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BHI.class, null, "GenAIWriteWithAIQueryDeidentified", null, "fbandroid", null, -2036246437, 1536, 277396759L, 277396759L, false, true));
            C92434Tx.A00(c92434Tx, c84793wtA0F);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F);
            message = null;
            try {
                c29002Dks.A01 = null;
                c29002Dks.A02 = null;
                c29002Dks.A03 = null;
                c29002Dks.A04 = null;
                c29002Dks.A05 = null;
                c29002Dks.A06 = null;
                c29002Dks.A07 = null;
                c29002Dks.A00 = 3;
                objA05 = C5L7.A00(settableFutureA0T, c29002Dks);
                if (objA05 == c0ay) {
                    return c0ay;
                }
                objA0u = (GraphQLResult) objA05;
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                Object obj42 = objA0u;
                if (objA0u instanceof C0AK) {
                }
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj42;
                if (abstractC1519679d2 != null) {
                }
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                return new C0MK(objA0H, message, GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(C0AW.A00(objA0u)));
            }
            Object obj422 = objA0u;
            if (objA0u instanceof C0AK) {
            }
            AbstractC1519679d abstractC1519679d22 = (AbstractC1519679d) obj422;
            if (abstractC1519679d22 != null) {
            }
            thA00 = C0AW.A00(objA0u);
            if (thA00 != null) {
            }
            return new C0MK(objA0H, message, GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(C0AW.A00(objA0u)));
        }
        c70z2 = (C70z) c29002Dks.A06;
        threadKey2 = (ThreadKey) c29002Dks.A05;
        fbUserSession2 = (FbUserSession) c29002Dks.A04;
        brd2 = (BRD) c29002Dks.A03;
        obj3 = c29002Dks.A02;
        writeWithAiService2 = (WriteWithAiService) c29002Dks.A01;
        C0AX.A01(objA05);
        C92434Tx c92434Tx2 = (C92434Tx) objA05;
        writeWithAiService2.A0A(fbUserSession2, threadKey2, c70z2, brd2.A02);
        C273418w.A0G(writeWithAiService2.A02);
        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession2), 36322976511708767L);
        C273418w.A0G(writeWithAiService2.A02);
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36322976513150572L);
        C03R c03rA07 = writeWithAiService2.A07();
        obj = c03rA07.first;
        obj2 = c03rA07.second;
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(140);
        String str = brd2.A01;
        String str2 = brd2.A03;
        if (str2 != null) {
            str = null;
        }
        c58472jeA0H.A0A("custom_modifier", str);
        c58472jeA0H.A0A("modifier_type", str2);
        c58472jeA0H.A09("num_options", brd2.A00);
        c58472jeA0H.A07("is_one_tap_rephrase_diverse_tones_enabled", Boolean.valueOf(zA1X));
        c58472jeA0H.A07("should_use_new_prompt", Boolean.valueOf(zA1X2));
        c29002Dks.A01 = writeWithAiService2;
        c29002Dks.A02 = obj3;
        c29002Dks.A03 = brd2;
        c29002Dks.A04 = fbUserSession2;
        c29002Dks.A05 = c92434Tx2;
        c29002Dks.A06 = obj;
        c29002Dks.A07 = obj2;
        c29002Dks.A00 = 2;
        Object objA04 = A04(fbUserSession2, c58472jeA0H, threadKey2, writeWithAiService2, c29002Dks);
        if (objA04 != c0ay) {
            c92434Tx = c92434Tx2;
            objA05 = objA04;
            graphQlCallInput = (GraphQlCallInput) objA05;
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, obj, "caller");
            C06T.A00(c06tA0Q2, brd2.A04, "content");
            C06T.A00(c06tA0Q2, obj2, "entrypoint");
            if (graphQlCallInput != null) {
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U2, "params");
            C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(BHI.class, null, "GenAIWriteWithAIQueryDeidentified", null, "fbandroid", null, -2036246437, 1536, 277396759L, 277396759L, false, true));
            C92434Tx.A00(c92434Tx, c84793wtA0F2);
            SettableFuture settableFutureA0T2 = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F2);
            message = null;
            c29002Dks.A01 = null;
            c29002Dks.A02 = null;
            c29002Dks.A03 = null;
            c29002Dks.A04 = null;
            c29002Dks.A05 = null;
            c29002Dks.A06 = null;
            c29002Dks.A07 = null;
            c29002Dks.A00 = 3;
            objA05 = C5L7.A00(settableFutureA0T2, c29002Dks);
            if (objA05 == c0ay) {
            }
            objA0u = (GraphQLResult) objA05;
            Object obj4222 = objA0u;
            if (objA0u instanceof C0AK) {
            }
            AbstractC1519679d abstractC1519679d222 = (AbstractC1519679d) obj4222;
            if (abstractC1519679d222 != null) {
            }
            thA00 = C0AW.A00(objA0u);
            if (thA00 != null) {
            }
            return new C0MK(objA0H, message, GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(C0AW.A00(objA0u)));
        }
        return c0ay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.facebook.graphql.calls.GraphQlCallInput] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(FbUserSession fbUserSession, C58472je c58472je, ThreadKey threadKey, WriteWithAiService writeWithAiService, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C58472je c58472je2;
        if (C29004Dku.A02(25, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(writeWithAiService, interfaceC09350Kg, 25);
            }
        }
        Object objA01 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            ThreadSentMessagesFetcherHelper threadSentMessagesFetcherHelper = ThreadSentMessagesFetcherHelper.A00;
            C273418w.A0G(writeWithAiService.A02);
            int iA08 = C18N.A08(C1CO.A0A(fbUserSession), 36604451491093686L);
            C273418w.A0G(writeWithAiService.A02);
            int iA082 = C18N.A08(C1CO.A08(), 36604451491159223L);
            C273418w.A0G(writeWithAiService.A02);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36322976514264696L);
            c29004DkuA00.A01 = c58472je;
            c29004DkuA00.A00 = 1;
            objA01 = threadSentMessagesFetcherHelper.A01(fbUserSession, threadKey, c29004DkuA00, iA08, iA082, true, zA1X);
            c58472je2 = c58472je;
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ?? r12 = (GraphQlCallInput) c29004DkuA00.A01;
            C0AX.A01(objA01);
            c58472je2 = r12;
        }
        List list = (List) objA01;
        if (list != null) {
            c58472je2.A0B("user_sent_messages", list);
        }
        return c58472je2;
    }

    private final Object A05(FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        ((S0M) AbstractC29061Hl.A06(fbUserSession, 66310)).A02(new DI9(fbUserSession, threadKey, c70z, this, c42811uKA0u), null, null, "MG_WriteWithAI");
        return c42811uKA0u.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A06(FbUserSession fbUserSession, ThreadKey threadKey, WriteWithAiService writeWithAiService, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(41, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(writeWithAiService, interfaceC09350Kg, 41);
            }
        }
        Object objA01 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            ThreadSentMessagesFetcherHelper threadSentMessagesFetcherHelper = ThreadSentMessagesFetcherHelper.A00;
            C273418w.A0G(writeWithAiService.A02);
            int iA08 = C18N.A08(C1CO.A0B(fbUserSession, 0), 36604451491486904L);
            C273418w.A0G(writeWithAiService.A02);
            boolean zA02 = C146706t0.A02(threadKey, true);
            c29006DkwA00.A00 = 1;
            objA01 = threadSentMessagesFetcherHelper.A01(fbUserSession, threadKey, c29006DkwA00, iA08, 0, false, zA02);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        return objA01 == null ? C17700kr.A00 : objA01;
    }

    private final C03R A07() {
        String str;
        String str2;
        C273418w.A0G(this.A02);
        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36325300086593791L)) {
            str = "FB_MESSAGING";
            str2 = "FB__MESSAGING_WRITE_WITH_AI";
        } else {
            str = "MESSENGER";
            str2 = "MSGR__THREAD__WRITE_WITH_AI";
        }
        return C18N.A17(str, str2);
    }

    private final void A08(FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z) {
        C27151Cpi c27151Cpi = (C27151Cpi) C273418w.A0D(this.A04);
        AbstractC93744aC.A0O(c27151Cpi.A01).flowEndSuccess(c27151Cpi.A00);
        c27151Cpi.A00 = 0L;
        AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(this.A01);
        C24750yX.A0I(fbUserSession, c70z);
        AnonymousClass804.A04(threadKey, anonymousClass804, c70z, null, 11);
    }

    public static final void A09(FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, WriteWithAiService writeWithAiService, String str) {
        C27151Cpi c27151Cpi = (C27151Cpi) C273418w.A0D(writeWithAiService.A04);
        AbstractC93744aC.A0O(c27151Cpi.A01).flowEndFail(c27151Cpi.A00, str, null);
        c27151Cpi.A00 = 0L;
        AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(writeWithAiService.A01);
        C24750yX.A0I(fbUserSession, c70z);
        AnonymousClass804.A04(threadKey, anonymousClass804, c70z, str, 12);
    }

    private final void A0A(FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, String str) {
        C27151Cpi c27151Cpi = (C27151Cpi) C273418w.A0D(this.A04);
        boolean zA1V = threadKey != null ? AbstractC165627oS.A1V(threadKey.A15() ? 1 : 0) : false;
        C24750yX.A0G(str, 1);
        C0M4 c0m4 = c27151Cpi.A01.A00;
        c27151Cpi.A00 = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(709888271);
        AbstractC22355AkG.A0b(c0m4).flowStart(c27151Cpi.A00, "WriteWithAiQplLogger", false);
        if (!zA1V) {
            AbstractC22355AkG.A0b(c0m4).flowAnnotate(c27151Cpi.A00, "rewrite_type", str);
        }
        AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(this.A01);
        C24750yX.A0H(c70z, 0, fbUserSession);
        AnonymousClass804.A04(threadKey, anonymousClass804, c70z, null, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d8 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:168:0x00bf, B:169:0x00c2, B:172:0x00ca, B:174:0x00d8, B:177:0x00e3, B:180:0x00f5, B:183:0x0100, B:185:0x0110, B:195:0x0124, B:198:0x012d, B:200:0x0132, B:202:0x0136, B:206:0x014f, B:208:0x0162, B:210:0x016b, B:212:0x0179, B:196:0x0128, B:170:0x00c5, B:171:0x00c8, B:160:0x0097, B:162:0x009d, B:165:0x00ae), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00e3 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:168:0x00bf, B:169:0x00c2, B:172:0x00ca, B:174:0x00d8, B:177:0x00e3, B:180:0x00f5, B:183:0x0100, B:185:0x0110, B:195:0x0124, B:198:0x012d, B:200:0x0132, B:202:0x0136, B:206:0x014f, B:208:0x0162, B:210:0x016b, B:212:0x0179, B:196:0x0128, B:170:0x00c5, B:171:0x00c8, B:160:0x0097, B:162:0x009d, B:165:0x00ae), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00f5 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:168:0x00bf, B:169:0x00c2, B:172:0x00ca, B:174:0x00d8, B:177:0x00e3, B:180:0x00f5, B:183:0x0100, B:185:0x0110, B:195:0x0124, B:198:0x012d, B:200:0x0132, B:202:0x0136, B:206:0x014f, B:208:0x0162, B:210:0x016b, B:212:0x0179, B:196:0x0128, B:170:0x00c5, B:171:0x00c8, B:160:0x0097, B:162:0x009d, B:165:0x00ae), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0100 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:168:0x00bf, B:169:0x00c2, B:172:0x00ca, B:174:0x00d8, B:177:0x00e3, B:180:0x00f5, B:183:0x0100, B:185:0x0110, B:195:0x0124, B:198:0x012d, B:200:0x0132, B:202:0x0136, B:206:0x014f, B:208:0x0162, B:210:0x016b, B:212:0x0179, B:196:0x0128, B:170:0x00c5, B:171:0x00c8, B:160:0x0097, B:162:0x009d, B:165:0x00ae), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0128 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:168:0x00bf, B:169:0x00c2, B:172:0x00ca, B:174:0x00d8, B:177:0x00e3, B:180:0x00f5, B:183:0x0100, B:185:0x0110, B:195:0x0124, B:198:0x012d, B:200:0x0132, B:202:0x0136, B:206:0x014f, B:208:0x0162, B:210:0x016b, B:212:0x0179, B:196:0x0128, B:170:0x00c5, B:171:0x00c8, B:160:0x0097, B:162:0x009d, B:165:0x00ae), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x012d A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:168:0x00bf, B:169:0x00c2, B:172:0x00ca, B:174:0x00d8, B:177:0x00e3, B:180:0x00f5, B:183:0x0100, B:185:0x0110, B:195:0x0124, B:198:0x012d, B:200:0x0132, B:202:0x0136, B:206:0x014f, B:208:0x0162, B:210:0x016b, B:212:0x0179, B:196:0x0128, B:170:0x00c5, B:171:0x00c8, B:160:0x0097, B:162:0x009d, B:165:0x00ae), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0162 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:168:0x00bf, B:169:0x00c2, B:172:0x00ca, B:174:0x00d8, B:177:0x00e3, B:180:0x00f5, B:183:0x0100, B:185:0x0110, B:195:0x0124, B:198:0x012d, B:200:0x0132, B:202:0x0136, B:206:0x014f, B:208:0x0162, B:210:0x016b, B:212:0x0179, B:196:0x0128, B:170:0x00c5, B:171:0x00c8, B:160:0x0097, B:162:0x009d, B:165:0x00ae), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01be A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:223:0x01a9, B:224:0x01ac, B:227:0x01b4, B:229:0x01be, B:231:0x01ce, B:234:0x01d9, B:237:0x01eb, B:240:0x01f6, B:242:0x0206, B:252:0x021a, B:255:0x0223, B:257:0x022b, B:259:0x023c, B:253:0x021e, B:225:0x01af, B:226:0x01b2, B:215:0x0183, B:217:0x0189, B:220:0x0199), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01d9 A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:223:0x01a9, B:224:0x01ac, B:227:0x01b4, B:229:0x01be, B:231:0x01ce, B:234:0x01d9, B:237:0x01eb, B:240:0x01f6, B:242:0x0206, B:252:0x021a, B:255:0x0223, B:257:0x022b, B:259:0x023c, B:253:0x021e, B:225:0x01af, B:226:0x01b2, B:215:0x0183, B:217:0x0189, B:220:0x0199), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01eb A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:223:0x01a9, B:224:0x01ac, B:227:0x01b4, B:229:0x01be, B:231:0x01ce, B:234:0x01d9, B:237:0x01eb, B:240:0x01f6, B:242:0x0206, B:252:0x021a, B:255:0x0223, B:257:0x022b, B:259:0x023c, B:253:0x021e, B:225:0x01af, B:226:0x01b2, B:215:0x0183, B:217:0x0189, B:220:0x0199), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01f6 A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:223:0x01a9, B:224:0x01ac, B:227:0x01b4, B:229:0x01be, B:231:0x01ce, B:234:0x01d9, B:237:0x01eb, B:240:0x01f6, B:242:0x0206, B:252:0x021a, B:255:0x0223, B:257:0x022b, B:259:0x023c, B:253:0x021e, B:225:0x01af, B:226:0x01b2, B:215:0x0183, B:217:0x0189, B:220:0x0199), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x021e A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:223:0x01a9, B:224:0x01ac, B:227:0x01b4, B:229:0x01be, B:231:0x01ce, B:234:0x01d9, B:237:0x01eb, B:240:0x01f6, B:242:0x0206, B:252:0x021a, B:255:0x0223, B:257:0x022b, B:259:0x023c, B:253:0x021e, B:225:0x01af, B:226:0x01b2, B:215:0x0183, B:217:0x0189, B:220:0x0199), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0223 A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:223:0x01a9, B:224:0x01ac, B:227:0x01b4, B:229:0x01be, B:231:0x01ce, B:234:0x01d9, B:237:0x01eb, B:240:0x01f6, B:242:0x0206, B:252:0x021a, B:255:0x0223, B:257:0x022b, B:259:0x023c, B:253:0x021e, B:225:0x01af, B:226:0x01b2, B:215:0x0183, B:217:0x0189, B:220:0x0199), top: B:273:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0B(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, BRD brd, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        Object objA0u;
        Throwable thA00;
        String str;
        Object obj;
        Object objA0u2;
        WriteWithAiService writeWithAiService;
        C0MK c0mk;
        String str2;
        GraphQLError graphQLError;
        String strA0p;
        BHY bhy;
        C03R c03r;
        String str3;
        String strA0p2;
        BHT bht;
        BHS bhs;
        FbUserSession fbUserSession2 = fbUserSession;
        ThreadKey threadKey2 = threadKey;
        C70z c70z2 = c70z;
        WriteWithAiService writeWithAiService2 = this;
        if (C29008Dky.A02(19, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(writeWithAiService2, interfaceC09350Kg, 19);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        String str4 = "Error empty server response";
        try {
            try {
            } catch (Throwable th) {
                objA0u2 = AbstractC22352AkD.A0u(th);
            }
        } catch (Throwable th2) {
            objA0u = AbstractC22352AkD.A0u(th2);
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (!brd.A05) {
                if (threadKey == null || !threadKey2.A15()) {
                    c29008Dky.A01 = fbUserSession2;
                    C29008Dky.A00(threadKey2, c70z2, writeWithAiService2, c29008Dky, 4);
                    objA00 = A00(context, fbUserSession2, threadKey2, c70z2, brd, writeWithAiService2, c29008Dky);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    c03r = (C03R) objA00;
                    BHV bhv = (BHV) c03r.first;
                    str3 = (String) c03r.second;
                    if (bhv != null) {
                    }
                    if (bhv == null) {
                    }
                    if (bhu == null) {
                    }
                    if (bhu != null) {
                    }
                    if (str3 == null) {
                    }
                    if (str4 == null) {
                    }
                    if (strA0p2 == null) {
                    }
                    thA00 = C0AW.A00(objA0u2);
                    obj = objA0u2;
                    if (thA00 != null) {
                    }
                    return obj;
                }
                c29008Dky.A01 = fbUserSession2;
                C29008Dky.A00(threadKey2, c70z2, writeWithAiService2, c29008Dky, 3);
                objA00 = A02(context, fbUserSession2, threadKey2, c70z2, brd, writeWithAiService2, c29008Dky);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                c03r = (C03R) objA00;
                BHV bhv2 = (BHV) c03r.first;
                str3 = (String) c03r.second;
                if (bhv2 != null) {
                }
                if (bhv2 == null) {
                }
                if (bhu == null) {
                }
                if (bhu != null) {
                }
                if (str3 == null) {
                }
                if (str4 == null) {
                }
                if (strA0p2 == null) {
                }
                thA00 = C0AW.A00(objA0u2);
                obj = objA0u2;
                if (thA00 != null) {
                }
                return obj;
            }
            if (threadKey == null || !threadKey2.A15()) {
                c29008Dky.A01 = fbUserSession2;
                C29008Dky.A00(threadKey2, c70z2, writeWithAiService2, c29008Dky, 2);
                objA00 = A01(context, fbUserSession2, threadKey2, c70z2, brd, writeWithAiService2, c29008Dky);
                if (objA00 != c0ay) {
                    writeWithAiService = writeWithAiService2;
                    c0mk = (C0MK) objA00;
                    C23665BHa c23665BHa = (C23665BHa) c0mk.first;
                    str2 = (String) c0mk.second;
                    graphQLError = (GraphQLError) c0mk.third;
                    if (c23665BHa == null) {
                    }
                    if (c23665BHa == null) {
                    }
                    if (bhz == null) {
                    }
                    if (bhz != null) {
                    }
                    if (str2 == null) {
                    }
                    if (str4 == null) {
                    }
                    if (graphQLError != null) {
                    }
                    if (strA0p == null) {
                    }
                    thA00 = C0AW.A00(objA0u);
                    obj = objA0u;
                    if (thA00 != null) {
                    }
                    return obj;
                }
            } else {
                c29008Dky.A01 = fbUserSession2;
                C29008Dky.A00(threadKey2, c70z2, writeWithAiService2, c29008Dky, 1);
                objA00 = A03(context, fbUserSession2, threadKey2, c70z2, brd, writeWithAiService2, c29008Dky);
                if (objA00 != c0ay) {
                    writeWithAiService = writeWithAiService2;
                    c0mk = (C0MK) objA00;
                    C23665BHa c23665BHa2 = (C23665BHa) c0mk.first;
                    str2 = (String) c0mk.second;
                    graphQLError = (GraphQLError) c0mk.third;
                    if (c23665BHa2 == null) {
                    }
                    if (c23665BHa2 == null) {
                    }
                    if (bhz == null) {
                    }
                    if (bhz != null) {
                    }
                    if (str2 == null) {
                    }
                    if (str4 == null) {
                    }
                    if (graphQLError != null) {
                    }
                    if (strA0p == null) {
                    }
                    thA00 = C0AW.A00(objA0u);
                    obj = objA0u;
                    if (thA00 != null) {
                    }
                    return obj;
                }
            }
            return c0ay;
        }
        if (i2 == 1) {
            writeWithAiService = (WriteWithAiService) c29008Dky.A04;
            c70z2 = (C70z) c29008Dky.A03;
            threadKey2 = (ThreadKey) c29008Dky.A02;
            fbUserSession2 = (FbUserSession) c29008Dky.A01;
            C0AX.A01(objA00);
            c0mk = (C0MK) objA00;
            C23665BHa c23665BHa22 = (C23665BHa) c0mk.first;
            str2 = (String) c0mk.second;
            graphQLError = (GraphQLError) c0mk.third;
            if (c23665BHa22 == null) {
            }
            if (c23665BHa22 == null) {
            }
            if (bhz == null) {
            }
            if (bhz != null) {
            }
            if (str2 == null) {
            }
            if (str4 == null) {
            }
            if (graphQLError != null) {
            }
            if (strA0p == null) {
            }
            thA00 = C0AW.A00(objA0u);
            obj = objA0u;
            if (thA00 != null) {
            }
            return obj;
        }
        if (i2 == 2) {
            writeWithAiService = (WriteWithAiService) c29008Dky.A04;
            c70z2 = (C70z) c29008Dky.A03;
            threadKey2 = (ThreadKey) c29008Dky.A02;
            fbUserSession2 = (FbUserSession) c29008Dky.A01;
            C0AX.A01(objA00);
            c0mk = (C0MK) objA00;
            C23665BHa c23665BHa222 = (C23665BHa) c0mk.first;
            str2 = (String) c0mk.second;
            graphQLError = (GraphQLError) c0mk.third;
            ImmutableList immutableListA0R = c23665BHa222 == null ? AbstractC93764aE.A0R(c23665BHa222, 951530617) : null;
            BHZ bhz = c23665BHa222 == null ? (BHZ) c23665BHa222.A0L(3658093, BHZ.class, -1547108878) : null;
            String strA0t = bhz == null ? bhz.A0t(1847552473) : null;
            strA0p = (bhz != null || (bhy = (BHY) bhz.A0L(96784904, BHY.class, -1286756634)) == null) ? null : bhy.A0p();
            if (str2 == null) {
                str4 = str2;
            } else if (strA0p != null) {
                str4 = strA0p;
            } else if (immutableListA0R != null) {
                str4 = null;
            }
            if (str4 == null) {
                A09(fbUserSession2, threadKey2, c70z2, writeWithAiService, str4);
            } else {
                writeWithAiService.A08(fbUserSession2, threadKey2, c70z2);
            }
            if (graphQLError != null) {
                boolean z = false;
                if (graphQLError.summary != null && graphQLError.description != null) {
                    C273418w.A0G(writeWithAiService.A02);
                    if (C18N.A1V(C1DO.A0A, C1CO.A0B(fbUserSession2, 0), 36322976511381085L)) {
                        z = true;
                    }
                }
                if (z) {
                    objA0u = new BVm(graphQLError.description, AbstractC22352AkD.A0k(graphQLError.code), graphQLError.summary);
                }
                thA00 = C0AW.A00(objA0u);
                obj = objA0u;
                if (thA00 != null) {
                    str = "v2 query generate failure";
                    C18960nH.A0H("WriteWithAiService", str, thA00);
                    return new BVm(null, null, null);
                }
                return obj;
            }
            if (strA0p == null) {
                objA0u = new BVm(strA0p, null, null);
            } else if (immutableListA0R != null) {
                C23972BVl c23972BVl = new C23972BVl();
                c23972BVl.A01 = immutableListA0R;
                c23972BVl.A00 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA0u = c23972BVl;
            } else {
                objA0u = new BVm(null, null, null);
            }
            thA00 = C0AW.A00(objA0u);
            obj = objA0u;
            if (thA00 != null) {
            }
            return obj;
        }
        if (i2 == 3) {
            writeWithAiService2 = (WriteWithAiService) c29008Dky.A04;
            c70z2 = (C70z) c29008Dky.A03;
            threadKey2 = (ThreadKey) c29008Dky.A02;
            fbUserSession2 = (FbUserSession) c29008Dky.A01;
            C0AX.A01(objA00);
            c03r = (C03R) objA00;
            BHV bhv22 = (BHV) c03r.first;
            str3 = (String) c03r.second;
            if (bhv22 != null) {
            }
            if (bhv22 == null) {
            }
            if (bhu == null) {
            }
            if (bhu != null) {
            }
            if (str3 == null) {
            }
            if (str4 == null) {
            }
            if (strA0p2 == null) {
            }
            thA00 = C0AW.A00(objA0u2);
            obj = objA0u2;
            if (thA00 != null) {
            }
            return obj;
        }
        if (i2 != 4) {
            throw AnonymousClass001.A0N();
        }
        writeWithAiService2 = (WriteWithAiService) c29008Dky.A04;
        c70z2 = (C70z) c29008Dky.A03;
        threadKey2 = (ThreadKey) c29008Dky.A02;
        fbUserSession2 = (FbUserSession) c29008Dky.A01;
        C0AX.A01(objA00);
        c03r = (C03R) objA00;
        BHV bhv222 = (BHV) c03r.first;
        str3 = (String) c03r.second;
        String strA0t2 = (bhv222 != null || (bhs = (BHS) bhv222.A0L(-340323263, BHS.class, -1982516283)) == null) ? null : bhs.A0t(951530617);
        BHU bhu = bhv222 == null ? (BHU) bhv222.A0L(3658093, BHU.class, 505389548) : null;
        String strA0t3 = bhu == null ? bhu.A0t(1847552473) : null;
        strA0p2 = (bhu != null || (bht = (BHT) bhu.A0L(96784904, BHT.class, 1818523035)) == null) ? null : bht.A0p();
        if (str3 == null) {
            str4 = str3;
        } else if (strA0p2 != null) {
            str4 = strA0p2;
        } else if (strA0t2 != null) {
            str4 = null;
        }
        if (str4 == null) {
            A09(fbUserSession2, threadKey2, c70z2, writeWithAiService2, str4);
        } else {
            writeWithAiService2.A08(fbUserSession2, threadKey2, c70z2);
        }
        if (strA0p2 == null) {
            objA0u2 = new BVm(strA0p2, null, null);
        } else if (strA0t2 != null) {
            List listA07 = C24750yX.A07(strA0t2);
            C23972BVl c23972BVl2 = new C23972BVl();
            c23972BVl2.A01 = listA07;
            c23972BVl2.A00 = strA0t3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA0u2 = c23972BVl2;
        } else {
            objA0u2 = new BVm(null, null, null);
        }
        thA00 = C0AW.A00(objA0u2);
        obj = objA0u2;
        if (thA00 != null) {
            str = "v1 query generate failure";
            C18960nH.A0H("WriteWithAiService", str, thA00);
            return new BVm(null, null, null);
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:291:0x0339, code lost:
    
        if (r4 != null) goto L292;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0189 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x034a  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [X.HT4] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.HT4] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0C(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, BRD brd, InterfaceC09350Kg interfaceC09350Kg) {
        C29003Dkt c29003Dkt;
        Integer numA0k;
        Object objA0u;
        ?? A0J;
        ?? A0y;
        ?? A0t;
        TreeJNI treeJNIA0L;
        int intValue;
        HT4 ht4A0J;
        HT4 ht4;
        Throwable thA00;
        String string;
        String strA03;
        List list;
        Name name;
        GraphQlCallInput graphQlCallInputA0H;
        ?? A0J2;
        TreeJNI treeJNIA0L2;
        HT4 ht4A0J2;
        HT4 ht42;
        Object obj = context;
        FbUserSession fbUserSession2 = fbUserSession;
        ThreadKey threadKey2 = threadKey;
        C70z c70z2 = c70z;
        WriteWithAiService writeWithAiService = this;
        if (C29003Dkt.A00(3, interfaceC09350Kg)) {
            c29003Dkt = (C29003Dkt) interfaceC09350Kg;
            int i = c29003Dkt.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29003Dkt.A00 = i - Integer.MIN_VALUE;
            } else {
                c29003Dkt = new C29003Dkt(writeWithAiService, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c29003Dkt.A09;
        C0AY c0ay = C0AY.A02;
        int i2 = c29003Dkt.A00;
        try {
        } catch (Throwable th) {
            th = th;
            numA0k = null;
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            writeWithAiService.A0A(fbUserSession2, threadKey2, c70z2, brd.A02);
            strA03 = C24750yX.A03(writeWithAiService.A05.A00);
            if (threadKey == null || !threadKey2.A15()) {
                numA0k = null;
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(140);
                String str = brd.A01;
                String str2 = brd.A03;
                if (str2 != null) {
                    str = null;
                }
                c58472jeA0H.A0A("custom_modifier", str);
                c58472jeA0H.A0A("modifier_type", str2);
                if (c70z2 == C70z.A0A) {
                    c58472jeA0H.A0A("feature_context", "MARKETPLACE_BUYER_QUESTIONS");
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(152);
                c58472jeA0H2.A0A("surface_type", "MESSENGER");
                c58472jeA0H2.A0A("thread_id", threadKey != null ? C18O.A0g(threadKey2) : null);
                c58472jeA0H2.A0A("prompt_session_id", strA03);
                c58472jeA0H2.A06(c58472jeA0H, "request_options");
                graphQlQueryParamSetA0U.A01(c58472jeA0H2, "params");
                try {
                    SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BHP.class, null, "MSGRWriteWithAiColdStartQuery", null, "fbandroid", null, 339377006, 0, 2585250715L, 2585250715L, false, true)));
                    c29003Dkt.A01 = writeWithAiService;
                    c29003Dkt.A02 = fbUserSession2;
                    c29003Dkt.A03 = threadKey2;
                    c29003Dkt.A04 = c70z2;
                    c29003Dkt.A00 = 4;
                    objA00 = C5L7.A00(settableFutureA0T, c29003Dkt);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    objA0u = (GraphQLResult) objA00;
                } catch (Throwable th2) {
                    th = th2;
                    writeWithAiService = writeWithAiService;
                    objA0u = AbstractC22352AkD.A0u(th);
                    Object obj2 = objA0u;
                    if (objA0u instanceof C0AK) {
                    }
                    AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
                    if (abstractC1519679d == null) {
                    }
                    thA00 = C0AW.A00(objA0u);
                    if (thA00 != null) {
                    }
                    A09(fbUserSession2, threadKey2, c70z2, writeWithAiService, string);
                    return new BVm(string, null, null);
                }
                Object obj22 = objA0u;
                if (objA0u instanceof C0AK) {
                }
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj22;
                if (abstractC1519679d2 == null) {
                    if (A0J2 == 0) {
                    }
                    if (A0J2 != 0) {
                        if (A0J2 != 0) {
                            intValue = treeJNIA0L2.getIntValue(-1198128887);
                            A0y = A0y;
                            A0t = A0t;
                            numA0k = AbstractC22352AkD.A0k(intValue);
                        }
                    }
                }
            } else {
                c29003Dkt.A01 = writeWithAiService;
                c29003Dkt.A02 = obj;
                c29003Dkt.A03 = fbUserSession2;
                c29003Dkt.A04 = threadKey2;
                c29003Dkt.A05 = c70z2;
                c29003Dkt.A06 = strA03;
                c29003Dkt.A00 = 1;
                objA00 = A06(fbUserSession2, threadKey2, writeWithAiService, c29003Dkt);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                list = (List) objA00;
                name = ((User) C273418w.A0D(writeWithAiService.A00)).A0a;
                if (name != null) {
                    String strA02 = "";
                    graphQlCallInputA0H = AbstractC22352AkD.A0H(97);
                    graphQlCallInputA0H.A0A("sensitive_string_value", strA02);
                    c29003Dkt.A01 = writeWithAiService;
                    c29003Dkt.A02 = obj;
                    c29003Dkt.A03 = fbUserSession2;
                    c29003Dkt.A04 = threadKey2;
                    c29003Dkt.A05 = c70z2;
                    c29003Dkt.A06 = strA03;
                    c29003Dkt.A07 = list;
                    c29003Dkt.A08 = graphQlCallInputA0H;
                    c29003Dkt.A00 = 2;
                    objA00 = writeWithAiService.A05(fbUserSession2, threadKey2, c70z2, c29003Dkt);
                    if (objA00 == c0ay) {
                    }
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(152);
                    c58472jeA0H3.A0A("surface_type", "MESSENGER");
                    c58472jeA0H3.A0A("thread_id", AbstractC93744aC.A0n(threadKey2));
                    c58472jeA0H3.A0A("prompt_session_id", strA03);
                    c58472jeA0H3.A0B("message_list", list);
                    c58472jeA0H3.A06(graphQlCallInputA0H, "viewer_full_name");
                    graphQlQueryParamSetA0U2.A01(c58472jeA0H3, "params");
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C23670BHf.class, null, "MSGWWAIColdStartDeidentifiedQuery", null, "fbandroid", null, 1685360545, 1536, 2610455666L, 2610455666L, false, true));
                    C92434Tx.A00((C92434Tx) objA00, c84793wtA0F);
                    SettableFuture settableFutureA0T2 = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F);
                    c29003Dkt.A01 = writeWithAiService;
                    c29003Dkt.A02 = fbUserSession2;
                    c29003Dkt.A03 = threadKey2;
                    c29003Dkt.A04 = c70z2;
                    numA0k = null;
                    c29003Dkt.A05 = null;
                    c29003Dkt.A06 = null;
                    c29003Dkt.A07 = null;
                    c29003Dkt.A08 = null;
                    c29003Dkt.A00 = 3;
                    objA00 = C5L7.A00(settableFutureA0T2, c29003Dkt);
                    if (objA00 == c0ay) {
                    }
                    objA0u = (GraphQLResult) objA00;
                    Object obj3 = objA0u;
                    if (objA0u instanceof C0AK) {
                    }
                    AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj3;
                    if (abstractC1519679d3 != null) {
                    }
                }
            }
        } else if (i2 == 1) {
            strA03 = (String) c29003Dkt.A06;
            c70z2 = (C70z) c29003Dkt.A05;
            threadKey2 = (ThreadKey) c29003Dkt.A04;
            fbUserSession2 = (FbUserSession) c29003Dkt.A03;
            obj = c29003Dkt.A02;
            writeWithAiService = (WriteWithAiService) c29003Dkt.A01;
            C0AX.A01(objA00);
            list = (List) objA00;
            name = ((User) C273418w.A0D(writeWithAiService.A00)).A0a;
            if (name != null || (strA02 = name.A02()) == null) {
                String strA022 = "";
            }
            graphQlCallInputA0H = AbstractC22352AkD.A0H(97);
            graphQlCallInputA0H.A0A("sensitive_string_value", strA022);
            c29003Dkt.A01 = writeWithAiService;
            c29003Dkt.A02 = obj;
            c29003Dkt.A03 = fbUserSession2;
            c29003Dkt.A04 = threadKey2;
            c29003Dkt.A05 = c70z2;
            c29003Dkt.A06 = strA03;
            c29003Dkt.A07 = list;
            c29003Dkt.A08 = graphQlCallInputA0H;
            c29003Dkt.A00 = 2;
            objA00 = writeWithAiService.A05(fbUserSession2, threadKey2, c70z2, c29003Dkt);
            if (objA00 == c0ay) {
                return c0ay;
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U22 = AbstractC93734aB.A0U();
            C58472je c58472jeA0H32 = AbstractC22352AkD.A0H(152);
            c58472jeA0H32.A0A("surface_type", "MESSENGER");
            c58472jeA0H32.A0A("thread_id", AbstractC93744aC.A0n(threadKey2));
            c58472jeA0H32.A0A("prompt_session_id", strA03);
            c58472jeA0H32.A0B("message_list", list);
            c58472jeA0H32.A06(graphQlCallInputA0H, "viewer_full_name");
            graphQlQueryParamSetA0U22.A01(c58472jeA0H32, "params");
            C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U22, new C84783ws(C23670BHf.class, null, "MSGWWAIColdStartDeidentifiedQuery", null, "fbandroid", null, 1685360545, 1536, 2610455666L, 2610455666L, false, true));
            C92434Tx.A00((C92434Tx) objA00, c84793wtA0F2);
            SettableFuture settableFutureA0T22 = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F2);
            c29003Dkt.A01 = writeWithAiService;
            c29003Dkt.A02 = fbUserSession2;
            c29003Dkt.A03 = threadKey2;
            c29003Dkt.A04 = c70z2;
            numA0k = null;
            c29003Dkt.A05 = null;
            c29003Dkt.A06 = null;
            c29003Dkt.A07 = null;
            c29003Dkt.A08 = null;
            c29003Dkt.A00 = 3;
            objA00 = C5L7.A00(settableFutureA0T22, c29003Dkt);
            if (objA00 == c0ay) {
            }
            objA0u = (GraphQLResult) objA00;
            Object obj32 = objA0u;
            if (objA0u instanceof C0AK) {
            }
            AbstractC1519679d abstractC1519679d32 = (AbstractC1519679d) obj32;
            if (abstractC1519679d32 != null) {
            }
        } else if (i2 == 2) {
            graphQlCallInputA0H = (GraphQlCallInput) c29003Dkt.A08;
            list = (List) c29003Dkt.A07;
            strA03 = (String) c29003Dkt.A06;
            c70z2 = (C70z) c29003Dkt.A05;
            threadKey2 = (ThreadKey) c29003Dkt.A04;
            fbUserSession2 = (FbUserSession) c29003Dkt.A03;
            writeWithAiService = (WriteWithAiService) c29003Dkt.A01;
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U222 = AbstractC93734aB.A0U();
            C58472je c58472jeA0H322 = AbstractC22352AkD.A0H(152);
            c58472jeA0H322.A0A("surface_type", "MESSENGER");
            c58472jeA0H322.A0A("thread_id", AbstractC93744aC.A0n(threadKey2));
            c58472jeA0H322.A0A("prompt_session_id", strA03);
            c58472jeA0H322.A0B("message_list", list);
            c58472jeA0H322.A06(graphQlCallInputA0H, "viewer_full_name");
            graphQlQueryParamSetA0U222.A01(c58472jeA0H322, "params");
            C84793wt c84793wtA0F22 = C18O.A0F(graphQlQueryParamSetA0U222, new C84783ws(C23670BHf.class, null, "MSGWWAIColdStartDeidentifiedQuery", null, "fbandroid", null, 1685360545, 1536, 2610455666L, 2610455666L, false, true));
            C92434Tx.A00((C92434Tx) objA00, c84793wtA0F22);
            SettableFuture settableFutureA0T222 = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F22);
            c29003Dkt.A01 = writeWithAiService;
            c29003Dkt.A02 = fbUserSession2;
            c29003Dkt.A03 = threadKey2;
            c29003Dkt.A04 = c70z2;
            numA0k = null;
            try {
                c29003Dkt.A05 = null;
                c29003Dkt.A06 = null;
                c29003Dkt.A07 = null;
                c29003Dkt.A08 = null;
                c29003Dkt.A00 = 3;
                objA00 = C5L7.A00(settableFutureA0T222, c29003Dkt);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                objA0u = (GraphQLResult) objA00;
            } catch (Throwable th3) {
                th = th3;
                objA0u = AbstractC22352AkD.A0u(th);
                Object obj322 = objA0u;
                if (objA0u instanceof C0AK) {
                }
                AbstractC1519679d abstractC1519679d322 = (AbstractC1519679d) obj322;
                if (abstractC1519679d322 != null) {
                }
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                A09(fbUserSession2, threadKey2, c70z2, writeWithAiService, string);
                return new BVm(string, null, null);
            }
            Object obj3222 = objA0u;
            if (objA0u instanceof C0AK) {
            }
            AbstractC1519679d abstractC1519679d3222 = (AbstractC1519679d) obj3222;
            if (abstractC1519679d3222 != null) {
                if (A0J == 0) {
                }
                if (A0J != 0) {
                    if (A0J != 0) {
                        intValue = treeJNIA0L.getIntValue(-1198128887);
                        A0y = A0y;
                        A0t = A0t;
                        numA0k = AbstractC22352AkD.A0k(intValue);
                    }
                }
            }
        } else if (i2 == 3) {
            c70z2 = (C70z) c29003Dkt.A04;
            threadKey2 = (ThreadKey) c29003Dkt.A03;
            fbUserSession2 = (FbUserSession) c29003Dkt.A02;
            writeWithAiService = (WriteWithAiService) c29003Dkt.A01;
            C0AX.A01(objA00);
            numA0k = null;
            try {
                objA0u = (GraphQLResult) objA00;
            } catch (Throwable th4) {
                th = th4;
                objA0u = AbstractC22352AkD.A0u(th);
                Object obj32222 = objA0u;
                if (objA0u instanceof C0AK) {
                }
                AbstractC1519679d abstractC1519679d32222 = (AbstractC1519679d) obj32222;
                if (abstractC1519679d32222 != null) {
                }
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                A09(fbUserSession2, threadKey2, c70z2, writeWithAiService, string);
                return new BVm(string, null, null);
            }
            Object obj322222 = objA0u;
            if (objA0u instanceof C0AK) {
                obj322222 = numA0k;
            }
            AbstractC1519679d abstractC1519679d322222 = (AbstractC1519679d) obj322222;
            A0J = (abstractC1519679d322222 != null || (ht4 = (HT4) abstractC1519679d322222.A03) == null) ? numA0k : C18N.A0J(ht4, C23669BHe.class, 624556300, -245206843);
            if (A0J == 0) {
                ImmutableList immutableListA0c = A0J.A0c(-1525319953, C23668BHd.class, 823629392);
                A0y = AbstractC22356AkH.A0y(immutableListA0c);
                Iterator it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    String strA0t = AbstractC93734aB.A0V(it).A0t(951530617);
                    if (strA0t != null) {
                        A0y.add(strA0t);
                    }
                }
            } else {
                A0y = numA0k;
            }
            A0t = (A0J != 0 || (ht4A0J = C18N.A0J(A0J, C23667BHc.class, 3658093, -8284988)) == null) ? numA0k : ht4A0J.A0t(1847552473);
            if (A0J != 0 && (treeJNIA0L = A0J.A0L(96784904, C23666BHb.class, -2043236624)) != null) {
                intValue = treeJNIA0L.getIntValue(-1198128887);
                A0y = A0y;
                A0t = A0t;
                numA0k = AbstractC22352AkD.A0k(intValue);
            }
        } else {
            if (i2 != 4) {
                throw AnonymousClass001.A0N();
            }
            c70z2 = (C70z) c29003Dkt.A04;
            threadKey2 = (ThreadKey) c29003Dkt.A03;
            fbUserSession2 = (FbUserSession) c29003Dkt.A02;
            writeWithAiService = (WriteWithAiService) c29003Dkt.A01;
            try {
                C0AX.A01(objA00);
                numA0k = null;
                try {
                    objA0u = (GraphQLResult) objA00;
                } catch (Throwable th5) {
                    th = th5;
                    objA0u = AbstractC22352AkD.A0u(th);
                    Object obj222 = objA0u;
                    if (objA0u instanceof C0AK) {
                    }
                    AbstractC1519679d abstractC1519679d22 = (AbstractC1519679d) obj222;
                    if (abstractC1519679d22 == null) {
                    }
                    thA00 = C0AW.A00(objA0u);
                    if (thA00 != null) {
                    }
                    A09(fbUserSession2, threadKey2, c70z2, writeWithAiService, string);
                    return new BVm(string, null, null);
                }
            } catch (Throwable th6) {
                th = th6;
                numA0k = null;
                objA0u = AbstractC22352AkD.A0u(th);
                Object obj2222 = objA0u;
                if (objA0u instanceof C0AK) {
                }
                AbstractC1519679d abstractC1519679d222 = (AbstractC1519679d) obj2222;
                if (abstractC1519679d222 == null) {
                }
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                    if (numA0k != null) {
                    }
                }
                A09(fbUserSession2, threadKey2, c70z2, writeWithAiService, string);
                return new BVm(string, null, null);
            }
            Object obj22222 = objA0u;
            if (objA0u instanceof C0AK) {
                obj22222 = numA0k;
            }
            AbstractC1519679d abstractC1519679d2222 = (AbstractC1519679d) obj22222;
            A0J2 = (abstractC1519679d2222 == null || (ht42 = (HT4) abstractC1519679d2222.A03) == null) ? numA0k : C18N.A0J(ht42, BHO.class, 1276980495, -704772039);
            if (A0J2 == 0) {
                ImmutableList immutableListA0c2 = A0J2.A0c(-1525319953, BHN.class, -1629257985);
                A0y = AbstractC22356AkH.A0y(immutableListA0c2);
                Iterator it2 = immutableListA0c2.iterator();
                while (it2.hasNext()) {
                    String strA0t2 = AbstractC93734aB.A0V(it2).A0t(951530617);
                    if (strA0t2 != null) {
                        A0y.add(strA0t2);
                    }
                }
            } else {
                A0y = numA0k;
            }
            A0t = (A0J2 != 0 || (ht4A0J2 = C18N.A0J(A0J2, BHM.class, 3658093, -444175761)) == null) ? numA0k : ht4A0J2.A0t(1847552473);
            if (A0J2 != 0 && (treeJNIA0L2 = A0J2.A0L(96784904, BHL.class, -193070912)) != null) {
                intValue = treeJNIA0L2.getIntValue(-1198128887);
                A0y = A0y;
                A0t = A0t;
                numA0k = AbstractC22352AkD.A0k(intValue);
            }
        }
        thA00 = C0AW.A00(objA0u);
        if (thA00 != null || (string = thA00.getMessage()) == null) {
            if (numA0k != null) {
                if (A0y == 0) {
                    string = "Error empty server response";
                }
                writeWithAiService.A08(fbUserSession2, threadKey2, c70z2);
                if (A0y == 0) {
                    return new BVm(null, null, null);
                }
                C23972BVl c23972BVl = new C23972BVl();
                c23972BVl.A01 = A0y;
                c23972BVl.A00 = A0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23972BVl;
            }
            string = numA0k.toString();
        }
        A09(fbUserSession2, threadKey2, c70z2, writeWithAiService, string);
        return new BVm(string, null, null);
    }
}
