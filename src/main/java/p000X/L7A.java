package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.dextricks.Constants;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowActivity;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class L7A implements InterfaceC09450Kv {
    public final C0M4 A00;
    public final C0M4 A01;

    public L7A(C0M4 c0m4, C0M4 c0m42) {
        this.A01 = c0m4;
        this.A00 = c0m42;
    }

    public void A01(Context context, Intent intent, Object obj) {
        C58342jQ c58342jQ;
        AbstractC46989MZk abstractC46989MZk;
        OWO nq9;
        C0NH c0nhA06;
        EnumC16870jG enumC16870jG;
        String str;
        String str2;
        String stringExtra;
        Uri uriA0F;
        String scheme;
        String scheme2;
        String stringExtra2;
        Integer num;
        int i;
        if (this instanceof C45203LWz) {
            C461020s.A00((C461020s) obj, 3, C18P.A0D(((C45203LWz) this).A00));
            return;
        }
        if (this instanceof C45200LWw) {
            C69913Ie c69913Ie = (C69913Ie) obj;
            Activity activityA0D = ((C1GO) C273418w.A0D(((C45200LWw) this).A00)).A0D();
            if (activityA0D == null) {
                if (c69913Ie != null) {
                    c69913Ie.A01 = false;
                    return;
                }
                return;
            }
            if (c69913Ie != null) {
                c69913Ie.A01 = true;
            }
            if (intent == null || (stringExtra2 = intent.getStringExtra(C18M.A00(954))) == null) {
                stringExtra2 = "ErrorGeneralCheckpoint";
            }
            if (c69913Ie != null) {
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(activityA0D);
                if (stringExtra2.equals("828281030927956")) {
                    num = 2132022327;
                    i = 2132022326;
                } else {
                    num = 2132020057;
                    i = 2132020054;
                }
                Integer numValueOf = Integer.valueOf(i);
                int iIntValue = num.intValue();
                int iIntValue2 = numValueOf.intValue();
                HT8 ht8 = new HT8(activityA0D);
                ht8.A0M(iIntValue);
                ht8.A05(iIntValue2);
                ht8.A0D(new DialogInterfaceOnClickListenerC34448GTb(activityA0D, fbUserSessionA08, c69913Ie, stringExtra2, 4), 2132020055);
                ht8.A0B(new NQf(c69913Ie, fbUserSessionA08, stringExtra2, 2), 2132020056);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA03 = ht8.A03();
                c69913Ie.A00 = dialogInterfaceC37358HogA03;
                dialogInterfaceC37358HogA03.setCanceledOnTouchOutside(false);
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c69913Ie.A00;
                if (dialogInterfaceC37358Hog != null) {
                    dialogInterfaceC37358Hog.setCancelable(false);
                }
                C48326MzL c48326MzL = (C48326MzL) C273418w.A0D(((C47857MpS) C273418w.A0D(c69913Ie.A05)).A00);
                AnonymousClass397 anonymousClass397 = AnonymousClass397.POST_LOGIN_CHECKPOINT;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c48326MzL.A00), "mwa_mobile_login");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "SCREEN_APPEAR");
                    c62112rgA0A.A7f(TraceFieldType.RequestID, c48326MzL.A01);
                    c62112rgA0A.A7f("sdk_name", "NATIVE");
                    c62112rgA0A.A5q(anonymousClass397, "screen_name");
                    c62112rgA0A.A7f("checkpoint_id", stringExtra2);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof C45198LWu) {
            C69893Hy c69893Hy = (C69893Hy) obj;
            C1GO c1go = (C1GO) C272118f.A01(65725);
            if (c1go.A0I() || !c1go.A0J()) {
                c69893Hy.A00 = false;
                return;
            }
            C96474fV c96474fV = (C96474fV) C272118f.A01(49567);
            C97244gu c97244gu = (C97244gu) AbstractC272018e.A05(49452);
            if (intent == null || (stringExtra = intent.getStringExtra(C18M.A00(1157))) == null) {
                return;
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("http_header_url", stringExtra);
            String strA00 = C96474fV.A00(c96474fV, mapA0w);
            C0M4 c0m4 = c97244gu.A03;
            AbstractC93744aC.A17(AbstractC93754aD.A0B(c0m4));
            Activity activityA0B = AbstractC93754aD.A0B(c0m4);
            if (((C97284gy) c97244gu.A06.get()).A00(activityA0B, null, strA00)) {
                try {
                    C47966MrH c47966MrH = (C47966MrH) c97244gu.A05.get();
                    AbstractC93754aD.A1K(activityA0B, strA00);
                    AbstractC44810L6p.A1I(AbstractC272018e.A07(activityA0B, 65552));
                    if (((C97284gy) C273418w.A0D(c47966MrH.A00)).A01(activityA0B, null, strA00) && (((scheme = (uriA0F = AbstractC93734aB.A0F(stringExtra)).getScheme()) != null && scheme.equalsIgnoreCase("fb-messenger")) || ((scheme2 = uriA0F.getScheme()) != null && scheme2.equalsIgnoreCase("fb-messenger-secure")))) {
                        Intent intentAddFlags = AbstractC93734aB.A0D(uriA0F).addFlags(Constants.LOAD_RESULT_PGO);
                        C24750yX.A0C(intentAddFlags);
                        if (C18N.A1X((InterfaceC88924Cq) ECJ.A0d(c47966MrH.A01), 72341379707050872L)) {
                            intentAddFlags.setClass(activityA0B, MessengerPrivacyFlowActivity.class);
                        }
                        AbstractC10200Or.A09(activityA0B, intentAddFlags);
                    }
                    InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) c97244gu.A04.get();
                    EnumC96704fv enumC96704fv = EnumC96704fv.CLIENT_FLOW_LAUNCH;
                    long jA00 = C97244gu.A00(c97244gu);
                    String queryParameter = C0C4.A04(stringExtra).getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                    C62112rg c62112rgA0A2 = C18O.A0A(interfaceC12540aG, "privacy_flow_trigger_event");
                    if (c62112rgA0A2.isSampled()) {
                        c62112rgA0A2.A5q(enumC96704fv, "trigger_event");
                        c62112rgA0A2.A7f("flow_name", queryParameter);
                        c62112rgA0A2.A0J("ttl");
                        c62112rgA0A2.A7f("extra_data_json", strA00);
                        c62112rgA0A2.A6X("process_time", Long.valueOf(jA00));
                        c62112rgA0A2.Beo();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    InterfaceC12540aG interfaceC12540aG2 = (InterfaceC12540aG) c97244gu.A04.get();
                    EnumC96704fv enumC96704fv2 = EnumC96704fv.CLIENT_ERROR;
                    String strA1C = AbstractC10760Rg.A1C("Launcher failure: ", th);
                    long jA002 = C97244gu.A00(c97244gu);
                    String queryParameter2 = C0C4.A04(stringExtra).getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                    C18960nH.A0N(AbstractC93724aA.A00(825), "%s; flow name '%s', behavior '%s', deeplink '%s''", strA1C, queryParameter2, "DEFAULT_LAUNCH", stringExtra);
                    C62112rg c62112rgA0A3 = C18O.A0A(interfaceC12540aG2, "privacy_flow_trigger_event");
                    if (c62112rgA0A3.isSampled()) {
                        c62112rgA0A3.A5q(enumC96704fv2, "trigger_event");
                        c62112rgA0A3.A7f("flow_name", queryParameter2);
                        c62112rgA0A3.A0J("ttl");
                        c62112rgA0A3.A7f("extra_data_json", strA00);
                        c62112rgA0A3.A6X("process_time", Long.valueOf(jA002));
                        c62112rgA0A3.A7f(AbstractC93724aA.A00(1665), strA1C);
                        c62112rgA0A3.Beo();
                    }
                    throw th;
                }
            }
            return;
        }
        if (!(this instanceof C45202LWy)) {
            if (!(this instanceof C45201LWx)) {
                NDN ndn = (NDN) obj;
                int iA04 = AbstractC93754aD.A04(context, ndn, 0);
                FbUserSession fbUserSessionA082 = AbstractC93764aE.A08(context);
                C273418w.A0G(((C45199LWv) this).A00);
                if (C18N.A1X(C1CO.A0B(fbUserSessionA082, 0), 2342158469529872191L)) {
                    try {
                        if (C24750yX.areEqual(intent != null ? intent.getAction() : null, "com.facebook.ixttriggers.events.ENROLLMENT_CLEARED_EVENT")) {
                            try {
                                c58342jQ = (C58342jQ) C273418w.A0D(ndn.A01);
                                C58342jQ.A01(c58342jQ).A00();
                            } catch (Exception e) {
                                C273418w.A06(ndn.A00).softReport(NDN.A03, "Failed to start blocked triggers", e);
                            }
                            try {
                                LinkedHashSet<InterstitialTrigger> linkedHashSet = new LinkedHashSet((HashSet) ((C48626NDa) C273418w.A0D(((C58422jY) C1C7.A02(null, fbUserSessionA082, 131103)).A00)).A04.getValue());
                                C58342jQ.A0M(c58342jQ);
                                for (InterstitialTrigger interstitialTrigger : linkedHashSet) {
                                    C121635o5 c121635o5 = (C121635o5) C273418w.A0D(ndn.A02);
                                    C24750yX.A0G(interstitialTrigger, iA04);
                                    C121635o5.A01(context, fbUserSessionA082, c121635o5, interstitialTrigger, InterfaceC58382jU.class, null);
                                }
                                return;
                            } catch (Throwable th2) {
                                C58342jQ.A0M(c58342jQ);
                                throw th2;
                            }
                        }
                        return;
                    } finally {
                        ((C58342jQ) C273418w.A0D(ndn.A01)).A0Z(fbUserSessionA082);
                    }
                }
                return;
            }
            C45201LWx c45201LWx = (C45201LWx) this;
            MXy mXy = (MXy) c45201LWx.A01.get();
            MTZ mtz = mXy.A01;
            if (mtz == null) {
                C18O.A0D().CqM(EnumC16870jG.FAIL_FUNCTIONAL, "ixt", "Failed to trigger enrollment experience from IXTBroadcaster due to missing information in IXTInMemoryStore");
                return;
            }
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            MSC msc = (MSC) c45201LWx.A00.get();
            String str3 = mtz.A02;
            String str4 = mtz.A03;
            String str5 = mtz.A01;
            MH9 mh9 = mtz.A00;
            C48023MsG c48023MsG = new C48023MsG(context, c45201LWx, mXy);
            int iOrdinal = mh9.ordinal();
            if (iOrdinal == 1) {
                abstractC46989MZk = (AbstractC46989MZk) msc.A00.get();
                nq9 = new Nq9(c48023MsG, msc);
            } else {
                if (iOrdinal != 0) {
                    return;
                }
                abstractC46989MZk = (AbstractC46989MZk) msc.A01.get();
                nq9 = new C49532Nq8(c48023MsG, msc);
            }
            C24750yX.A0G(str3, 0);
            C18Q.A0W(str4, str5, fbUserSessionA0N);
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0N;
            if (fbUserSessionImpl.A04 && !abstractC46989MZk.A04()) {
                nq9.C4R();
                return;
            }
            abstractC46989MZk.A00().A04 = AbstractC93754aD.A0y("enrollment_id", str5, C18N.A17("actor_id", fbUserSessionImpl.A02));
            abstractC46989MZk.A00().A02 = str3;
            abstractC46989MZk.A00().A03 = str4;
            abstractC46989MZk.A00().A01(EnumC46650MKc.FETCHING_START);
            abstractC46989MZk.A01().A04(new C188778v3(L9u.A00(abstractC46989MZk, nq9, 16), 0), abstractC46989MZk.A02(fbUserSessionA0N, str3, str4, str5), "FETCH_IXT_ENROLMENT_ACTION_FROM_GRAPHQL");
            return;
        }
        C45202LWy c45202LWy = (C45202LWy) this;
        int iA042 = AbstractC93754aD.A04(context, obj, 0);
        MXy mXy2 = ((C50227OHn) C273418w.A0D(c45202LWy.A06)).get();
        C24750yX.A0C(mXy2);
        MUI mui = mXy2.A02;
        EnumC46596MHe enumC46596MHe = ((C47719Mn4) C273418w.A0D(c45202LWy.A07)).A00.A00;
        if (enumC46596MHe == null) {
            c0nhA06 = C273418w.A06(c45202LWy.A05);
            enumC16870jG = EnumC16870jG.FAIL_FUNCTIONAL;
            str = "Current app has no QP Server Driven Prompt (IXT) support";
        } else {
            String str6 = mXy2.A04;
            if (str6 != null) {
                AbstractC10200Or.A09(context, AbstractC23600vQ.A00(String.valueOf(str6)));
                Object objA0D = C273418w.A0D(((Mp2) C273418w.A0D(c45202LWy.A00)).A00);
                C24750yX.A0G(objA0D, 1);
                OMN omn = OMN.A00;
                if (mui == null || (str2 = mui.A03) == null) {
                    return;
                }
                String str7 = enumC46596MHe.nuxId;
                C24750yX.A0G(str7, 1);
                C0Ma c0Ma = (C0Ma) omn.invoke(objA0D);
                if (C0JZ.A00(c0Ma)) {
                    c0Ma.A0B("promotion_id", C18O.A0c(str2));
                    c0Ma.A0B("context_surface_id", C18O.A0c(str7));
                    c0Ma.Beo();
                    return;
                }
                return;
            }
            if (mui != null) {
                String strA0u = AbstractC93754aD.A0u(Locale.US, String.valueOf(mui.A00));
                FbUserSession fbUserSessionA083 = AbstractC93764aE.A08(context);
                Object objA06 = AbstractC29061Hl.A06(fbUserSessionA083, 131949);
                InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(1022, (String) null);
                String str8 = mui.A02;
                String str9 = mui.A04;
                String str10 = mui.A01;
                String str11 = mui.A03;
                String strA0d = AbstractC44813L6s.A0d(c45202LWy.A03);
                String strA03 = ((C30841Pv) C273418w.A0D(c45202LWy.A02)).A03(C1QL.A0v);
                C24750yX.A0G(str11, 5);
                NyO nyO = new NyO();
                nyO.A02 = str8;
                nyO.A06 = str9;
                nyO.A01 = str10;
                nyO.A05 = strA0u;
                nyO.A03 = str11;
                nyO.A00 = strA0d;
                nyO.A04 = strA03;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA0i = C18P.A0i();
                N1k n1kA00 = ((C118995iy) C273418w.A0D(c45202LWy.A01)).A00(fbUserSessionA083);
                if (n1kA00 != null) {
                    n1kA00.A01("TRIGGER", strA0i, AbstractC93754aD.A0y(Property.SYMBOL_Z_ORDER_SOURCE, "qp_ixt_broadcaster", C18N.A17("trigger_id", C23Z.A0A(1022))), null, Long.parseLong(enumC46596MHe.nuxId));
                }
                NyX nyX = new NyX(context, fbUserSessionA083, interstitialTrigger2, mXy2, c45202LWy, enumC46596MHe, strA0u, strA0i);
                C43081up c43081upA10 = AbstractC93754aD.A10();
                AbstractC42681u7.A02(null, null, new C55248Rdy(enumC46596MHe, interstitialTrigger2, c43081upA10, nyO, objA06, nyX, strA0i, (InterfaceC09350Kg) null, iA042), c43081upA10, 3);
                return;
            }
            c0nhA06 = C273418w.A06(c45202LWy.A05);
            enumC16870jG = EnumC16870jG.FAIL_FUNCTIONAL;
            str = "Failed to trigger enrollment experience from QPIXTBroadcaster due to missing QP information in IXTInMemoryStore";
        }
        c0nhA06.CqM(enumC16870jG, "ixt", str);
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA00 = C0D8.A00(1061341488);
        C24750yX.A0I(context, intent);
        if (((AnonymousClass114) this.A01.get()).A04(context, intent, this)) {
            A01(context, intent, this.A00.get());
            i = 1389481980;
        } else {
            i = -16735296;
        }
        C0D8.A01(i, iA00);
    }
}
