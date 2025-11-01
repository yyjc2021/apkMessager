package p000X;

import com.facebook.messaging.send.trigger.NavigationTrigger;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5Vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC113885Vw {
    public static final Map A04 = new HashMap<String, C51R>() { // from class: X.5Vx
        {
            put("chathead_click_collapsed", C51R.A0X);
            put("direct_reply_intent", C51R.A13);
            put("forward_longclick", C51R.A5t);
            put("forward_gutter", C51R.A5s);
            put("thread_view_messages_fragment_unknown", C51R.A6Z);
            put("message_search", C51R.A7n);
            put("messenger_montage_reply:reply_context", C51R.A6z);
            put("messenger_montage_reply:inbox_thread_list_profile", C51R.A6w);
            put("omni_picker", C51R.A7C);
            put("notification", C51R.A77);
            put("messenger_montage_composer:friends_tab", C51R.A6t);
            put("messenger_montage_composer:friends_tab_story_and_active_now", C51R.A6u);
            put("people_tab_montage_reply", C51R.A5k);
            put("friends_tab_active_thread", C51R.A5i);
            C51R c51r = C51R.A9B;
            put("is_from_fb4a_timeline_message_button", c51r);
            put("timeline_message_button", c51r);
            put("send_plugin", C51R.A8v);
            put("messenger_montage_reply:thread_nav_bar", C51R.A71);
            put("contextual_profile_action_bar", C51R.A9L);
            put("hot_like_reply_intent", C51R.A7A);
            put("friends_tab_stories_thread", C51R.A5m);
            put("friends_tab_recently_active_trigger", C51R.A5l);
            put("contact_manager", C51R.A0m);
            put("message_requests", C51R.A6g);
            put(C52N.A00(C0RG.A00), C51R.A42);
            put("highlights_tab_thread_view", C51R.A4W);
            C51R c51r2 = C51R.A5A;
            put("mdotme", c51r2);
            put(C52N.A00(C0RG.A01), C51R.A45);
            put(C52N.A00(C0RG.A0C), C51R.A4G);
            put(C52N.A00(C0RG.A0N), C51R.A48);
            put(C52N.A00(C0RG.A0Y), C51R.A4K);
            put(C52N.A00(C0RG.A0j), C51R.A47);
            put(C52N.A00(C0RG.A0u), C51R.A4I);
            put(C52N.A00(C0RG.A1G), C51R.A43);
            put(C52N.A00(C0RG.A1O), C51R.A4F);
            put(C52N.A00(C0RG.A0F), C51R.A4P);
            put(C52N.A00(C0RG.A0H), C51R.A4S);
            put(C52N.A00(C0RG.A0I), C51R.A4U);
            put(C52N.A00(C0RG.A0G), C51R.A4T);
            put(C52N.A00(C0RG.A0J), C51R.A4Q);
            put(C52N.A00(C0RG.A02), C51R.A49);
            put(C52N.A00(C0RG.A0M), C51R.A44);
            put(C52N.A00(C0RG.A0O), C51R.A4Y);
            put(C52N.A00(C0RG.A03), C51R.A4L);
            put(C52N.A00(C0RG.A04), C51R.A4c);
            put(C52N.A00(C0RG.A05), C51R.A4b);
            put(C52N.A00(C0RG.A06), C51R.A4X);
            put(C52N.A00(C0RG.A07), C51R.A4d);
            put(C52N.A00(C0RG.A08), C51R.A40);
            put(C52N.A00(C0RG.A09), C51R.A4N);
            put(C52N.A00(C0RG.A0A), C51R.A6W);
            put(C52N.A00(C0RG.A0B), C51R.A6X);
            put(C52N.A00(C0RG.A0K), C51R.A4V);
            put(C52N.A00(C0RG.A0L), C51R.A4M);
            put(C52N.A00(C0RG.A15), C51R.A4J);
            put(C52N.A00(C0RG.A0E), C51R.A5F);
            put("cc_admin_send_message_hint_card", C51R.A0R);
            put("cc_member_send_message_hint_card", C51R.A0S);
            put("community_invite", C51R.A0l);
            put("community_chat_invite", C51R.A0j);
            String strA00 = C52N.A00(C0RG.A0P);
            C51R c51r3 = C51R.A04;
            put(strA00, c51r3);
            String strA002 = C52N.A00(C0RG.A0Q);
            put(strA002, C51R.A0D);
            put(C52N.A00(C0RG.A0R), C51R.A0E);
            put(C52N.A00(C0RG.A0S), C51R.A02);
            String strA003 = C52N.A00(C0RG.A0T);
            C51R c51r4 = C51R.A09;
            put(strA003, c51r4);
            String strA004 = C52N.A00(C0RG.A0U);
            C51R c51r5 = C51R.A0A;
            put(strA004, c51r5);
            String strA005 = C52N.A00(C0RG.A0W);
            C51R c51r6 = C51R.A0B;
            put(strA005, c51r6);
            String strA006 = C52N.A00(C0RG.A0V);
            C51R c51r7 = C51R.A0C;
            put(strA006, c51r7);
            String strA007 = C52N.A00(C0RG.A0X);
            C51R c51r8 = C51R.A06;
            put(strA007, c51r8);
            String strA008 = C52N.A00(C0RG.A0Z);
            C51R c51r9 = C51R.A07;
            put(strA008, c51r9);
            put(C52N.A00(C0RG.A0e), C51R.A7Z);
            put(C52N.A00(C0RG.A0f), c51r2);
            put(strA002, C51R.A6a);
            put(strA008, c51r9);
            put(strA007, c51r8);
            put(strA00, c51r3);
            put(strA003, c51r4);
            put(strA004, c51r5);
            put(C52N.A00(C0RG.A0a), c51r9);
            put(strA005, c51r6);
            put(strA006, c51r7);
            put(C52N.A00(C0RG.A0b), C51R.A05);
        }
    };
    public static final Long A02 = Long.valueOf(Long.parseLong("1674434246165228"));
    public static final Long A00 = Long.valueOf(Long.parseLong("1553637598292592"));
    public static final Long A01 = Long.valueOf(Long.parseLong("128950834329188"));
    public static final Long A03 = Long.valueOf(Long.parseLong("400027982082694"));

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C51R A00(NavigationTrigger navigationTrigger) {
        AbstractC38141kx abstractC38141kx;
        Long lValueOf;
        AbstractC38141kx abstractC38141kx2;
        String str = navigationTrigger.A05;
        if ("thread_list".equals(str)) {
            if ("messenger_search:m4".equals(navigationTrigger.A06)) {
                return C51R.A7Z;
            }
            String str2 = navigationTrigger.A07;
            if (str2 != null) {
                try {
                    Map map = (Map) C37991kY.A00().A0N(new AbstractC64452vz<Map<String, AbstractC38141kx>>() { // from class: X.6lm
                    }, str2);
                    if (map != null && (abstractC38141kx = (AbstractC38141kx) map.get("u")) != null) {
                        EnumC56012eo enumC56012eoA0I = abstractC38141kx.A0I();
                        if (enumC56012eoA0I == EnumC56012eo.STRING) {
                            String strA0K = abstractC38141kx.A0K();
                            if (strA0K != null) {
                                lValueOf = Long.valueOf(Long.parseLong(strA0K));
                                if (lValueOf != null) {
                                    if (lValueOf.equals(A02)) {
                                        return C51R.A6k;
                                    }
                                    if (lValueOf.equals(A00)) {
                                        return C51R.A6l;
                                    }
                                    if (lValueOf.equals(A03)) {
                                        return C51R.A6j;
                                    }
                                    if (lValueOf.equals(A01)) {
                                        try {
                                            Map map2 = (Map) C37991kY.A00().A0N(new AbstractC64452vz<Map<String, AbstractC38141kx>>() { // from class: X.79n
                                            }, str2);
                                            if (map2 != null && (abstractC38141kx2 = (AbstractC38141kx) map2.get("tt")) != null && abstractC38141kx2.A0I() == EnumC56012eo.NUMBER) {
                                                int iA07 = abstractC38141kx2.A07();
                                                if (Integer.valueOf(iA07) != null && iA07 == 14) {
                                                    return C51R.A8B;
                                                }
                                            }
                                        } catch (IOException unused) {
                                        }
                                        return C51R.A86;
                                    }
                                }
                            }
                        } else if (enumC56012eoA0I == EnumC56012eo.NUMBER) {
                            lValueOf = Long.valueOf(abstractC38141kx.A0B());
                            if (lValueOf != null) {
                            }
                        }
                    }
                } catch (IOException unused2) {
                }
            }
            return C51R.A6n;
        }
        return "SEE_ALL_FRAGMENT".equals(str) ? C51R.A8C : C51R.A9L;
    }

    public static C51R A01(NavigationTrigger navigationTrigger, String str, String str2) {
        String str3 = navigationTrigger.A05;
        if (C5QV.A0q.toString().equals(str2)) {
            return C51R.A7u;
        }
        if (C5QV.A0W.toString().equals(str2)) {
            return C51R.A7t;
        }
        if ("people_tab".equals(str3) || "memory_viewer".equals(str3)) {
            return navigationTrigger.A01;
        }
        C51R c51rA00 = A00(navigationTrigger);
        C51R c51r = C51R.A9L;
        if (c51rA00 == c51r) {
            if ("montage_and_active_now:an_tray_story_reply".equals(str3)) {
                return C51R.A87;
            }
            if ("send_as_message".equals(str3)) {
                return navigationTrigger.A02.isEmpty() ? C51R.A5u : C51R.A5v;
            }
            c51rA00 = (C51R) A04.get(str3);
            if (c51rA00 == null) {
                return "app".equals(str) ? C51R.A77 : "thread_view".equals(str) ? C51R.A6P : "NewBroadcastFlow".equals(str) ? C51R.A5r : "messenger_montage_viewer".equals(str) ? C51R.A6v : "roll_call_send_repository".equals(str) ? C51R.A8q : c51r;
            }
        }
        return c51rA00;
    }
}
