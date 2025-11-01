package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YZ[] A01;
    public static final C9YZ A02;
    public static final C9YZ A03;
    public static final C9YZ A04;
    public static final C9YZ A05;
    public static final C9YZ A06;
    public static final C9YZ A07;
    public static final C9YZ A08;
    public static final C9YZ A09;
    public static final C9YZ A0A;
    public static final C9YZ A0B;
    public static final C9YZ A0C;
    public static final C9YZ A0D;
    public static final C9YZ A0E;
    public static final C9YZ A0F;
    public final String type;

    static {
        C9YZ c9yz = new C9YZ("ACTIVATION_SUGGESTED_MESSAGE", 0, "activation_suggested_message");
        A02 = c9yz;
        C9YZ c9yz2 = new C9YZ("AI_BOT_ICEBREAKER", 1, "ai_bot_icebreaker");
        A05 = c9yz2;
        C9YZ c9yz3 = new C9YZ("AI_BOT_SUGGESTED_PROMPT", 2, "ai_bot_quick_reply_payload");
        A06 = c9yz3;
        C9YZ c9yz4 = new C9YZ("AI_BOT_ASK_ANYTHING", 3, "ai_bot_ask_anything");
        A04 = c9yz4;
        C9YZ c9yz5 = new C9YZ("AVATAR_GREETING", 4, "avatar_greeting");
        A07 = c9yz5;
        C9YZ c9yz6 = new C9YZ("ADD_STICKER", 5, "add_sticker");
        A03 = c9yz6;
        C9YZ c9yz7 = new C9YZ("MARKETPLACE_QUICK_REPLY", 6, "marketplace_quick_reply");
        A09 = c9yz7;
        C9YZ c9yz8 = new C9YZ("MARKETPLACE_GENAI_QUICK_REPLY", 7, "marketplace_genai_quick_reply");
        A08 = c9yz8;
        C9YZ c9yz9 = new C9YZ("PERSISTENT_MENU_CART", 8, "persistentmenu_cart");
        A0B = c9yz9;
        C9YZ c9yz10 = new C9YZ("PERSISTENT_MENU_CATALOG", 9, "persistentmenu_catalog");
        A0C = c9yz10;
        C9YZ c9yz11 = new C9YZ("PERSISTENT_MENU_BOOK_NOW", 10, "persistentmenu_book_now");
        A0A = c9yz11;
        C9YZ c9yz12 = new C9YZ("PERSISTENT_MENU_GET_QUOTE", 11, "persistentmenu_get_quote");
        A0D = c9yz12;
        C9YZ c9yz13 = new C9YZ("PERSISTENT_MENU_INFO", 12, "persistentmenu_info");
        A0E = c9yz13;
        C9YZ c9yz14 = new C9YZ(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 13, "");
        A0F = c9yz14;
        C9YZ[] c9yzArr = {c9yz, c9yz2, c9yz3, c9yz4, c9yz5, c9yz6, c9yz7, c9yz8, c9yz9, c9yz10, c9yz11, c9yz12, c9yz13, c9yz14};
        A01 = c9yzArr;
        A00 = AbstractC269016z.A00(c9yzArr);
    }

    public C9YZ(String str, int i, String str2) {
        this.type = str2;
    }

    public static C9YZ valueOf(String str) {
        return (C9YZ) Enum.valueOf(C9YZ.class, str);
    }

    public static C9YZ[] values() {
        return (C9YZ[]) A01.clone();
    }
}
