package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NP2 {
    public long A00;
    public long A01;
    public long A02;
    public Context A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public NH0 A0D;
    public HashMap A0E;
    public boolean A0F;
    public boolean A0G;

    public static final AbstractC62122ri A00(NP2 np2, String str) {
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C45071LNo.A00(ECH.A08(np2.A0B)), str);
        if (!abstractC62122riA0G.A0C()) {
            return null;
        }
        abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "quicksilver");
        Iterator itA10 = AnonymousClass001.A10(np2.A01(null));
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            abstractC62122riA0G.A09(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        return abstractC62122riA0G;
    }

    private final HashMap A01(Throwable th) {
        HashMap mapA0w = AnonymousClass001.A0w();
        NH0 nh0 = this.A0D;
        N36 n36 = nh0.A0B;
        if (n36 != null) {
            mapA0w.put("current_round_context", String.valueOf(n36.A00()));
            if (A05(this)) {
                N36 n362 = nh0.A0B;
                mapA0w.put("current_round_context_id", n362 != null ? n362.A00 : null);
            }
        }
        C48215Mw4 c48215Mw4 = nh0.A09;
        if (c48215Mw4 != null) {
            mapA0w.put("game_id", c48215Mw4.A0f);
        }
        C46852MSw c46852MSw = nh0.A06;
        if (c46852MSw != null) {
            String str = c46852MSw.A02;
            if (str != null) {
                mapA0w.put("referral", String.valueOf(str));
            }
            if (A05(this)) {
                N36 n363 = c46852MSw.A00;
                mapA0w.put("referral_context_id", n363 != null ? n363.A00 : null);
            }
            N36 n364 = c46852MSw.A00;
            mapA0w.put("referral_context", String.valueOf(n364 != null ? n364.A00() : null));
        }
        if (th != null) {
            mapA0w.put("exception_message", th.getMessage());
            String stackTraceString = Log.getStackTraceString(th);
            C24750yX.A0C(stackTraceString);
            mapA0w.put("exception_trace", stackTraceString);
        }
        mapA0w.put("game_session_id", nh0.A0K);
        mapA0w.put("game_play_id", nh0.A0I);
        return mapA0w;
    }

    public static final void A02(EnumC46668MKu enumC46668MKu, NP2 np2, HashMap map) {
        String strValueOf = String.valueOf(np2.A01);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(np2.A06), C18M.A00(1423));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC46668MKu, "action");
            if (np2.A02 > 0 && !np2.A0F) {
                long jA01 = C273418w.A01(np2.A08);
                np2.A00 += jA01 - np2.A02;
                np2.A02 = jA01;
            }
            map.put("play_duration", String.valueOf(np2.A00 / 1000.0f));
            c62112rgA0A.A6Z("action_payload", map);
            C273418w.A0G(np2.A07);
            C1BN.A0G(AbstractC272018e.A05(65552));
            boolean zA1X = C18N.A1X(C1CO.A08(), 36320880565044159L);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (!zA1X) {
                Iterator itA10 = AnonymousClass001.A10(np2.A0E);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    arrayListA0t.add(AbstractC10760Rg.A0k(AnonymousClass001.A0j(entryA13), ": ", AnonymousClass001.A0i(entryA13)));
                }
            }
            c62112rgA0A.A7u("funnel_tags", arrayListA0t);
            C273418w.A0G(np2.A07);
            c62112rgA0A.A6Z("funnel_payload", C18N.A1X(ECJ.A0S(), 36320880565044159L) ? np2.A0E : AnonymousClass001.A0w());
            c62112rgA0A.A7f("session_key", strValueOf);
            C48215Mw4 c48215Mw4 = np2.A0D.A09;
            boolean z = false;
            if (c48215Mw4 != null && (c48215Mw4.A0A == EnumC46636MIs.HORIZON || AbstractC93754aD.A0q(C273418w.A0B(((C48645NEf) C273418w.A0D(np2.A0C)).A00), C48645NEf.A01).equals(EnumC46568MFv.A03.toString()))) {
                z = true;
            }
            c62112rgA0A.A5N("using_horizon_profile", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
    }

    public static final void A03(NP2 np2, N3O n3o, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        np2.A0I("responseCode", n3o.A00());
        np2.A0I("is_game_supported", z2 ? "true" : "false");
        np2.A0I("is_on_iorg_carrier", z3 ? "true" : "false");
        np2.A0I("use_separate_proc", z4 ? "true" : "false");
        np2.A0I("should_diode", z5 ? "true" : "false");
        np2.A0C(z ? EnumC46668MKu.A0H : EnumC46668MKu.A0G, null);
    }

    public static void A04(NP2 np2, String str, Throwable th) {
        np2.A0L("json_exception", str, th);
    }

    public static final boolean A05(NP2 np2) {
        N36 n36 = np2.A0D.A0B;
        return n36 == null || MJ1.THREAD != n36.A00();
    }

    public final synchronized long A06() {
        return this.A01;
    }

    public final void A07() {
        String str;
        C48215Mw4 c48215Mw4 = this.A0D.A09;
        if (c48215Mw4 == null || (str = c48215Mw4.A0f) == null || str.length() == 0) {
            return;
        }
        AbstractC20710qO abstractC20710qO = C20800qY.A00;
        ReportFieldString reportFieldString = AbstractC19630oQ.A6F;
        String strValueOf = String.valueOf(this.A01);
        EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
        abstractC20710qO.A02(reportFieldString, enumC20320pd, strValueOf);
        C20800qY.A00.A02(AbstractC19630oQ.A6E, enumC20320pd, str);
    }

    public final void A08() {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (A05(this)) {
            N36 n36 = this.A0D.A0B;
            mapA0w.put("context_id", n36 != null ? n36.A00 : null);
        }
        N36 n362 = this.A0D.A0B;
        mapA0w.put("context", String.valueOf(n362 != null ? n362.A00() : null));
        A0C(EnumC46668MKu.A0N, mapA0w);
    }

    public final void A09() {
        if (this.A01 != 0) {
            AbstractC20710qO abstractC20710qO = C20800qY.A00;
            ReportFieldString reportFieldString = AbstractC19630oQ.A6E;
            EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
            abstractC20710qO.A01(reportFieldString, enumC20320pd);
            C20800qY.A00.A01(AbstractC19630oQ.A6F, enumC20320pd);
            A02(EnumC46668MKu.A0Z, this, AnonymousClass001.A0w());
            synchronized (this) {
                this.A01 = 0L;
            }
            this.A0E.clear();
        }
    }

    public void A0A(EnumC46668MKu enumC46668MKu) {
        C24750yX.A0G(enumC46668MKu, 0);
        A0C(enumC46668MKu, null);
    }

    public final void A0B(EnumC46668MKu enumC46668MKu, Integer num, String str) {
        String str2;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("dialog_instance_id", str);
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str2 = "second_play_upsell";
                    break;
                case 2:
                    str2 = "entry_point_upsell";
                    break;
                case 3:
                    str2 = "cloud_games_low_bandwidth_dialog";
                    break;
                default:
                    str2 = "api";
                    break;
            }
        } else {
            str2 = null;
        }
        mapA0w.put("dialog_entry_point", str2);
        mapA0w.put("dialog_experience", AbstractC76793hO.A00(397));
        A0C(enumC46668MKu, mapA0w);
    }

    public final void A0C(EnumC46668MKu enumC46668MKu, HashMap map) {
        if (this.A01 == 0) {
            A0J("initialization_error", "Funnel isn't initialized yet, please verify initializeFunnelLogging is calledlogging funnel event");
            return;
        }
        NH0 nh0 = this.A0D;
        N36 n36 = nh0.A0B;
        String str = nh0.A0I;
        if (map == null) {
            map = AnonymousClass001.A0w();
        }
        map.put("context", String.valueOf(n36 != null ? n36.A00() : null));
        if (A05(this)) {
            map.put("context_id", n36 != null ? n36.A00 : null);
        }
        map.put("context_token_id", nh0.A0G);
        if (str != null && str.length() != 0) {
            map.put("game_play_id", str);
        }
        A02(enumC46668MKu, this, map);
    }

    public final void A0D(FbUserSession fbUserSession, QuicksilverIntentExtras quicksilverIntentExtras, String str, String str2, String str3) throws PackageManager.NameNotFoundException {
        String str4;
        C24750yX.A0G(fbUserSession, 0);
        synchronized (this) {
            this.A01 = new Random().nextLong();
            C49151Nhb c49151Nhb = (C49151Nhb) C273418w.A0D(this.A0A);
            String strValueOf = String.valueOf(this.A01);
            if (strValueOf != null && strValueOf.length() > 0) {
                c49151Nhb.A05 = strValueOf;
            }
        }
        String strValueOf2 = String.valueOf(this.A01);
        this.A02 = C273418w.A01(this.A08);
        this.A00 = 0L;
        String str5 = quicksilverIntentExtras.A0A;
        String str6 = quicksilverIntentExtras.A07;
        String str7 = quicksilverIntentExtras.A03;
        String str8 = quicksilverIntentExtras.A0H;
        String str9 = quicksilverIntentExtras.A0E;
        C46852MSw c46852MSw = this.A0D.A06;
        if (c46852MSw == null) {
            throw AnonymousClass001.A0O();
        }
        A0I("qpl_instance_id", strValueOf2);
        A0I(AbstractC76793hO.A00(23), ((C55592e6) AbstractC29061Hl.A04(this.A03, fbUserSession, 65831)).A0A());
        if (str != null) {
            A0I("app", str);
        } else if (str2 != null) {
            A0I("link", str2);
        }
        if (str3 != null) {
            A0I("coplay_session_id", str3);
        }
        if (str5 != null) {
            A0I(AbstractC76793hO.A00(27), str5);
        }
        if (str6 != null) {
            A0I(AbstractC76793hO.A00(437), str6);
        }
        if (str7 != null) {
            A0I(AbstractC76793hO.A00(402), str7);
        }
        if (str8 != null) {
            A0I("gd_impression_id", str8);
        }
        if (str9 != null) {
            A0I("entrypoint_video_id", str9);
        }
        A0I(Property.SYMBOL_Z_ORDER_SOURCE, c46852MSw.A02);
        N36 n36 = c46852MSw.A00;
        A0I("context", String.valueOf(n36 != null ? n36.A00() : null));
        if (n36 != null && (str4 = n36.A00) != null && str4.length() != 0) {
            String strReplace = str4.replace(':', '_');
            C24750yX.A0C(strReplace);
            if (A05(this)) {
                A0I("context_id", strReplace);
            }
            A0I("original_context_id", strReplace);
        }
        String str10 = c46852MSw.A01;
        if (str10 != null && str10.length() != 0) {
            A0I("invitation_id", str10);
        }
        PackageInfo packageInfoA02 = ((AbstractC18840mw) C273418w.A0D(this.A04)).A02(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0);
        A0I(AbstractC93724aA.A00(1178), packageInfoA02 != null ? String.valueOf(packageInfoA02.versionCode) : "google_play_services_does_not_exist");
        A02(EnumC46668MKu.A0a, this, AnonymousClass001.A0w());
        A0A(EnumC46668MKu.A0g);
        this.A0G = false;
        PackageInfo packageInfoA01 = ((AbstractC18840mw) C273418w.A0D(this.A04)).A01("com.facebook.orca", 0);
        if (packageInfoA01 != null) {
            A0I("app_version", packageInfoA01.versionName);
        }
        A0I("tab_redirection", quicksilverIntentExtras.A0R ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        String str11 = quicksilverIntentExtras.A0J;
        if (str11 != null) {
            A0I("instant_tournament_sticker_id", str11);
        }
    }

    public final void A0E(N3O n3o, String str) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("responseCode", n3o.A00());
        if (str != null) {
            mapA0w.put("game_link", str);
            A0I("app", n3o.A08);
        }
        A0C(EnumC46668MKu.A0K, mapA0w);
        C48215Mw4 c48215Mw4 = n3o.A01;
        A0I("is_iap_enabled", String.valueOf(c48215Mw4 != null ? c48215Mw4.A0w : false));
        if (c48215Mw4 != null) {
            EnumC25981CMb enumC25981CMb = c48215Mw4.A09;
            A0I("orientation", enumC25981CMb != null ? enumC25981CMb.name() : null);
        }
    }

    public final void A0F(MI4 mi4) {
        C24750yX.A0G(mi4, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        if (A05(this)) {
            N36 n36 = this.A0D.A0B;
            mapA0w.put("context_id", n36 != null ? n36.A00 : null);
        }
        NH0 nh0 = this.A0D;
        N36 n362 = nh0.A0B;
        mapA0w.put("context", String.valueOf(n362 != null ? n362.A00() : null));
        AbstractC44810L6p.A1M("index", mapA0w, 0);
        mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, mi4.loggingTag);
        mapA0w.put("context_token_id", nh0.A0G);
        A0C(EnumC46668MKu.A0D, mapA0w);
    }

    public final void A0G(ImmutableList immutableList) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("permissions", new JSONArray((Collection) immutableList).toString());
        A0C(EnumC46668MKu.A0b, mapA0w);
    }

    public final void A0H(String str, int i, String str2) {
        AbstractC93754aD.A14(this.A03);
        AbstractC62122ri abstractC62122riA00 = A00(this, "quicksilver_web_client_error");
        if (abstractC62122riA00 != null) {
            abstractC62122riA00.A09("web_client_failing_url", str);
            abstractC62122riA00.A07("web_client_error_code", i);
            abstractC62122riA00.A09("web_client_error_description", str2);
            abstractC62122riA00.A03();
        }
    }

    public void A0I(String str, String str2) {
        if (str != null) {
            if (str2 == null) {
                str2 = StrictModeDI.empty;
            }
            this.A0E.put(str, str2);
        }
    }

    public void A0J(String str, String str2) {
        C24750yX.A0I(str, str2);
        A0L(str, str2, null);
    }

    public final void A0K(String str, String str2) {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (str != null && str.length() != 0) {
            mapA0w.put("game_id", str);
        }
        if (str2 != null && str2.length() != 0) {
            mapA0w.put("game_link", str2);
        }
        A0C(EnumC46668MKu.A0J, mapA0w);
    }

    public void A0L(String str, String str2, Throwable th) {
        C24750yX.A0G(str2, 1);
        ((C40864JVq) C273418w.A0D(this.A09)).A00(str, str2, th);
        C0NH c0nhA06 = C273418w.A06(this.A05);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            Iterator itA10 = AnonymousClass001.A10(A01(th));
            while (itA10.hasNext()) {
                AbstractC44813L6s.A1C(itA10, jSONObjectA15);
            }
            jSONObjectA15.put("soft_error_message", str2);
        } catch (JSONException e) {
            C18960nH.A0J("QuicksilverLogger", "Exception while getting soft error", e);
        }
        AbstractC44814L6t.A1C(c0nhA06, C09D.A01(AbstractC10760Rg.A0Z("quicksilver_", str), jSONObjectA15.toString()), th);
    }

    @NeverInline
    public final void A0M(boolean z) {
        A0I("is_arcade", z ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        A0A(EnumC46668MKu.A0A);
    }
}
