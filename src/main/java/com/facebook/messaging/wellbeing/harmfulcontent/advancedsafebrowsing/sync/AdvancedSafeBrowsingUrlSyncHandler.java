package com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18180ln;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass469;
import p000X.C03G;
import p000X.C05A;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C122505pi;
import p000X.C122515pj;
import p000X.C187358rd;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C30190ECh;
import p000X.C31667EqU;
import p000X.C31668EqV;
import p000X.C31669EqW;
import p000X.C33962Fyv;
import p000X.C35643Gws;
import p000X.C42811uK;
import p000X.C48c;
import p000X.C4GG;
import p000X.C4GJ;
import p000X.C66V;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C92434Tx;
import p000X.C93804aI;
import p000X.DI6;
import p000X.ECa;
import p000X.ED3;
import p000X.ED7;
import p000X.EGD;
import p000X.F7t;
import p000X.G1L;
import p000X.G3W;
import p000X.GvG;
import p000X.Gx9;
import p000X.H90;
import p000X.HIX;
import p000X.HO8;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC30531Og;
import p000X.InterfaceC872644c;
import p000X.InterfaceExecutorC879147r;
import p000X.Rz0;
import p000X.S0Y;

/* loaded from: classes4.dex */
public final class AdvancedSafeBrowsingUrlSyncHandler extends ViewModel implements InterfaceC30531Og {
    public int A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C93804aI A07;
    public final C93804aI A08;
    public final C122505pi A09;
    public final C273418w A0A;

