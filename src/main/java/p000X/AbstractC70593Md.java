package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.3Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70593Md {
    public static final List A00;

    static {
        C3I9[] c3i9Arr = new C3I9[62];
        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1K;
        C2ON c2on = C2ON.A0w;
        C3I9 c3i9A01 = A01(c2on, enumC28021Bz, null, "meta_ai_inbox_voice_button");
        C3I9 c3i9A012 = A01(c2on, EnumC28021Bz.A25, C51R.A7o, "messenger_universal_search:meta_ai_search_result");
        C3I9 c3i9A013 = A01(c2on, EnumC28021Bz.A28, null, "meta_ai_search_voice_button");
        C3I9 c3i9A014 = A01(c2on, EnumC28021Bz.A29, C51R.A7e, "messenger_universal_search:ai_prompt");
        C3I9 c3i9A015 = A01(c2on, EnumC28021Bz.A2A, C51R.A7f, "messenger_universal_search:ai_typeahead");
        C3I9 c3i9A016 = A01(c2on, EnumC28021Bz.A27, C51R.A7d, "messenger_universal_search:ai_nullstate_donut");
        C3I9 c3i9A017 = A01(c2on, EnumC28021Bz.A2C, C51R.A7h, "messenger_universal_search:ai_typeahead_donut");
        C3I9 c3i9A018 = A01(c2on, EnumC28021Bz.A2D, C51R.A7i, "messenger_universal_search:ai_typeahead_keyboard_send");
        C3I9 c3i9A019 = A01(null, EnumC28021Bz.A2H, C51R.A7q, "messenger_universal_search:serp_snippet");
        C3I9 c3i9A0110 = A01(null, EnumC28021Bz.A2I, C51R.A7r, "messenger_universal_search:serp_snippet_pill");
        C3I9 c3i9A0111 = A01(null, EnumC28021Bz.A26, C51R.A7c, "messenger_universal_search:ai_nullstate_airplane_send");
        C3I9 c3i9A0112 = A01(null, EnumC28021Bz.A2B, C51R.A7g, "messenger_universal_search:ai_typeahead_airplane_send");
        C3I9 c3i9A0113 = A01(null, EnumC28021Bz.A1n, C51R.A5A, "mdotme");
        EnumC28021Bz enumC28021Bz2 = EnumC28021Bz.A09;
        C2ON c2on2 = C2ON.A0m;
        C51R c51r = C51R.A7C;
        C3I9 c3i9A0114 = A01(c2on2, enumC28021Bz2, c51r, null);
        C3I9 c3i9A0115 = A01(c2on2, EnumC28021Bz.A1p, c51r, null);
        EnumC28021Bz enumC28021Bz3 = EnumC28021Bz.A0B;
        C2ON c2on3 = C2ON.A0M;
        System.arraycopy(new C3I9[]{c3i9A01, c3i9A012, c3i9A013, c3i9A014, c3i9A015, c3i9A016, c3i9A017, c3i9A018, c3i9A019, c3i9A0110, c3i9A0111, c3i9A0112, c3i9A0113, c3i9A0114, c3i9A0115, A01(c2on3, enumC28021Bz3, C51R.A6c, "messenger_inbox:meta_ai_fab"), A01(c2on3, EnumC28021Bz.A16, C51R.A4E, null), A01(c2on3, EnumC28021Bz.A2P, C51R.A7X, null), A01(c2on3, EnumC28021Bz.A1t, C51R.A5j, null), A01(c2on3, EnumC28021Bz.A1T, C51R.A6p, "messenger_menu:meta_ai_fab"), A01(c2on3, EnumC28021Bz.A1S, C51R.A54, "marketplace:meta_ai_fab"), A01(c2on3, EnumC28021Bz.A1U, C51R.A6r, "messenger_message_request:meta_ai_fab"), A01(c2on3, EnumC28021Bz.A0K, C51R.A5o, "messenger_archived:meta_ai_fab"), A01(c2on3, EnumC28021Bz.A0h, C51R.A6C, "messenger_community_messaging:meta_ai_fab"), A01(c2on3, EnumC28021Bz.A10, C51R.A6H, "messenger_fb_groups:meta_ai_fab"), A01(null, EnumC28021Bz.A0E, C51R.A06, "ai_home_from_fb_bookmark"), A01(null, EnumC28021Bz.A0F, C51R.A07, "ai_home_from_folder_list")}, 0, c3i9Arr, 0, 27);
        C3I9 c3i9A0116 = A01(C2ON.A0u, EnumC28021Bz.A0G, C51R.A09, "ai_home_thread_details");
        C3I9 c3i9A0117 = A01(C2ON.A0k, EnumC28021Bz.A0I, C51R.A0B, "ai_home_meta_ai_thread_details");
        C3I9 c3i9A0118 = A01(C2ON.A0s, EnumC28021Bz.A0H, C51R.A0A, "ai_home_thread_header");
        EnumC28021Bz enumC28021Bz4 = EnumC28021Bz.A0J;
        C2ON c2on4 = C2ON.A0j;
        C3I9 c3i9A0119 = A01(c2on4, enumC28021Bz4, C51R.A0C, "ai_home_meta_ai_thread_header");
        C3I9 c3i9A0120 = A01(C2ON.A0B, EnumC28021Bz.A0D, C51R.A05, "ai_home_from_ai_studio_tab");
        C3I9 c3i9A0121 = A01(C2ON.A0J, EnumC28021Bz.A0C, C51R.A04, "ai_home_chat_with_ai");
        C3I9 c3i9 = new C3I9(null, EnumC28021Bz.A1J, C51R.A6a, null);
        C3I9 c3i9A0122 = A01(C2ON.A0L, EnumC28021Bz.A2l, C51R.A8M, "msgr_ugc_immersive_thread:deeplink");
        EnumC28021Bz enumC28021Bz5 = EnumC28021Bz.A2o;
        C51R c51r2 = C51R.A8G;
        C3I9 c3i9A0123 = A01(null, enumC28021Bz5, c51r2, "msgr_ugc_immersive_thread");
        C3I9 c3i9A0124 = A01(null, EnumC28021Bz.A2e, C51R.A8K, "msgr_ugc_immersive_thread:ai_studio_tab_ai_home");
        C3I9 c3i9A0125 = A01(null, EnumC28021Bz.A2d, C51R.A8J, "msgr_ugc_immersive_thread:ai_studio_tab");
        C3I9 c3i9A0126 = A01(null, EnumC28021Bz.A2Y, C51R.A8H, "msgr_ugc_immersive_thread:active_now");
        C3I9 c3i9A0127 = A01(null, EnumC28021Bz.A2g, C51R.A8N, "msgr_ugc_immersive_thread:inbox");
        C3I9 c3i9A0128 = A01(null, EnumC28021Bz.A2f, C51R.A8L, "msgr_ugc_immersive_thread:composer_ai_home");
        C3I9 c3i9A0129 = A01(null, EnumC28021Bz.A2h, C51R.A8O, "msgr_ugc_immersive_thread:left_nav_ai_studio_tab");
        C3I9 c3i9A0130 = A01(null, EnumC28021Bz.A2i, C51R.A8P, "msgr_ugc_immersive_thread:left_nav_ai_studio_tab_ai_home");
        C3I9 c3i9A0131 = A01(null, EnumC28021Bz.A2j, C51R.A8S, "msgr_ugc_immersive_thread:more_menu_ai_studio_tab");
        C3I9 c3i9A0132 = A01(null, EnumC28021Bz.A2k, C51R.A8T, "msgr_ugc_immersive_thread:more_menu_ai_studio_tab_ai_home");
        C3I9 c3i9A0133 = A01(null, EnumC28021Bz.A2Z, C51R.A8R, "msgr_ugc_immersive_thread:meta_ai_thread_detail_ai_home");
        C3I9 c3i9A0134 = A01(null, EnumC28021Bz.A2a, C51R.A8Q, "msgr_ugc_immersive_thread:meta_ai_header_ai_home");
        C3I9 c3i9A0135 = A01(null, EnumC28021Bz.A2b, C51R.A8V, "msgr_ugc_immersive_thread:thread_detail_ai_home");
        C3I9 c3i9A0136 = A01(null, EnumC28021Bz.A2c, C51R.A8W, "msgr_ugc_immersive_thread:ugc_header_ai_home");
        C3I9 c3i9A0137 = A01(null, EnumC28021Bz.A2n, c51r2, "msgr_ugc_immersive_thread:search");
        C3I9 c3i9A0138 = A01(null, EnumC28021Bz.A2m, C51R.A8U, "msgr_ugc_immersive_thread:notification");
        EnumC28021Bz enumC28021Bz6 = EnumC28021Bz.A1x;
        C51R c51r3 = C51R.A9L;
        System.arraycopy(new C3I9[]{c3i9A0116, c3i9A0117, c3i9A0118, c3i9A0119, c3i9A0120, c3i9A0121, c3i9, c3i9A0122, c3i9A0123, c3i9A0124, c3i9A0125, c3i9A0126, c3i9A0127, c3i9A0128, c3i9A0129, c3i9A0130, c3i9A0131, c3i9A0132, c3i9A0133, c3i9A0134, c3i9A0135, c3i9A0136, c3i9A0137, c3i9A0138, A01(c2on4, enumC28021Bz6, c51r3, null), A01(C2ON.A0l, EnumC28021Bz.A1o, C51R.A77, "notifications"), A01(C2ON.A0v, EnumC28021Bz.A2V, C51R.A6n, "messenger_inbox:thread_list")}, 0, c3i9Arr, 27, 27);
        System.arraycopy(new C3I9[]{A01(C2ON.A02, EnumC28021Bz.A0A, c51r3, null), A01(C2ON.A0i, EnumC28021Bz.A1b, C51R.A7x, "meta_ai_tab"), A01(c2on4, EnumC28021Bz.A1g, c51r3, null), A01(C2ON.A0n, EnumC28021Bz.A22, c51r3, null), new C3I9(null, EnumC28021Bz.A2R, C51R.A0F, null), new C3I9(null, EnumC28021Bz.A1c, C51R.A0J, null), new C3I9(null, EnumC28021Bz.A1Z, C51R.A7u, null), A01(C2ON.A0f, EnumC28021Bz.A2N, C51R.A6e, null)}, 0, c3i9Arr, 54, 8);
        A00 = AbstractC16250gj.A1H(c3i9Arr);
    }

    @NeverInline
    public static final C2ON A00(EnumC28021Bz enumC28021Bz) {
        Object next;
        C2ON c2on;
        Iterator it = A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C3I9) next).A01 == enumC28021Bz) {
                break;
            }
        }
        C3I9 c3i9 = (C3I9) next;
        return (c3i9 == null || (c2on = c3i9.A00) == null) ? C2ON.A0x : c2on;
    }

    public static C3I9 A01(C2ON c2on, EnumC28021Bz enumC28021Bz, C51R c51r, String str) {
        return new C3I9(c2on, enumC28021Bz, c51r, str);
    }

    public static final C51R A02(EnumC28021Bz enumC28021Bz) {
        Object next;
        C51R c51r;
        C24750yX.A0G(enumC28021Bz, 0);
        Iterator it = A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C3I9) next).A01 == enumC28021Bz) {
                break;
            }
        }
        C3I9 c3i9 = (C3I9) next;
        return (c3i9 == null || (c51r = c3i9.A02) == null) ? C51R.A9L : c51r;
    }

    public static final String A03(EnumC28021Bz enumC28021Bz) {
        Object next;
        String str;
        Iterator it = A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C3I9) next).A01 == enumC28021Bz) {
                break;
            }
        }
        C3I9 c3i9 = (C3I9) next;
        if (c3i9 != null && (str = c3i9.A03) != null) {
            return str;
        }
        String strName = enumC28021Bz.name();
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        String lowerCase = strName.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        return lowerCase;
    }
}
