package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.2ea */
/* loaded from: classes2.dex */
public final class C55872ea {
    public C672332t A00;
    public C672332t A01;
    public C672332t A02;
    public final C0M4 A09 = new C271818c(16518);
    public final C0M4 A0I = new C271818c(65731);
    public final C0M4 A0H = new C271818c(65864);
    public final Set A0F = C272118f.A02(84);
    public final C0M4 A0B = new C271918d(16425);
    public final C0M4 A0G = new C271818c(66005);
    public final C0M4 A08 = new C271818c(67636);
    public C0Js A03 = RealtimeSinceBootClock.A00;
    public final HandlerC55882eb A04 = new Handler() { // from class: X.2eb
        public HandlerC55882eb() {
            Looper.getMainLooper();
        }
    };
    public final HandlerC55882eb A05 = new Handler() { // from class: X.2eb
        public HandlerC55882eb() {
            Looper.getMainLooper();
        }
    };
    public final C0M4 A0A = new C271818c(67292);
    public final C0M4 A06 = new C271818c(132559);
    public final C0M4 A07 = new C271818c(131160);
    public final C0M4 A0J = new C271818c(148386);
    public final C0M4 A0K = C273518x.A00(131091);
    public final Runnable A0C = new Runnable() { // from class: X.2ec
        public static final String __redex_internal_original_name = "AutomatedLoggingStateLogger$$ExternalSyntheticLambda2";

        public /* synthetic */ RunnableC55892ec() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            C55872ea.A06(this.A00, "timeout");
        }
    };
    public final Runnable A0D = new Runnable() { // from class: X.2ed
        public static final String __redex_internal_original_name = "AutomatedLoggingStateLogger$$ExternalSyntheticLambda3";

        public /* synthetic */ RunnableC55902ed() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.A00.A01 = null;
        }
    };
    public final Runnable A0E = new Runnable() { // from class: X.2ee
        public static final String __redex_internal_original_name = "AutomatedLoggingStateLogger$1";

        public RunnableC55912ee() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            C55872ea c55872ea = this.A00;
            if (c55872ea.A02 == null || c55872ea.A00 != null) {
                return;
            }
            C1BN.A0D(FbInjector.A00());
            C55872ea.A07(c55872ea, "timeout");
        }
    };

    public static String A00() {
        UUID uuidA00 = AbstractC066106z.A00();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuidA00.getMostSignificantBits());
        byteBufferWrap.putLong(uuidA00.getLeastSignificantBits());
        return AbstractC10760Rg.A0Z("MMtrcs", AbstractC29151Hw.A03.A03(byteBufferWrap.array()).replaceAll(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, ""));
    }

    private void A01() throws JSONException {
        String strA00;
        Long l;
        Long l2;
        C672332t c672332t = this.A02;
        if (c672332t != null) {
            C672332t c672332t2 = this.A00;
            if (c672332t2 == null || (l = c672332t2.A06) == null || (l2 = c672332t.A06) == null || !l.equals(l2) || (strA00 = c672332t2.A0D) == null) {
                strA00 = A00();
            }
            c672332t.A0D = strA00;
            C1BN.A0D(FbInjector.A00());
            A08(this.A02);
        }
    }

    private void A02() {
        boolean zA1V;
        C1PO c1po = (C1PO) this.A08.get();
        C1PN c1pn = (C1PN) this.A0G.get();
        if (c1pn.A03) {
            zA1V = c1pn.A02;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c1pn.A0A, 2342161471712081803L);
            c1pn.A02 = zA1V;
            c1pn.A03 = true;
        }
        if (zA1V) {
            c1po.A01(null, c1po.A00(C0RG.A00));
        }
    }

    @NeverInline
    public static void A03(C55872ea c55872ea) throws JSONException {
        C672332t c672332t = c55872ea.A00;
        if (c672332t != null) {
            c55872ea.A08(c672332t);
            ((C4C8) c55872ea.A0B.get()).Chn(new C3XN(c55872ea, c55872ea.A00));
            c55872ea.A02();
        }
        c55872ea.A01();
    }

    @NeverInline
    public static void A04(C55872ea c55872ea) {
        if (((C1SY) c55872ea.A0A.get()).A01) {
            c55872ea.A05.removeCallbacks(c55872ea.A0D);
        }
    }

    public static void A05(C55872ea c55872ea, C48442Bl c48442Bl) {
        C06E c06e;
        Long lValueOf;
        String str;
        if (C18N.A1X(C18N.A0N(c55872ea.A0K), 36325798302604044L)) {
            String str2 = c48442Bl.A05;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = c48442Bl.A03;
            String str4 = str3 != null ? str3 : "";
            C3L9 c3l9 = (C3L9) c55872ea.A0J.get();
            synchronized (c3l9.A07) {
                C0M4 c0m4 = c3l9.A00.A00;
                String strA06 = ((C1MV) c0m4.get()).A06();
                if (strA06 != null && strA06.length() != 0) {
                    String str5 = str2;
                    if (str2 != null && str2.length() != 0 && AbstractC18130li.A0V(str2, "Marketplace", true)) {
                        str5 = "marketplace";
                    }
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (str4.length() != 0 && AbstractC18130li.A0V(str4, "Marketplace", true)) {
                        str4 = "marketplace";
                    }
                    if (str2 != null && str2.length() == 0 && c3l9.A0A.size() == 0) {
                        str5 = LigerHttpResponseHandler.DEFAULT_REASON;
                    }
                    Set set = c3l9.A09;
                    if (set.contains(str5) && set.contains(str4)) {
                        long jA00 = C273418w.A00(c3l9.A01);
                        C677635p c677635pA00 = C3L9.A00(c3l9);
                        Long lValueOf2 = c677635pA00 != null ? Long.valueOf(jA00 - c677635pA00.A06) : null;
                        if (str5.equals(str4)) {
                            if (c677635pA00 == null || (str = c677635pA00.A08) == null) {
                                str = "";
                            }
                            str5 = "app_foreground";
                            if (str.equals("app_foreground")) {
                            }
                        }
                        if (!str5.equals(str4)) {
                            if (c677635pA00 == null || (c06e = c677635pA00.A0B) == null) {
                                c06e = new C06E();
                            }
                            C06E c06e2 = new C06E(c06e);
                            if (c06e2.size() >= 25) {
                                c06e2.removeFirst();
                            }
                            if (str5.length() > 0) {
                                c06e2.add(str5);
                            }
                            C48149Mui c48149Mui = (C48149Mui) C273418w.A0D(c3l9.A06);
                            String strA02 = ((C2TX) C273418w.A0D(c3l9.A02)).A02();
                            if (strA02.length() == 0) {
                                lValueOf = null;
                            } else {
                                Long l = (Long) c48149Mui.A03.A00(strA02);
                                lValueOf = Long.valueOf(l != null ? l.longValue() : c48149Mui.A00);
                            }
                            String strValueOf = String.valueOf(lValueOf);
                            C0M4 c0m42 = c3l9.A05.A00;
                            int size = ((C3IF) c0m42.get()).A02.size();
                            int size2 = ((C3IF) c0m42.get()).A03.size();
                            C3IF c3if = (C3IF) c0m42.get();
                            C24750yX.A0G(strValueOf, 0);
                            Set set2 = (Set) c3if.A00.get(strValueOf);
                            int size3 = set2 != null ? set2.size() : 0;
                            Set set3 = (Set) ((C3IF) c0m42.get()).A01.get(strValueOf);
                            int size4 = set3 != null ? set3.size() : 0;
                            Set set4 = (Set) ((C3IF) c0m42.get()).A01.get(strValueOf);
                            int size5 = set4 != null ? set4.size() : 0;
                            Integer numValueOf = Integer.valueOf(size5);
                            HashMap map = c3l9.A08;
                            String strA062 = ((C1MV) c0m4.get()).A06();
                            if (strA062 == null) {
                                strA062 = "";
                            }
                            map.put(AbstractC10760Rg.A0Z(str5, strA062), numValueOf);
                            String strA063 = ((C1MV) c0m4.get()).A06();
                            if (strA063 == null) {
                                strA063 = "";
                            }
                            Integer num = (Integer) map.get(AbstractC10760Rg.A0Z(str4, strA063));
                            int iIntValue = num != null ? num.intValue() : 1;
                            C06E c06e3 = c3l9.A0A;
                            int size6 = c06e3.size();
                            while (true) {
                                size6--;
                                if (-1 >= size6) {
                                    break;
                                } else {
                                    c06e3.get(size6);
                                }
                            }
                            C677635p c677635p = new C677635p();
                            c677635p.A06 = jA00;
                            c677635p.A0A = str5;
                            c677635p.A08 = str4;
                            c677635p.A0B = c06e2;
                            c677635p.A07 = lValueOf2;
                            c677635p.A00 = size;
                            c677635p.A01 = size2;
                            c677635p.A03 = size3;
                            c677635p.A04 = size4;
                            c677635p.A02 = size5;
                            c677635p.A09 = strValueOf;
                            c677635p.A05 = iIntValue;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c06e3.size() >= 25) {
                                c06e3.removeFirst();
                            }
                            c06e3.add(c677635p);
                            String strA064 = ((C1MV) c0m4.get()).A06();
                            if (strA064 != null && strA064.length() != 0) {
                                C0M4 c0m43 = c3l9.A03.A00;
                                C1NF c1nf = (C1NF) ((InterfaceC12540aG) c0m43.get());
                                C1OD c1od = C1OD.A02;
                                C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "fb_app_session_user_journey_logging");
                                if (c62112rgA00.isSampled()) {
                                    boolean zA1X = C18N.A1X((InterfaceC90164Io) C273418w.A0D(c3l9.A04), 36325798302866191L);
                                    C24750yX.A0C(C18O.A0e());
                                    int size7 = c06e3.size();
                                    while (true) {
                                        size7--;
                                        if (-1 >= size7) {
                                            break;
                                        } else {
                                            c06e3.get(size7);
                                        }
                                    }
                                    C66392zT c66392zT = null;
                                    C677635p c677635pA002 = C3L9.A00(c3l9);
                                    if (c677635pA002 != null) {
                                        C66392zT c66392zT2 = new C66392zT();
                                        c66392zT2.A07("from_surface_session_id", c677635pA002.A09);
                                        c66392zT2.A06("timestamp", Long.valueOf(c677635pA002.A06));
                                        c66392zT2.A07("from_surface", c677635pA002.A0A);
                                        c66392zT2.A07("to_surface", c677635pA002.A08);
                                        c66392zT2.A08("surface_history", AbstractC12100Xa.A0m(c677635pA002.A0B));
                                        c66392zT2.A06("app_session_ad_count", C18N.A0l(c677635pA002.A00));
                                        c66392zT2.A06("app_session_unit_count", C18N.A0l(c677635pA002.A01));
                                        c66392zT2.A06("from_surface_session_ad_count", C18N.A0l(c677635pA002.A03));
                                        c66392zT2.A06("from_surface_session_unit_count", C18N.A0l(c677635pA002.A04));
                                        c66392zT2.A03("from_surface_last_unit_was_ad", false);
                                        c66392zT2.A06("from_surface_last_unit_position", C18N.A0l(c677635pA002.A02));
                                        Long l2 = c677635pA002.A07;
                                        c66392zT2.A06("from_surface_duration_ms", l2 != null ? l2 : null);
                                        c66392zT = c66392zT2;
                                        c66392zT2.A06("to_surface_entry_position", C18N.A0l(c677635pA002.A05));
                                    }
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    if (c06e3.size() >= 3) {
                                        int size8 = c06e3.size();
                                        while (true) {
                                            size8--;
                                            if (-1 >= size8) {
                                                break;
                                            } else {
                                                c06e3.get(size8);
                                            }
                                        }
                                    }
                                    String strA065 = ((C1MV) c0m4.get()).A06();
                                    if (strA065 == null) {
                                        strA065 = "";
                                    }
                                    c62112rgA00.A7f(AnonymousClass000.A00(26), strA065);
                                    c62112rgA00.A7u("historical_story_points", arrayListA0t);
                                    c62112rgA00.A7h(null, "content_viewed_point");
                                    c62112rgA00.A7h(c66392zT, "navigation_point");
                                    c62112rgA00.A7f(Property.SYMBOL_PLACEMENT_POINT, "navigation");
                                    c62112rgA00.Beo();
                                    if (zA1X) {
                                        C1NF.A00((C1NF) ((InterfaceC12540aG) c0m43.get()), c1od, "sl_user_interaction_debug");
                                        int size9 = c06e3.size();
                                        while (true) {
                                            size9--;
                                            if (-1 >= size9) {
                                                break;
                                            } else {
                                                c06e3.get(size9);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void A06(C55872ea c55872ea, String str) throws JSONException {
        C672332t c672332t = c55872ea.A00;
        if (c672332t != null) {
            String strA00 = A00();
            c672332t = c55872ea.A00;
            c672332t.A0D = strA00;
        }
        if (c672332t != null) {
            c672332t.A0F = str;
            C1BN.A0D(FbInjector.A00());
            C672332t c672332t2 = c55872ea.A00;
            if (c672332t2 != null) {
                c55872ea.A08(c672332t2);
                ((C4C8) c55872ea.A0B.get()).Chn(new C3XN(c55872ea, c55872ea.A00));
                c55872ea.A02();
            }
        }
        if (str.equals("timeout")) {
            c55872ea.A01();
            c55872ea.A02 = null;
        }
        c55872ea.A00 = null;
    }

    public static void A07(C55872ea c55872ea, String str) throws JSONException {
        C672332t c672332t = c55872ea.A02;
        if (c672332t != null) {
            c672332t.A0D = A00();
            C672332t c672332t2 = c55872ea.A02;
            c672332t2.A0F = str;
            c55872ea.A08(c672332t2);
        }
        c55872ea.A02 = null;
    }

    private void A08(C672332t c672332t) throws JSONException {
        String strA01;
        String string;
        Integer numA00;
        AbstractC38141kx abstractC38141kx = c672332t.A00;
        if (abstractC38141kx != null) {
            C3LS c3ls = C3LS.A01;
            if (c3ls == null) {
                c3ls = new C3LS();
                C3LS.A01 = c3ls;
            }
            String strA012 = c3ls.A01(abstractC38141kx);
            if (strA012 != null && (numA00 = ((C48246Mxr) this.A06.get()).A00(strA012)) != null) {
                c672332t.A04 = Integer.valueOf(((int) (C18P.A0D(this.A07) / 1000)) - numA00.intValue());
            }
            C3LS c3ls2 = C3LS.A01;
            if (c3ls2 == null) {
                c3ls2 = new C3LS();
                C3LS.A01 = c3ls2;
            }
            boolean z = false;
            String strA013 = c3ls2.A01(abstractC38141kx.A0E(0));
            if (strA013 != null) {
                ((InterfaceC17960lN) this.A07.get()).now();
                try {
                    string = C18N.A18(strA013).getString("ei");
                } catch (JSONException unused) {
                }
                if (string == null) {
                    string = "";
                }
                C1PU c1pu = ((C1PO) this.A08.get()).A05;
                C24750yX.A0G(string, 0);
                C55782eR c55782eR = (C55782eR) c1pu.A00.get("DSPImpressionData");
                if (c55782eR != null && c55782eR.A01.get(string) != 0) {
                    z = true;
                }
                c672332t.A02 = Boolean.valueOf(z);
            }
        }
        c672332t.A0N = C18N.A1X(C1CO.A03(), 72343205068416718L);
        if (c672332t.A07 == null) {
            c672332t.A07 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (c672332t.A09 == null) {
            c672332t.A09 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) this.A09.get();
        boolean z2 = ((C59062lc) this.A0I.get()).A00;
        C24750yX.A0G(interfaceC12540aG, 1);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, (z2 || c672332t.A0Q) ? C1OD.A03 : C1OD.A04, AbstractC93724aA.A00(168));
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("module", c672332t.A0B);
            c62112rgA00.A7f("obj_type", c672332t.A0J);
            c62112rgA00.A7f("obj_id", c672332t.A0I);
            c62112rgA00.A7f("event_trace_id", c672332t.A0D);
            c62112rgA00.A7f("ads_navigation_url", c672332t.A0K);
            c62112rgA00.A7f("browser_metrics_join_key", c672332t.A0G);
            c62112rgA00.A5N("is_open_application", Boolean.valueOf(c672332t.A0P));
            c62112rgA00.A6X("log_context_hash", c672332t.A06);
            boolean z3 = c672332t.A0O;
            if (z3 && (c672332t.A0L == null || !z3)) {
                c62112rgA00.A5N("is_from_wrapper_handler", Boolean.valueOf(z3));
            }
            c62112rgA00.A5N("is_konmari_migration", c672332t.A03);
            c62112rgA00.A7f("use_shadow_click", c672332t.A0L);
            c62112rgA00.A7f("view_model_provider", c672332t.A0M);
            C3LS c3ls3 = C3LS.A01;
            if (c3ls3 == null) {
                c3ls3 = new C3LS();
                C3LS.A01 = c3ls3;
            }
            if (abstractC38141kx != null) {
                c62112rgA00.A7u("tracking", c3ls3.A02(abstractC38141kx));
            }
            AbstractC38141kx abstractC38141kx2 = c672332t.A01;
            if (abstractC38141kx2 != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                try {
                    if (abstractC38141kx2.A0U()) {
                        Iterator it = ((C77173i9) abstractC38141kx2).iterator();
                        while (it.hasNext()) {
                            HashMap mapA00 = C3LS.A00(c3ls3, (AbstractC38141kx) it.next());
                            if (mapA00 == null || mapA00.size() == 0) {
                                throw new JSONException("Unable to read JSON string");
                            }
                            arrayListA0t.add(mapA00);
                        }
                    } else {
                        arrayListA0t.add(C3LS.A00(c3ls3, abstractC38141kx2));
                    }
                } catch (Exception e) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl("Unable to read JSON", 817897272);
                    interfaceC09250JqACl.CxF(e);
                    interfaceC09250JqACl.report();
                }
                c62112rgA00.A7u("tracking_nodes", arrayListA0t);
            }
            String str = c672332t.A0H;
            if (str != null) {
                c62112rgA00.A7f("log_context_keys", str);
            }
            Integer num = c672332t.A04;
            if (num != null) {
                c62112rgA00.A6X("impression_to_click_delta", C18O.A0b(num));
            }
            Boolean bool = c672332t.A02;
            if (bool != null) {
                c62112rgA00.A5N("has_impression", bool);
            }
            String str2 = c672332t.A08;
            if (str2 != null) {
                c62112rgA00.A7f("callsite_infra_version", str2);
            }
            String str3 = c672332t.A07;
            if (str3 != null) {
                c62112rgA00.A7f("callsite_action_path", str3);
            }
            String str4 = c672332t.A09;
            if (str4 != null) {
                c62112rgA00.A7f("callsite_tracking_code_path", str4);
            }
            Integer num2 = c672332t.A05;
            if (num2 != null) {
                c62112rgA00.A6X("video_click_video_elapsed_time", C18O.A0b(num2));
            }
            if (c672332t.A0N && abstractC38141kx != null && (strA01 = c3ls3.A01(abstractC38141kx.A0E(0))) != null) {
                C47644Mln c47644Mln = (C47644Mln) C272118f.A01(67295);
                C1BN.A09();
                c47644Mln.A00.get(Integer.valueOf(strA01.hashCode()));
            }
            c62112rgA00.A7f("canonical_correlation_id", C3A7.A00);
            c62112rgA00.Beo();
        }
    }

    public static boolean A09(C55872ea c55872ea) throws JSONException {
        C672332t c672332t = c55872ea.A00;
        if (c672332t != null && !A0B(c672332t.A00)) {
            return true;
        }
        C672332t c672332t2 = c55872ea.A00;
        A06(c55872ea, c672332t2 == null ? "miss_tap_event" : A0B(c672332t2.A00) ? "mm_event_invalid" : "mm_event_set_but_incomplete");
        return false;
    }

    @NeverInline
    public static boolean A0A(C55872ea c55872ea) {
        C672332t c672332t = c55872ea.A01;
        if (c672332t != null && !A0B(c672332t.A00)) {
            return true;
        }
        c55872ea.A01 = null;
        return false;
    }

    public static boolean A0B(AbstractC38141kx abstractC38141kx) {
        if (abstractC38141kx != null) {
            return abstractC38141kx.A0I() == EnumC56012eo.STRING ? abstractC38141kx.A0a() : abstractC38141kx.A08() == 0;
        }
        return true;
    }

    public synchronized void A0C() {
        if (this.A00 != null) {
            if (A09(this)) {
                HandlerC55882eb handlerC55882eb = this.A04;
                handlerC55882eb.removeCallbacks(this.A0C);
                A04(this);
                handlerC55882eb.removeCallbacks(this.A0E);
                String strA00 = A00();
                this.A00.A0D = strA00;
                FbUserSession fbUserSessionA05 = C1BN.A05(FbInjector.A00());
                A03(this);
                C55942eh c55942eh = (C55942eh) this.A0H.get();
                String str = this.A00.A0K;
                synchronized (c55942eh) {
                    C24750yX.A0G(fbUserSessionA05, 0);
                    if (str != null && strA00 != null) {
                        if (c55942eh.A00 != null) {
                            c55942eh.A00 = null;
                        }
                        C3An c3An = new C3An();
                        c3An.A01 = str;
                        c3An.A00 = strA00;
                        c55942eh.A00 = c3An;
                        Handler handler = c55942eh.A02;
                        Runnable runnable = c55942eh.A04;
                        handler.removeCallbacks(runnable);
                        handler.postDelayed(runnable, 1000 * C18N.A0B(C1CO.A08(), 36595865847073643L));
                    }
                }
                C672332t c672332t = this.A00;
                InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) this.A09.get();
                boolean z = ((C59062lc) this.A0I.get()).A00;
                C18O.A1K(c672332t, 0, interfaceC12540aG);
                C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, (c672332t.A0Q || z) ? C1OD.A03 : C1OD.A04, "media_metrics_open_application");
                if (c62112rgA00.isSampled()) {
                    C3LS c3ls = C3LS.A01;
                    if (c3ls == null) {
                        c3ls = new C3LS();
                        C3LS.A01 = c3ls;
                    }
                    c62112rgA00.A7u("tracking", c3ls.A02(c672332t.A00));
                    c62112rgA00.A7f("dest_module_uri", c672332t.A0K);
                    c62112rgA00.A0D("batch_logged");
                    HashMap mapA0w = AnonymousClass001.A0w();
                    String str2 = c672332t.A0D;
                    if (str2 != null) {
                        mapA0w.put("event_trace_id", str2);
                    }
                    String str3 = c672332t.A0E;
                    if (str3 != null) {
                        mapA0w.put("graphql_comment_id", str3);
                    }
                    c62112rgA00.A6Z("last_event_context", mapA0w);
                    c62112rgA00.Beo();
                }
                final C672332t c672332t2 = this.A00;
                ((C4C8) this.A0B.get()).Chn(new Runnable() { // from class: X.3XO
                    public static final String __redex_internal_original_name = "AutomatedLoggingStateLogger$$ExternalSyntheticLambda4";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C55872ea c55872ea = this.A00;
                        C672332t c672332t3 = c672332t2;
                        Iterator it = c55872ea.A0F.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC76113eW) it.next()).CEN(c672332t3);
                        }
                    }
                });
                this.A00 = null;
                this.A01 = null;
                this.A02 = null;
            } else {
                A0A(this);
            }
        }
    }

    public synchronized void A0D(String str) {
        if (str != null) {
            C672332t c672332t = this.A02;
            if ((c672332t != null && c672332t.A0O) || ((c672332t = this.A00) != null && c672332t.A0O)) {
                c672332t.A0K = str;
            }
        }
    }
}
