package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.DAx */
/* loaded from: classes6.dex */
public final class C27862DAx {
    public FbUserSession A00;
    public C0K4 A01;

    public static long A00(Object obj, String str) {
        C24750yX.A0G(obj, 4);
        return A02(str);
    }

    public static final long A01(String str) {
        Long lA0g;
        if (str == null || (lA0g = AbstractC18180ln.A0g(str)) == null) {
            return 0L;
        }
        return lA0g.longValue();
    }

    public static final long A02(String str) {
        Long lA0g;
        if (str == null || (lA0g = AbstractC18180ln.A0g(str)) == null) {
            return 0L;
        }
        return lA0g.longValue();
    }

    public static final C2ON A03(String str) {
        if (str == null) {
            return null;
        }
        C2ON[] c2onArrValues = C2ON.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (C2ON c2on : c2onArrValues) {
            if (AbstractC22354AkF.A1a(str, C24750yX.A04(c2on.toString()))) {
                arrayListA0t.add(c2on);
            }
        }
        return (C2ON) AbstractC12100Xa.A0W(arrayListA0t);
    }

    public static final String A04(boolean z, boolean z2, boolean z3) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(z ? z2 ? "video" : "voice" : "text");
        if (z3) {
            arrayListA0t.add("segmented");
        }
        return C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t, null);
    }

    public static final void A05(C2ON c2on, C27862DAx c27862DAx, Long l, Long l2, String str, String str2, String str3, String str4, Map map, int i) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1355)), 65);
        if (C0JZ.A00(c56332fO)) {
            AbstractC22352AkD.A1B(c56332fO, str);
            c56332fO.A0C("immersive_mode", (String) c27862DAx.A01.getValue());
            c56332fO.A0B("persona_id", l);
            c56332fO.A0B("activity_id", l2);
            c56332fO.A0C(AnonymousClass000.A00(MinidumpReader.MODULE_FULL_SIZE), str2);
            c56332fO.A0C("session_id", str3);
            c56332fO.A0C("trace_policy", null);
            c56332fO.A08(c2on, "entrypoint");
            c56332fO.A0C("session_id", str3);
            AbstractC22363AkO.A19(c56332fO, "screentype", i);
            c56332fO.A0G(C05A.A05(map, C05A.A08(str4 != null ? C18N.A13(C18N.A17("bot_capability", str4)) : C18170lm.A00)));
            c56332fO.Beo();
        }
    }

    public static final void A06(C2ON c2on, C27862DAx c27862DAx, Long l, String str, String str2, String str3, Map map) {
        A05(c2on, c27862DAx, l, null, str, null, str2, str3, map, 0);
    }

    public final void A07(C2ON c2on, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3) {
        A06(c2on, this, null, "preview_screen_ai_swiped", str5, A04(z, z2, z3), C05A.A0D(C18N.A17("source_agent_index", num != null ? num.toString() : null), C18N.A17("destination_agent_index", num2 != null ? num2.toString() : null), C18N.A17("source_persona_id", str), C18N.A17("destination_persona_id", str2), C18N.A17("source_activity_id", str3), C18N.A17("destination_activity_id", str4), C18N.A17("x_offset", num3 != null ? num3.toString() : null), C18N.A17("y_offset", num4 != null ? num4.toString() : null)));
    }

    public final void A08(C2ON c2on, Integer num, String str, String str2, String str3, String str4, boolean z) {
        String str5 = str3;
        C24750yX.A0G(num, 5);
        long jA02 = A02(str);
        long jA01 = A01(str2);
        if (str2 == null) {
            str5 = null;
        }
        A05(c2on, this, Long.valueOf(jA02), Long.valueOf(jA01), "header_speaker_button_rendered", str5, str4, A04(true, false, false), AbstractC93754aD.A0y("state", AbstractC27678Czn.A00(num), AbstractC22357AkI.A14("mute_state", z)), 0);
    }

    public final void A09(C2ON c2on, Integer num, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3) {
        String str5 = str3;
        long jA00 = A00(num, str);
        long jA01 = A01(str2);
        if (str2 == null) {
            str5 = null;
        }
        A05(c2on, this, Long.valueOf(jA00), Long.valueOf(jA01), "header_more_menu_sheet_report_ai_clicked", str5, str4, A04(z, z2, z3), AbstractC27678Czn.A01(num), 0);
    }

    public final void A0A(C2ON c2on, Integer num, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3) {
        String str5 = str3;
        long jA02 = A02(str);
        long jA01 = A01(str2);
        if (str2 == null) {
            str5 = null;
        }
        A05(c2on, this, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_send_clicked", str5, str4, A04(z, z2, z3), C18O.A0x("agent_index", AbstractC93754aD.A0s(num)), 0);
    }

    public final void A0B(C2ON c2on, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        long jA02 = A02(str);
        long jA01 = A01(str2);
        A05(c2on, this, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_voice_button_clicked", null, str3, A04(true, z, z2), C18O.A0x("agent_index", AbstractC93754aD.A0s(num)), 0);
    }

    public final void A0C(C2ON c2on, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        String str5 = str3;
        long jA02 = A02(str);
        long jA01 = A01(str2);
        if (str2 == null) {
            str5 = null;
        }
        A05(c2on, this, Long.valueOf(jA02), Long.valueOf(jA01), "voice_screen_back_button_clicked", str5, str4, A04(true, z, z2), C05A.A0E(), 0);
    }
}