    public AdvancedSafeBrowsingUrlSyncHandler(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A05 = C273518x.A00(65663);
        this.A03 = C273518x.A00(16406);
        this.A09 = (C122505pi) C1C7.A02(null, fbUserSession, 98447);
        this.A07 = new C93804aI(970334098);
        this.A08 = new C93804aI(970327380);
        this.A0A = C273318u.A00(82248);
        this.A06 = C273318u.A00(66216);
        this.A04 = C273318u.A00(147493);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01a0 A[Catch: Exception -> 0x01d4, TryCatch #0 {Exception -> 0x01d4, blocks: (B:29:0x012e, B:30:0x0131, B:32:0x0137, B:34:0x01a0, B:35:0x01a5, B:38:0x01bf, B:16:0x0080, B:18:0x0086, B:20:0x0092, B:25:0x00c7, B:26:0x00ce), top: B:44:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C92434Tx c92434Tx, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, HO8 ho8, Integer num, Integer num2, Object obj, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg) {
        HIX hix;
        C03G c03g;
        int iA08;
        boolean zA1X;
        Number number;
        C03G c03g2;
        String str5 = str2;
        String str6 = str3;
        String str7 = str4;
        Number number2 = num;
        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler2 = advancedSafeBrowsingUrlSyncHandler;
        HO8 ho82 = ho8;
        String str8 = str;
        Number number3 = num2;
        if (interfaceC09350Kg instanceof HIX) {
            hix = (HIX) interfaceC09350Kg;
            int i = hix.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                hix.label = i - Integer.MIN_VALUE;
            } else {
                hix = new HIX(advancedSafeBrowsingUrlSyncHandler2, interfaceC09350Kg);
            }
        }
        Object objA0F = hix.result;
        C0AY c0ay = C0AY.A02;
        int i2 = hix.label;
        try {
        } catch (Exception e) {
            A07(advancedSafeBrowsingUrlSyncHandler2, ho82, String.valueOf(e.getMessage()));
        }
        if (i2 == 0) {
            C0AX.A01(objA0F);
            int i3 = advancedSafeBrowsingUrlSyncHandler2.A00;
            if (i3 > 1) {
                A07(advancedSafeBrowsingUrlSyncHandler2, ho82, AbstractC10760Rg.A0V("Maximum ruleset retry count reached: ", i3));
                return C0Es.A00;
            }
            c03g = new C03G();
            c03g.element = c92434Tx;
            A05(advancedSafeBrowsingUrlSyncHandler2);
            FbUserSession fbUserSession = advancedSafeBrowsingUrlSyncHandler2.A02;
            iA08 = C18N.A08(C1CO.A03(), 72623460275062156L);
            A05(advancedSafeBrowsingUrlSyncHandler2);
            zA1X = C18N.A1X(C1CO.A03(), 72341985298423908L);
            if (c03g.element != null) {
                number = null;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str5, 0);
                graphQlQueryParamSetA0U.A06("oprfRequest", str5);
                C24750yX.A0G(str6, 0);
                graphQlQueryParamSetA0U.A06("payload", str6);
                graphQlQueryParamSetA0U.A06("teeKey", str7);
                graphQlQueryParamSetA0U.A05("time_interval_since_ruleset_sync", number2);
                graphQlQueryParamSetA0U.A05(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, number);
                graphQlQueryParamSetA0U.A05("server_payload_request", number3);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31667EqU.class, null, "LookupUrlSafetyFromTeeQuery", null, "fbandroid", null, -1276938838, 1536, 473526294L, 473526294L, false, true));
                c84793wtA0F.A0D(((C92434Tx) c03g.element).A00);
                c84793wtA0F.A0E(((C92434Tx) c03g.element).A01);
                if (zA1X) {
                    c84793wtA0F.A0A(iA08);
                }
                H90 h90 = new H90(obj, advancedSafeBrowsingUrlSyncHandler2, ho82, c03g, str8, 2);
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(advancedSafeBrowsingUrlSyncHandler2.A02, c84793wtA0F);
                advancedSafeBrowsingUrlSyncHandler2.A08.A01(advancedSafeBrowsingUrlSyncHandler2.A00 != 0 ? "start_network_request_1" : "start_network_request_2");
                C1E6.A0E(h90, settableFutureA0T, (AnonymousClass469) C273418w.A0D(advancedSafeBrowsingUrlSyncHandler2.A03));
                return C0Es.A00;
            }
            Integer num3 = zA1X ? new Integer(iA08) : null;
            hix.L$0 = advancedSafeBrowsingUrlSyncHandler2;
            hix.L$1 = str8;
            hix.L$2 = obj;
            hix.L$3 = str5;
            hix.L$4 = str6;
            hix.L$5 = str7;
            hix.L$6 = number2;
            hix.L$7 = ho82;
            hix.L$8 = number3;
            number = null;
            hix.L$9 = null;
            hix.L$10 = c03g;
            hix.L$11 = c03g;
            hix.I$0 = iA08;
            hix.Z$0 = zA1X;
            hix.label = 1;
            String str9 = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(hix));
            c42811uK.A0G();
            advancedSafeBrowsingUrlSyncHandler2.A08.A01("start_ohai_acs_request");
            ((C66V) AbstractC29061Hl.A06(fbUserSession, 66310)).A02(new DI6(c42811uK), null, num3, "MSGR_AdvancedSafeBrowsing");
            objA0F = c42811uK.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
            c03g2 = c03g;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            zA1X = hix.Z$0;
            iA08 = hix.I$0;
            c03g = (C03G) hix.L$11;
            c03g2 = (C03G) hix.L$10;
            number = (Number) hix.L$9;
            number3 = (Number) hix.L$8;
            ho82 = (HO8) hix.L$7;
            number2 = (Number) hix.L$6;
            str7 = (String) hix.L$5;
            str6 = (String) hix.L$4;
            str5 = (String) hix.L$3;
            obj = hix.L$2;
            str8 = (String) hix.L$1;
            advancedSafeBrowsingUrlSyncHandler2 = (AdvancedSafeBrowsingUrlSyncHandler) hix.L$0;
            C0AX.A01(objA0F);
        }
        c03g.element = objA0F;
        c03g = c03g2;
        GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
        C24750yX.A0G(str5, 0);
        graphQlQueryParamSetA0U2.A06("oprfRequest", str5);
        C24750yX.A0G(str6, 0);
        graphQlQueryParamSetA0U2.A06("payload", str6);
        graphQlQueryParamSetA0U2.A06("teeKey", str7);
        graphQlQueryParamSetA0U2.A05("time_interval_since_ruleset_sync", number2);
        graphQlQueryParamSetA0U2.A05(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, number);
        graphQlQueryParamSetA0U2.A05("server_payload_request", number3);
        C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C31667EqU.class, null, "LookupUrlSafetyFromTeeQuery", null, "fbandroid", null, -1276938838, 1536, 473526294L, 473526294L, false, true));
        c84793wtA0F2.A0D(((C92434Tx) c03g.element).A00);
        c84793wtA0F2.A0E(((C92434Tx) c03g.element).A01);
        if (zA1X) {
        }
        H90 h902 = new H90(obj, advancedSafeBrowsingUrlSyncHandler2, ho82, c03g, str8, 2);
        SettableFuture settableFutureA0T2 = AbstractC93744aC.A0T(advancedSafeBrowsingUrlSyncHandler2.A02, c84793wtA0F2);
        advancedSafeBrowsingUrlSyncHandler2.A08.A01(advancedSafeBrowsingUrlSyncHandler2.A00 != 0 ? "start_network_request_1" : "start_network_request_2");
        C1E6.A0E(h902, settableFutureA0T2, (AnonymousClass469) C273418w.A0D(advancedSafeBrowsingUrlSyncHandler2.A03));
        return C0Es.A00;
    }

    public static final List A01(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long lA0g = AbstractC18180ln.A0g(AnonymousClass001.A0h(it));
            if (lA0g != null) {
                arrayListA0t.add(lA0g);
            }
        }
        return arrayListA0t;
    }

    public static final void A02(C92434Tx c92434Tx, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, HO8 ho8, String str) {
        try {
            advancedSafeBrowsingUrlSyncHandler.A08.A01(advancedSafeBrowsingUrlSyncHandler.A00 == 0 ? "start_xplat_retrive_data_required_for_lookup_1" : "start_xplat_retrive_data_required_for_lookup_2");
            C122505pi c122505pi = advancedSafeBrowsingUrlSyncHandler.A09;
            G3W g3w = new G3W(c92434Tx, advancedSafeBrowsingUrlSyncHandler, ho8, str);
            C24750yX.A0G(str, 0);
            if (str.length() == 0) {
                String strA0Z = AbstractC10760Rg.A0Z("Advanced safe browsing: Invalid Url ", str);
                C24750yX.A0G(strA0Z, 0);
                A07(g3w.A01, g3w.A02, strA0Z);
                return;
            }
            try {
                C122515pj c122515pj = c122505pi.A03;
                ED3 ed3 = new ED3(g3w, 10);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c122515pj, 0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, ed3);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new S0Y(c122515pj, mailboxFutureImplA06, str, 7), false);
            } catch (Exception e) {
                String strA0Z2 = AnonymousClass001.A0Z(e, "Advanced safe browsing: error detected at retrieveDataRequiredForServerLookup. + ", AnonymousClass001.A0k());
                C24750yX.A0G(strA0Z2, 0);
                A07(g3w.A01, g3w.A02, strA0Z2);
            }
        } catch (Exception e2) {
            A07(advancedSafeBrowsingUrlSyncHandler, ho8, AbstractC10760Rg.A1C("Exception in validateUrlWithServerLookup ", e2));
        }
    }

    public static final void A03(C31669EqW c31669EqW, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler) {
        A05(advancedSafeBrowsingUrlSyncHandler);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341985298292835L);
        C93804aI c93804aI = advancedSafeBrowsingUrlSyncHandler.A07;
        ImmutableList immutableListA0R = AbstractC93764aE.A0R(c31669EqW, -350850429);
        if (!zA1X) {
            c93804aI.A02("delete_decision", immutableListA0R.size());
            if (AbstractC93764aE.A0R(c31669EqW, -350850429).isEmpty()) {
                A04(c31669EqW, advancedSafeBrowsingUrlSyncHandler);
                return;
            }
            C122505pi c122505pi = advancedSafeBrowsingUrlSyncHandler.A09;
            List listA01 = A01(AbstractC93764aE.A0R(c31669EqW, -350850429));
            ED7 ed7 = new ED7(39, c31669EqW, advancedSafeBrowsingUrlSyncHandler);
            C122515pj c122515pj = c122505pi.A03;
            C187358rd c187358rd = new C187358rd((Function1) ed7, 24);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c122515pj, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187358rd);
            if (interfaceExecutorC879147rA0P.CtE(new Rz0(1, c122515pj, mailboxFutureImplA06, listA01))) {
                return;
            }
            mailboxFutureImplA06.A08();
            return;
        }
        c93804aI.A02("delete_decision", immutableListA0R.size() + AbstractC93764aE.A0R(c31669EqW, 1456735096).size());
        c93804aI.A02("upsert_decision", c31669EqW.A0w().size());
        if (AbstractC93764aE.A0R(c31669EqW, -350850429).isEmpty() && AbstractC93764aE.A0R(c31669EqW, 1456735096).isEmpty() && c31669EqW.A0w().isEmpty()) {
            return;
        }
        C122505pi c122505pi2 = advancedSafeBrowsingUrlSyncHandler.A09;
        ImmutableList immutableListA0w = c31669EqW.A0w();
        List listA012 = A01(AbstractC93764aE.A0R(c31669EqW, -350850429));
        List listA013 = A01(AbstractC93764aE.A0R(c31669EqW, 1456735096));
        ECa eCa = new ECa(advancedSafeBrowsingUrlSyncHandler, 9);
        C122515pj c122515pj2 = c122505pi2.A03;
        C187358rd c187358rd2 = new C187358rd((Function1) eCa, 25);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c122515pj2, 0);
        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P2, c187358rd2);
        if (interfaceExecutorC879147rA0P2.CtE(new Gx9(1, c122515pj2, mailboxFutureImplA062, listA013, listA012, immutableListA0w))) {
            return;
        }
        mailboxFutureImplA062.A08();
    }

    public static final void A04(C31669EqW c31669EqW, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler) {
        C122505pi c122505pi = advancedSafeBrowsingUrlSyncHandler.A09;
        ImmutableList immutableListA0w = c31669EqW.A0w();
        C33962Fyv c33962Fyv = new C33962Fyv(advancedSafeBrowsingUrlSyncHandler);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator<E> it = immutableListA0w.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0t = ht4A0V.A0t(-1785530256);
            if (strA0t != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                AbstractC93764aE.A1B(strA0t, mapA0w);
                mapA0w.put("url_allowed", Long.valueOf(AbstractC93754aD.A07(ht4A0V.getBooleanValue(92906313) ? 1 : 0)));
                String strA0t2 = ht4A0V.A0t(-836763157);
                mapA0w.put("url_id", Long.valueOf(strA0t2 != null ? Long.parseLong(strA0t2) : 0L));
                builderA0x.add((Object) mapA0w);
            }
        }
        C122515pj c122515pj = c122505pi.A03;
        ImmutableList immutableListBuild = builderA0x.build();
        ED3 ed3 = new ED3(c33962Fyv, 11);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c122515pj, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, ed3);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new Rz0(2, c122515pj, mailboxFutureImplA06, immutableListBuild), false);
        advancedSafeBrowsingUrlSyncHandler.A07.A02("upsert_decision", c31669EqW.A0w().size());
    }

    public static final void A05(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler) {
        advancedSafeBrowsingUrlSyncHandler.A0A.A00.get();
    }

    public static final void A06(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler) {
        C93804aI c93804aI = advancedSafeBrowsingUrlSyncHandler.A08;
        c93804aI.A00();
        C0M4 c0m4 = advancedSafeBrowsingUrlSyncHandler.A05.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        String str = ((FbUserSessionImpl) advancedSafeBrowsingUrlSyncHandler.A02).A00;
        C28051Cd c28051Cd = C1DM.A0A;
        String strBGH = fbSharedPreferencesA0R.BGH(C18O.A0K(c28051Cd, str));
        if (strBGH == null) {
            strBGH = C18O.A0e();
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.CkF(C18O.A0K(c28051Cd, str), strBGH);
            c48cA0U.commit();
        }
        c93804aI.A03("qpl_join_id", strBGH);
    }

    public static final void A07(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, HO8 ho8, String str) {
        C93804aI c93804aI = advancedSafeBrowsingUrlSyncHandler.A08;
        c93804aI.A03("warn_for_lookup_url", "no");
        c93804aI.A04(false);
        DirectReports.A01("AdvancedSafeBrowsingUrlSyncHandler", str);
        A09(advancedSafeBrowsingUrlSyncHandler, AnonymousClass001.A0P(str), 970327380);
        ho8.CQT(false);
    }

    public static final void A08(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, ImmutableList immutableList) {
        if (!immutableList.isEmpty()) {
            A05(advancedSafeBrowsingUrlSyncHandler);
            if (C18N.A1X(C1CO.A03(), 72341985297571932L)) {
                advancedSafeBrowsingUrlSyncHandler.A07.A01("start_processing_ruleset");
                C122505pi c122505pi = advancedSafeBrowsingUrlSyncHandler.A09;
                GvG gvG = new GvG(advancedSafeBrowsingUrlSyncHandler);
                C273418w.A0G(c122505pi.A01);
                if (C18N.A1X(AbstractC93734aB.A0o(c122505pi.A00, 0), 72341985298751593L)) {
                    C122515pj c122515pj = c122505pi.A03;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        C31668EqV c31668EqV = (C31668EqV) it.next();
                        if (C122505pi.A04(c31668EqV.A0t(131214356), c31668EqV.getIntValue(351608024))) {
                            String strA0t = c31668EqV.A0t(131214356);
                            if (strA0t == null) {
                                throw C18N.A0j();
                            }
                            C122505pi.A03(c122505pi, strA0t, c31668EqV.getIntValue(351608024), c31668EqV.A0w().size());
                            arrayListA0t.add(C05A.A0D(C18N.A17("ruleset_id", C18O.A0c(strA0t)), C18N.A17("ruleset_version", Integer.valueOf(c31668EqV.getIntValue(351608024))), C18N.A17("mapped_rules_list", C122505pi.A00(c31668EqV.A0w()))));
                        }
                    }
                    ED3 ed3 = new ED3(gvG, 12);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c122515pj, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, ed3);
                    if (interfaceExecutorC879147rA0P.CtE(new EGD(9, c122515pj, mailboxFutureImplA06, arrayListA0t))) {
                        return;
                    }
                    mailboxFutureImplA06.A08();
                    return;
                }
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    if (!C122505pi.A04(ht4A0V.A0t(131214356), ht4A0V.getIntValue(351608024))) {
                        gvG.CQT(false);
                        return;
                    }
                }
                AtomicInteger atomicInteger = new AtomicInteger(0);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                Iterator<E> it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    C31668EqV c31668EqV2 = (C31668EqV) it2.next();
                    String strA0t2 = c31668EqV2.A0t(131214356);
                    if (strA0t2 == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    C122505pi.A03(c122505pi, strA0t2, c31668EqV2.getIntValue(351608024), c31668EqV2.A0w().size());
                    C122515pj c122515pj2 = c122505pi.A03;
                    String strA0t3 = c31668EqV2.A0t(131214356);
                    if (strA0t3 == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    long j = Long.parseLong(strA0t3);
                    int intValue = c31668EqV2.getIntValue(351608024);
                    c122515pj2.A01(new C35643Gws(3, gvG, immutableList, atomicInteger, atomicBoolean), C122505pi.A00(c31668EqV2.A0w()), intValue, j);
                }
                return;
            }
        }
        advancedSafeBrowsingUrlSyncHandler.A07.A04(true);
    }

    public static final void A09(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, Exception exc, int i) {
        AbstractC93754aD.A1H((C0NX) C273418w.A0D(advancedSafeBrowsingUrlSyncHandler.A06), "AdvancedSafeBrowsingUrlSyncHandler", exc, i);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            throw C18P.A0c(str);
        }
        C0M4 c0m4 = this.A05.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        FbUserSession fbUserSession = this.A02;
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        if (new Date().getTime() > C18O.A06(fbSharedPreferencesA0R, C18O.A0K(C1DM.A09, str2))) {
            String strA0q = AbstractC93754aD.A0q(C18N.A0R(c0m4), C18O.A0K(C1DM.A08, str2));
            C122505pi c122505pi = this.A09;
            G1L g1l = new G1L(this, strA0q);
            C122515pj c122515pj = c122505pi.A03;
            ED3 ed3 = new ED3(g1l, 9);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c122515pj.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, ed3);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C30190ECh(c122515pj, mailboxFutureImplA06, 9), false);
        }
        A05(this);
        if (!C18N.A1X(C1CO.A03(), 72341985298686056L) || C18N.A0R(c0m4).Ac7(C18O.A0K(C1DM.A4S, str2), false)) {
            return;
        }
        C273418w.A0G(this.A04);
        ECa eCa = new ECa(this, 10);
        F7t f7t = new F7t((C4GJ) C1C7.A05(fbUserSession, 16585));
        C187358rd c187358rd = new C187358rd((Function1) eCa, 26);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7t, 0);
        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187358rd);
        if (interfaceExecutorC879147rA0P.CtE(new C30190ECh(f7t, mailboxFutureImplA062, 15))) {
            return;
        }
        mailboxFutureImplA062.cancel(false);
    }
}
