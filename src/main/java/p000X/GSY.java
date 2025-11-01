package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GSY {
    public final C0M4 A00 = C271818c.A00(65723);

    public static String A00(String str) {
        String strA00 = AbstractC93724aA.A00(290);
        if (str.equals(strA00)) {
            return strA00;
        }
        if (str.equals("thread_settings")) {
            return "thread_settings";
        }
        if (str.equals("sms_custom_theme_setting")) {
            return "sms_custom_theme_setting";
        }
        if (str.equals("sms_thread_settings")) {
            return "sms_thread_settings";
        }
        if (str.equals("command")) {
            return "command";
        }
        if (str.equals("background")) {
            return "background";
        }
        if (str.equals("time_pill")) {
            return "time_pill";
        }
        if (str.equals("thread_members_settings")) {
            return "thread_members_settings";
        }
        if (str.equals("group_null_state_setting")) {
            return "group_null_state_setting";
        }
        return null;
    }

    public static void A01(EnumC26012CNm enumC26012CNm, ThreadKey threadKey, String str, long j) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_customthreads_picker_preview");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("new_theme_color", String.valueOf(j));
            c62112rgA0A.A0E("is_e2ee");
            c62112rgA0A.A7f("picker_location", str);
            c62112rgA0A.A5q(enumC26012CNm, "theme_type");
            c62112rgA0A.A7f("picker_type", "chat_colors_picker");
            c62112rgA0A.A7f("thread_key", threadKey != null ? threadKey.A0z() : null);
            c62112rgA0A.Beo();
        }
    }

    public static void A02(ThreadKey threadKey) {
        boolean zA15;
        if (threadKey == null || (zA15 = threadKey.A15())) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(482));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("picker_type", "chat_colors_picker");
            c62112rgA0A.A7f("picker_location", AbstractC22351AkC.A00(467));
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(zA15));
            c62112rgA0A.A7f("thread_key", threadKey.A0z());
            c62112rgA0A.Beo();
        }
    }

    public static void A03(ThreadKey threadKey) {
        if (threadKey.A15()) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), AbstractC22351AkC.A00(71));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("picker_location", "nickname_configuration");
                c62112rgA0A.A7f("picker_type", "nickname_editor");
                c62112rgA0A.A7f("thread_key", threadKey.A0z());
                c62112rgA0A.Beo();
            }
        }
    }

    public static void A04(ThreadKey threadKey, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_customthreads_picker_open");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("picker_type", str2);
            c62112rgA0A.A7f("nav_source", A00(str));
            c62112rgA0A.A7f("thread_key", threadKey != null ? threadKey.A0y() : null);
            c62112rgA0A.A5N("is_e2ee", threadKey != null ? Boolean.valueOf(threadKey.A15()) : null);
            AbstractC165617oR.A13(c62112rgA0A, threadKey != null ? threadKey.A0y() : null);
        }
    }

    public void A05(ThreadKey threadKey) {
        C35291fi c35291fi = (C35291fi) this.A00.get();
        if (EPW.A00 == null) {
            synchronized (EPW.class) {
                if (EPW.A00 == null) {
                    EPW.A00 = new EPW(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPW.A00, "messenger_customthreads_nicknames_list");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("nav_source", "thread_settings");
            abstractC62122riA0G.A09("thread_key", threadKey.A0y());
            abstractC62122riA0G.A03();
        }
    }

    public void A06(ThreadKey threadKey, String str) {
        A04(threadKey, str, "chat_colors_picker");
    }

    public void A07(ThreadKey threadKey, String str) {
        boolean zA15 = threadKey.A15();
        if (!zA15) {
            A04(threadKey, str, "nickname_editor");
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_customthreads_picker_open");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("picker_type", "nickname_editor");
            c62112rgA0A.A7f("nav_source", A00(str));
            c62112rgA0A.A7f("thread_key", threadKey.A0z());
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(zA15));
            AbstractC165637oT.A19(c62112rgA0A, threadKey);
            c62112rgA0A.Beo();
        }
    }
}
