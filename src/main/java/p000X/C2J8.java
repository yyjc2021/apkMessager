package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.2J8 */
/* loaded from: classes2.dex */
public final class C2J8 {
    public static final C2J9 A02 = new C2J9();
    public final C273418w A01 = C273518x.A00(16518);
    public final C2JA A00 = (C2JA) C272118f.A01(68515);

    public static final InterfaceC12540aG A00(C2J8 c2j8) {
        return (InterfaceC12540aG) c2j8.A01.A00.get();
    }

    public static final C23262Azu A01(Boolean bool, Integer num, String str, String str2) {
        C23262Azu c23262Azu = new C23262Azu();
        c23262Azu.A06("entity_index", num != null ? C18O.A0b(num) : null);
        c23262Azu.A07("entity_name", str);
        c23262Azu.A03("is_menu_send", bool);
        c23262Azu.A07("contextual_menu_option", str2);
        return c23262Azu;
    }

    public static Boolean A02(ThreadKey threadKey) {
        if (threadKey != null) {
            return Boolean.valueOf(threadKey.A15());
        }
        return null;
    }

    public static String A03(C2J8 c2j8, String str) {
        if (str != null) {
            return str;
        }
        String string = c2j8.A00.A01.toString();
        C24750yX.A0C(string);
        return string;
    }

