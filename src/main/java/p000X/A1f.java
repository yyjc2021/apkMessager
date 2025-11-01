package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class A1f {
    public final C273418w A00 = C273518x.A00(65723);

    public static final void A00(C2R7 c2r7, A1f a1f) {
        if (c2r7.A08("pigeon_reserved_keyword_module") == null) {
            c2r7.A0E("pigeon_reserved_keyword_module", "webrtc");
        }
        C35291fi c35291fi = (C35291fi) C273418w.A0D(a1f.A00);
        if (C9Ac.A00 == null) {
            synchronized (C9Ac.class) {
                if (C9Ac.A00 == null) {
                    C9Ac.A00 = new C9Ac(c35291fi);
                }
            }
        }
        C9Ac.A00.A02(c2r7);
    }

    public final void A01(ImmutableList immutableList, Boolean bool, Boolean bool2, Double d, Double d2, Float f, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, int i2, long j) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(immutableList, 14);
        C2R7 c2r7 = new C2R7(C18M.A00(2088));
        c2r7.A0E("rtc_expression_action", str2);
        c2r7.A0E("local_call_id", str);
        c2r7.A0E("rtc_expression_type", str3);
        c2r7.A0D("rtc_expression_duration", j);
        c2r7.A0E("rtc_expression_name", str6);
        c2r7.A0E("rtc_expression_id", str5);
        c2r7.A0E("rtc_expression_intent", str4);
        c2r7.A0C("rtc_expression_participant_count", i);
        c2r7.A0A(num, "rtc_expression_battery_delta");
        c2r7.A0A(f, "rtc_expression_battery_temp_delta");
        c2r7.A0E("rtc_expression_battery_initial_charge_state", str7);
        c2r7.A0E("rtc_expression_battery_final_charge_state", str8);
        c2r7.A0A(d, "rtc_expression_cpu_total_load");
        c2r7.A0A(d2, "rtc_expression_child_cpu_total_load");
        String[] strArrA1b = C18N.A1b(immutableList, 0);
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        for (String str12 : strArrA1b) {
            c77173i9.A0i(str12);
        }
        c2r7.A09(c77173i9, "participant_ids_string");
        c2r7.A0E("rtc_expression_effect_initiator_id", str9);
        c2r7.A0C("rtc_expression_multipeer_effect_rate_limit_hit_times", i2);
        c2r7.A0E("effect_trigger", str10);
        c2r7.A0A(bool, "is_avatar_mode_activated");
        c2r7.A0E("effect_entry_point", str11);
        c2r7.A0A(bool2, "is_e2ee");
        A00(c2r7, this);
    }
}
