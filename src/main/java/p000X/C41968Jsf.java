package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jsf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41968Jsf {
    public SettableFuture A00;
    public final C41870Jqq A01;
    public final C40301J8w A02;
    public final Function0 A03;
    public final Function0 A04;
    public final Function1 A05;

    public C41968Jsf(C41870Jqq c41870Jqq, C40301J8w c40301J8w, Function0 function0, Function0 function02, Function1 function1) {
        C18O.A1N(c40301J8w, 1, c41870Jqq);
        this.A02 = c40301J8w;
        this.A03 = function0;
        this.A04 = function02;
        this.A05 = function1;
        this.A01 = c41870Jqq;
        this.A00 = C18N.A0f();
    }

    @NeverInline
    public static final Activity A00(Context context) {
        Activity activityA00 = AbstractC460220k.A00(context);
        if (activityA00 != null) {
            return activityA00;
        }
        throw AnonymousClass001.A0P("Unable to find activity in context");
    }

    public static final void A01(Context context, C41968Jsf c41968Jsf, List list) {
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num = C0RG.A0C;
        EnumC44982LFw enumC44982LFw = EnumC44982LFw.A05;
        LFq lFq = LFq.A04;
        LG4 lg4A03 = L7U.A03(mja, mj6, num);
        String str = c41968Jsf.A02.A00;
        C273418w c273418w = AbstractC48598NBo.A00;
        C49946O5f c49946O5fA0a = AbstractC36438HSt.A0a(lg4A03);
        C40228J5r c40228J5r = new C40228J5r();
        HashMap mapA0w = AnonymousClass001.A0w();
        c40228J5r.A05 = mapA0w;
        c40228J5r.A04 = AnonymousClass001.A0w();
        c40228J5r.A03 = AnonymousClass001.A0w();
        c40228J5r.A02 = AbstractC93734aB.A1D(0);
        c40228J5r.A01 = context;
        c40228J5r.A00 = 719983200;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC93734aB.A1U("feta_remove_profile_in_f2", mapA0w, true);
        if (list != null && !list.isEmpty()) {
            c40228J5r.A04.put("account_list", list);
        }
        c40228J5r.A04.put("remove_profile", new C36871Heg(new C43230KbH(HUP.A00(context, c41968Jsf, 31), c40228J5r, 3)));
        c40228J5r.A05.put("device_id", AbstractC33121bL.A09());
        C273418w.A0G(AbstractC48598NBo.A00);
        c40228J5r.A05.put("waterfall_id", C41599JkF.A00());
        c40228J5r.A05.put("calling_screen_id", str);
        HashMap mapA01 = C3K5.A01(c40228J5r.A05);
        Map map = c40228J5r.A04;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        int i = c40228J5r.A00;
        mapA0w2.putAll(c40228J5r.A03);
        L7Y.A00(c40228J5r.A01, c49946O5fA0a, null, null, null, "com.bloks.www.bloks.caa.login.feta_aymh_removal_screen", null, arrayListA0t, mapA0w2, map, mapA01, i, 32, false);
    }

    public static final void A02(String str, String str2, int i) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = JGR.A00();
        quickPerformanceLoggerA00.markerStart(2293785);
        quickPerformanceLoggerA00.markerAnnotate(2293785, "fallback_triggered", true);
        quickPerformanceLoggerA00.markerAnnotate(2293785, "is_native_screen", true);
        quickPerformanceLoggerA00.markerAnnotate(2293785, "login_flow", "caa");
        quickPerformanceLoggerA00.markerAnnotate(2293785, "login_type", "Password");
        quickPerformanceLoggerA00.markerAnnotate(2293785, "login_source", "Login");
        quickPerformanceLoggerA00.markerAnnotate(2293785, "credential_type", str);
        quickPerformanceLoggerA00.markerAnnotate(2293785, "login_request_try_num", i);
        quickPerformanceLoggerA00.markerAnnotate(2293785, "entry_point", str2);
    }

    public final void A03(Context context, JA9 ja9, Function0 function0, Function0 function02) {
        C24750yX.A0G(ja9, 1);
        C41870Jqq.A01("aymh_login_clicked");
        Activity activityA00 = A00(context);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("user_id", ja9.A02);
        jSONObjectA15.put("device_id", AbstractC33121bL.A09());
        jSONObjectA15.put("family_device_id", AbstractC33121bL.A0B(activityA00));
        C273418w.A0G(AbstractC48598NBo.A00);
        jSONObjectA15.put("waterfall_id", C41599JkF.A00());
        jSONObjectA15.put("machine_id", AbstractC33121bL.A0A());
        jSONObjectA15.put("login_source", "AccountsYouMayHave");
        jSONObjectA15.put("from_native_screen", true);
        jSONObjectA15.put("trigger_login_events", true);
        JSONArray jSONArray = new JSONArray();
        for (J9E j9e : ja9.A03) {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("credential_type", j9e.A00);
            jSONObjectA152.put("token", j9e.A01);
            jSONArray.put(jSONObjectA152);
        }
        jSONObjectA15.put("credentials", jSONArray);
        LD7 ld7A00 = AbstractC48598NBo.A00(activityA00);
        C24750yX.A0C(ld7A00);
        C46941MXf c46941MXfA00 = AbstractC47438Mi8.A00("com.bloks.www.bloks.caa.login.async.auth_login_request");
        String string = jSONObjectA15.toString();
        StringBuilder sb = new StringBuilder("{");
        if (string != null) {
            sb.append("\"");
            AnonymousClass001.A1F("client_input_params", "\":", string, sb);
        }
        sb.append("}");
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("params", sb.toString());
        c46941MXfA00.A03 = mapA0w;
        c46941MXfA00.A00 = new C42740KJn(this, function0, function02, 3);
        c46941MXfA00.A00(activityA00, ld7A00);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [boolean] */
    public final void A04(Context context, String str, String str2, Function0 function0, Function0 function02) {
        ?? A0Q = C24750yX.A0Q(0, context, str);
        this.A03.invoke();
        Activity activityA00 = A00(context);
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        BitSet bitSetA1D = AbstractC93734aB.A1D(A0Q == true ? 1 : 0);
        AbstractC36439HSu.A11(activityA00, mapA0w);
        mapA0w.put("layered_homepage_experiment_group", str2);
        mapA0w.put(C18M.A00(2059), "login_home_native_integration_point");
        bitSetA1D.set(0);
        Boolean boolValueOf = Boolean.valueOf((boolean) A0Q);
        mapA0w.put("should_expand_layered_bottom_sheet", boolValueOf);
        mapA0w.put("is_caa_perf_enabled", boolValueOf);
        mapA0w.put("nested_nta_variant", C18M.A00(388));
        C273418w.A0G(AbstractC48598NBo.A00);
        mapA0w.put("waterfall_id", C41599JkF.A00());
        mapA0w.put("calling_screen_id", this.A02.A00);
        mapA0w.put("entrypoint", str);
        LD7 ld7A00 = AbstractC48598NBo.A00(activityA00);
        C42740KJn c42740KJn = new C42740KJn(this, function0, function02, 5);
        if (bitSetA1D.nextClearBit(0) < A0Q) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        AbstractC165637oT.A0s(c42740KJn, "com.bloks.www.bloks.caa.reg.aymh_create_account_button.async", mapA0w, mapA0w2).A00(activityA00, ld7A00);
    }
}