    public static final void A04(C2ON c2on, CNW cnw, EnumC77263iL enumC77263iL, C23261Azt c23261Azt, C23262Azu c23262Azu, C2J8 c2j8, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3) {
        if (c23261Azt != null) {
            Map map = c23261Azt.A00;
            map.get("enable_backgrounding");
            map.get("local_call_id");
            map.get("selected_voice");
            map.get("has_mic_permission");
            map.get("is_default_voice");
        }
        C62112rg c62112rgA00 = C1NF.A00((C1NF) A00(c2j8), C1OD.A02, "messaging_ai_agent_interactions");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A69("action_type", Integer.valueOf(i));
            c62112rgA00.A69("view_name", Integer.valueOf(i2));
            c62112rgA00.A7f("selected_item", str);
            c62112rgA00.A7f("agent_id", str2);
            c62112rgA00.A7f("content_id", str3);
            c62112rgA00.A7f("agent_personality", null);
            c62112rgA00.A7f("open_thread_id", str4);
            c62112rgA00.A5q(enumC77263iL, "thread_type");
            c62112rgA00.A7f("thread_session_id", str7);
            c62112rgA00.A5N("is_e2ee", bool);
            c62112rgA00.A5q(c2on, "entry_point");
            if (i3 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA00, "screen_type", i3);
            } else {
                c62112rgA00.A7f("screen_type", null);
            }
            c62112rgA00.A7f("bot_response_id", str5);
            c62112rgA00.A5q(cnw, "response_type");
            c62112rgA00.A7f("creation_session_id", str6);
            c62112rgA00.A7h(null, "tab_card_info");
            c62112rgA00.A7h(c23262Azu, "entity_info");
            c62112rgA00.A7h(c23261Azt, "ai_voice");
            c62112rgA00.Beo();
        }
    }

    public static final void A05(C2ON c2on, EnumC77263iL enumC77263iL, C23261Azt c23261Azt, C2J8 c2j8, Boolean bool, String str, String str2, String str3, int i, int i2, int i3) {
        A04(c2on, null, enumC77263iL, c23261Azt, null, c2j8, bool, str, null, null, str2, null, null, str3, i, i2, i3);
    }

    public static final void A06(C2ON c2on, EnumC77263iL enumC77263iL, C23261Azt c23261Azt, C2J8 c2j8, String str, String str2, String str3, String str4, int i, int i2) {
        A04(c2on, null, enumC77263iL, c23261Azt, null, c2j8, null, str, str2, null, str3, null, null, str4, i, i2, Integer.MIN_VALUE);
    }

    public static final void A07(C2ON c2on, EnumC77263iL enumC77263iL, C2J8 c2j8, Boolean bool, String str) {
        A04(c2on, null, enumC77263iL, null, null, c2j8, bool, str, null, null, null, null, null, null, 0, 8, Integer.MIN_VALUE);
    }

    public static final void A08(C2ON c2on, EnumC77263iL enumC77263iL, C2J8 c2j8, Boolean bool, String str, int i) {
        A04(c2on, null, enumC77263iL, null, null, c2j8, bool, str, null, null, null, null, null, null, 0, i, Integer.MIN_VALUE);
    }

    public static final void A09(C2ON c2on, EnumC77263iL enumC77263iL, C2J8 c2j8, Boolean bool, String str, int i) {
        A04(c2on, null, enumC77263iL, null, null, c2j8, bool, str, null, null, null, null, null, null, i, 8, Integer.MIN_VALUE);
    }

    public static final void A0A(C2ON c2on, EnumC77263iL enumC77263iL, C2J8 c2j8, Boolean bool, String str, int i, int i2) {
        A04(c2on, null, enumC77263iL, null, null, c2j8, bool, str, null, null, null, null, null, null, i, i2, Integer.MIN_VALUE);
    }

    public static final void A0B(C2ON c2on, EnumC77263iL enumC77263iL, C2J8 c2j8, Boolean bool, String str, String str2, int i, int i2) {
        A04(c2on, null, enumC77263iL, null, null, c2j8, bool, str, null, null, str2, null, null, null, i, i2, Integer.MIN_VALUE);
    }

    public static final void A0C(C2ON c2on, EnumC77263iL enumC77263iL, C2J8 c2j8, String str, int i, int i2) {
        A04(c2on, null, enumC77263iL, null, null, c2j8, null, str, null, null, null, null, null, null, i, i2, Integer.MIN_VALUE);
    }

    public static final void A0D(C2ON c2on, C23261Azt c23261Azt, C2J8 c2j8, String str, String str2, String str3, int i, int i2) {
        A04(c2on, null, EnumC77263iL.A01, c23261Azt, null, c2j8, Boolean.FALSE, str, null, null, str2, null, null, str3, 0, i, i2);
    }

    public static final void A0E(C2ON c2on, ThreadKey threadKey, C2J8 c2j8, String str, String str2, String str3, int i, int i2) {
        C6SQ c6sq = (C6SQ) C272118f.A01(68533);
        if (str2 == null) {
            str2 = C24750yX.A03(c6sq.A00);
        }
        C62112rg c62112rgA0A = C18O.A0A(A00(c2j8), "messaging_ai_agent_bot_response");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "action_type", i);
            C62112rg.A07(c62112rgA0A, "view_name", i2);
            c62112rgA0A.A7f("agent_id", null);
            c62112rgA0A.A5q(C2J9.A00(threadKey), "thread_type");
            boolean z = false;
            if (threadKey != null && threadKey.A15()) {
                z = true;
            }
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(z));
            c62112rgA0A.A5q(c2on, "entry_point");
            c62112rgA0A.A7f("error_message", str);
            c62112rgA0A.A7f("thread_session_id", str3);
            c62112rgA0A.A7f("creation_session_id", str2);
            c62112rgA0A.Beo();
        }
    }

    public static final void A0F(C2ON c2on, C2J8 c2j8, int i) {
        A04(c2on, null, null, null, null, c2j8, null, null, null, null, null, null, null, null, 1, i, Integer.MIN_VALUE);
    }

    public static final void A0G(C2ON c2on, C2J8 c2j8, String str) {
        A04(c2on, null, null, null, null, c2j8, null, str, null, null, null, null, null, null, 0, 11, Integer.MIN_VALUE);
    }

    public static final void A0H(C2ON c2on, C2J8 c2j8, String str) {
        A04(c2on, null, null, null, null, c2j8, null, str, null, null, null, null, null, null, 0, 38, Integer.MIN_VALUE);
    }

    public static final void A0I(CNW cnw, ThreadKey threadKey, C2J8 c2j8, String str, String str2, int i, int i2) {
        A04(null, cnw, C2J9.A00(threadKey), null, null, c2j8, null, str, String.valueOf(threadKey.A0x()), null, null, str2, null, null, i, i2, Integer.MIN_VALUE);
    }

    public static final void A0J(EnumC77263iL enumC77263iL, C2J8 c2j8, Boolean bool, String str) {
        A04(C2ON.A0s, null, enumC77263iL, null, null, c2j8, bool, str, null, null, null, null, null, null, 1, 8, Integer.MIN_VALUE);
    }

    public static final void A0K(EnumC77263iL enumC77263iL, C2J8 c2j8, Boolean bool, String str) {
        A04(C2ON.A0s, null, enumC77263iL, null, null, c2j8, bool, str, null, null, null, null, null, null, 0, 8, Integer.MIN_VALUE);
    }

    public static final void A0L(ThreadKey threadKey, C2J8 c2j8, String str, int i) {
        A0B(null, C2J9.A00(threadKey), c2j8, threadKey != null ? Boolean.valueOf(threadKey.A15()) : null, str, threadKey != null ? C18O.A0g(threadKey) : null, i, 25);
    }

    public static final void A0M(C2J8 c2j8, int i) {
        A04(null, null, null, null, null, c2j8, null, null, null, null, null, null, null, null, 1, i, Integer.MIN_VALUE);
    }

    public static final void A0N(C2J8 c2j8, String str, int i) {
        A04(null, null, null, null, null, c2j8, null, str, null, null, null, null, null, null, 0, i, Integer.MIN_VALUE);
    }

    public final void A0O(C2ON c2on, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A0G(c2on, this, "cancel");
    }

    public final void A0P(C2ON c2on, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A0G(c2on, this, AbstractC22351AkC.A00(161));
    }

    public final void A0Q(C2ON c2on, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A0G(c2on, this, "ok");
    }

    public final void A0R(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, int i) {
        C24750yX.A0G(fbUserSession, 0);
        A04(c2on, null, EnumC77263iL.A01, null, null, this, false, null, null, null, threadKey != null ? C18O.A0g(threadKey) : null, null, str, A03(this, str2), 1, 63, i);
    }

    public final void A0S(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, int i, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        String str3 = z ? "unmute_output_icon" : "mute_output_icon";
        String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
        String strA03 = A03(this, str);
        C23261Azt c23261Azt = new C23261Azt();
        c23261Azt.A07("local_call_id", str2);
        A0D(c2on, c23261Azt, this, str3, strA0g, strA03, 36, i);
    }

    public final void A0T(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, int i, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1J(threadKey, c2on);
        String str3 = z2 ? "info_button" : "meta_ai_header";
        EnumC77263iL enumC77263iL = EnumC77263iL.A01;
        String strA0g = C18O.A0g(threadKey);
        String strA03 = A03(this, str);
        C23261Azt c23261Azt = new C23261Azt();
        c23261Azt.A07("local_call_id", str2);
        c23261Azt.A03("has_mic_permission", Boolean.valueOf(z));
        A06(c2on, enumC77263iL, c23261Azt, this, str3, null, strA0g, strA03, 0, i);
    }

    public final void A0U(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, String str3, int i) {
        C18O.A1N(fbUserSession, 0, str2);
        A04(c2on, null, EnumC77263iL.A01, null, null, this, false, str2, null, null, threadKey != null ? C18O.A0g(threadKey) : null, null, str, A03(this, str3), 0, 63, i);
    }

    public final void A0V(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, String str3, int i) {
        C24750yX.A0G(fbUserSession, 0);
        Boolean boolValueOf = threadKey != null ? Boolean.valueOf(threadKey.A15()) : null;
        EnumC77263iL enumC77263iLA00 = C2J9.A00(threadKey);
        if (threadKey == null) {
            str3 = null;
        } else if (!threadKey.A15() || str3 == null) {
            str3 = C18O.A0g(threadKey);
        }
        C62112rg c62112rgA0A = C18O.A0A(A00(this), "messenger_write_with_ai_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0F("action_type");
            if (i != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "view_name", i);
            } else {
                c62112rgA0A.A7f("view_name", null);
            }
            c62112rgA0A.A7f("selected_item", str);
            c62112rgA0A.A7f("agent_id", null);
            c62112rgA0A.A7f("thread_session_id", null);
            c62112rgA0A.A5N("is_e2ee", boolValueOf);
            c62112rgA0A.A5q(c2on, "entry_point");
            c62112rgA0A.A7f("thread_id", str3);
            c62112rgA0A.A5q(enumC77263iLA00, "thread_type");
            c62112rgA0A.A7f("creation_session_id", str2);
            c62112rgA0A.Beo();
        }
    }

    public final void A0W(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        A08(c2on, C2J9.A00(threadKey), this, A02(threadKey), "cancel", z ? 85 : 10);
    }

    public final void A0X(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        A0A(c2on, C2J9.A00(threadKey), this, A02(threadKey), null, 1, z ? 85 : 10);
    }

    public final void A0Y(C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        A08(c2on, C2J9.A00(threadKey), this, A02(threadKey), "ok", z ? 85 : 10);
    }

    public final void A0Z(C2ON c2on, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        A06(c2on, null, null, this, null, str, null, null, 1, 11);
    }

    public final void A0a(C2ON c2on, ThreadKey threadKey, String str, int i) {
        A0A(c2on, C2J9.A00(threadKey), this, A02(threadKey), str, i, 27);
    }

    public final void A0b(C2ON c2on, ThreadKey threadKey, String str, String str2, int i, int i2, boolean z) {
        EnumC77263iL enumC77263iL = EnumC77263iL.A01;
        String strA0g = C18O.A0g(threadKey);
        String strA03 = A03(this, str);
        C23261Azt c23261Azt = new C23261Azt();
        c23261Azt.A07("local_call_id", str2);
        c23261Azt.A03("has_mic_permission", Boolean.valueOf(z));
        A05(c2on, enumC77263iL, c23261Azt, this, C18N.A0g(), AbstractC76793hO.A00(131), strA0g, strA03, 1, i2, i);
    }

    public final void A0c(C2ON c2on, ThreadKey threadKey, String str, String str2, int i, boolean z) {
        EnumC77263iL enumC77263iL = EnumC77263iL.A01;
        String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
        String strA03 = A03(this, str2);
        C23261Azt c23261Azt = new C23261Azt();
        c23261Azt.A03("has_mic_permission", Boolean.valueOf(z));
        A04(c2on, null, enumC77263iL, c23261Azt, null, this, C18N.A0g(), null, null, null, strA0g, null, str, strA03, 1, 36, i);
    }

    public final void A0d(C2ON c2on, ThreadKey threadKey, String str, String str2, String str3, int i) {
        Boolean boolValueOf = threadKey != null ? Boolean.valueOf(threadKey.A15()) : null;
        EnumC77263iL enumC77263iLA00 = C2J9.A00(threadKey);
        if (threadKey == null) {
            str3 = null;
        } else if (!threadKey.A15() || str3 == null) {
            str3 = C18O.A0g(threadKey);
        }
        C62112rg c62112rgA0A = C18O.A0A(A00(this), "messenger_write_with_ai_impression");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0H("action_type");
            C62112rg.A07(c62112rgA0A, "view_name", i);
            c62112rgA0A.A7f("selected_item", str);
            c62112rgA0A.A7f("agent_id", null);
            c62112rgA0A.A7f("thread_session_id", null);
            c62112rgA0A.A5N("is_e2ee", boolValueOf);
            c62112rgA0A.A5q(c2on, "entry_point");
            c62112rgA0A.A7f("thread_id", str3);
            c62112rgA0A.A5q(enumC77263iLA00, "thread_type");
            c62112rgA0A.A7f("creation_session_id", str2);
            c62112rgA0A.Beo();
        }
    }

    public final void A0e(C2ON c2on, ThreadKey threadKey, String str, String str2, String str3, int i, int i2) {
        String strA0g = C18O.A0g(threadKey);
        String strA03 = A03(this, str2);
        C23261Azt c23261Azt = new C23261Azt();
        c23261Azt.A07("local_call_id", str3);
        A0D(c2on, c23261Azt, this, str, strA0g, strA03, i2, i);
    }

    public final void A0f(C2ON c2on, ThreadKey threadKey, String str, String str2, boolean z) {
        boolean zA0U = C24750yX.A0U(threadKey, c2on);
        EnumC77263iL enumC77263iL = EnumC77263iL.A01;
        String strA0g = C18O.A0g(threadKey);
        String strA03 = A03(this, str);
        C23261Azt c23261Azt = new C23261Azt();
        c23261Azt.A07("local_call_id", str2);
        c23261Azt.A03("has_mic_permission", Boolean.valueOf(z));
        A06(c2on, enumC77263iL, c23261Azt, this, "inbox_cell", null, strA0g, strA03, zA0U ? 1 : 0, 75);
    }

    public final void A0g(C2ON c2on, String str, int i) {
        C24750yX.A0G(str, 2);
        A05(c2on, EnumC77263iL.A01, null, this, false, str, null, null, 0, 19, i);
    }

    public final void A0h(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A0M(this, 83);
    }

    public final void A0i(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        A0J(C2J9.A00(threadKey), this, A02(threadKey), AbstractC165597oP.A00(606));
    }

    public final void A0j(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        A04(null, null, null, null, null, this, null, "meta_ai", str, null, null, null, null, null, 1, 14, Integer.MIN_VALUE);
    }

    public final void A0k(ThreadKey threadKey) {
        Boolean boolValueOf = Boolean.valueOf(threadKey.A15());
        A0B(C2ON.A0s, C2J9.A00(threadKey), this, boolValueOf, "c50_imagine_contextual_mustache_upsell", C18O.A0g(threadKey), 1, 8);
    }

    public final void A0l(ThreadKey threadKey) {
        A0J(C2J9.A00(threadKey), this, A02(threadKey), "edit_with_ai_mustache_text");
    }

    @NeverInline
    public final void A0m(ThreadKey threadKey) {
        A09(C2ON.A0s, null, this, A02(threadKey), "long_press_to_reply", 1);
    }

    @NeverInline
    public final void A0n(ThreadKey threadKey) {
        A06(C2ON.A0J, C2J9.A00(threadKey), null, this, "meta_ai_invocation", String.valueOf(threadKey.A0x()), C18O.A0g(threadKey), null, 0, 40);
    }

    @NeverInline
    public final void A0o(ThreadKey threadKey) {
        A06(C2ON.A0J, C2J9.A00(threadKey), null, this, "meta_ai_invocation", String.valueOf(threadKey.A0x()), C18O.A0g(threadKey), null, 1, 40);
    }

    public final void A0p(ThreadKey threadKey) {
        A0J(C2J9.A00(threadKey), this, A02(threadKey), "create_an_image_mustache");
    }

    public final void A0q(ThreadKey threadKey) {
        A0J(C2J9.A00(threadKey), this, A02(threadKey), AbstractC165597oP.A00(605));
    }

    public final void A0r(ThreadKey threadKey, String str) {
        C62112rg c62112rgA0A = C18O.A0A(A00(this), "msg_camera_chat_did_tap_imagine");
        if (c62112rgA0A.isSampled()) {
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("creation_session_id", str);
            c62112rgA0A.A5q(C2J9.A00(threadKey), "thread_type");
            c62112rgA0A.A7f("thread_id", C18O.A0g(threadKey));
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(threadKey.A15()));
            c62112rgA0A.Beo();
        }
    }

    public final void A0s(ThreadKey threadKey, String str) {
        C62112rg c62112rgA0A = C18O.A0A(A00(this), "msg_camera_chat_imagine_impression");
        if (c62112rgA0A.isSampled()) {
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("creation_session_id", str);
            c62112rgA0A.A5q(C2J9.A00(threadKey), "thread_type");
            c62112rgA0A.A7f("thread_id", C18O.A0g(threadKey));
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(threadKey.A15()));
            c62112rgA0A.Beo();
        }
    }

    public final void A0t(ThreadKey threadKey, String str) {
        C24750yX.A0G(threadKey, 0);
        A0L(threadKey, this, str, 0);
    }

    public final void A0u(ThreadKey threadKey, String str) {
        C24750yX.A0G(threadKey, 0);
        A0L(threadKey, this, str, 1);
    }

    public final void A0v(boolean z) {
        A07(C2ON.A0s, null, this, Boolean.valueOf(z), "try_it_mustache");
    }

    public final void A0w(boolean z) {
        A09(C2ON.A0s, null, this, Boolean.valueOf(z), "try_it_mustache", 1);
    }
}
