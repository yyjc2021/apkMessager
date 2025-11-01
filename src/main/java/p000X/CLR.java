package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLR[] A01;
    public static final CLR A02;
    public static final CLR A03;
    public static final CLR A04;
    public static final CLR A05;
    public static final CLR A06;
    public static final CLR A07;
    public static final CLR A08;
    public static final CLR A09;
    public static final CLR A0A;
    public static final CLR A0B;
    public static final CLR A0C;
    public static final CLR A0D;
    public static final CLR A0E;
    public static final CLR A0F;
    public static final CLR A0G;
    public final String parentSurface;

    static {
        CLR clr = new CLR("THREAD_SETTINGS", 0, "thread_settings");
        A0F = clr;
        CLR clr2 = new CLR("POST_CHAT_CREATION", 1, "chat_creation_sheet");
        A0D = clr2;
        CLR clr3 = new CLR("THREAD_VIEW_TITLE_BAR_BUTTON", 2, "thread_view");
        A0G = clr3;
        CLR clr4 = new CLR("THREAD_MEMBER_LIST", 3, "channel_member_list");
        A0E = clr4;
        CLR clr5 = new CLR("CONTEXT_BANNER_BUTTON", 4, "thread_view");
        A09 = clr5;
        CLR clr6 = new CLR("COMMUNITY_CREATION_SHEET", 5, "community_creation_sheet_guided");
        A06 = clr6;
        CLR clr7 = new CLR("DEEPLINK", 6, "thread_view");
        A0A = clr7;
        CLR clr8 = new CLR("MANAGE_CHATS_COMMUNITY_SETTINGS", 7, "chat_creation_sheet");
        A0C = clr8;
        CLR clr9 = new CLR("CHAT_CREATION_DURING_COMMUNITY_CREATION", 8, "first_chat_creation_sheet");
        A05 = clr9;
        CLR clr10 = new CLR("INSIGHTS_DASH", 9, "insights_dash");
        A0B = clr10;
        CLR clr11 = new CLR("ADMIN_ONBOARDING_BOTTOM_SHEET", 10, "admin_onboarding_bottom_sheet");
        A02 = clr11;
        CLR clr12 = new CLR("COMMUNITY_SETTINGS", 11, "community_settings");
        A08 = clr12;
        CLR clr13 = new CLR("COMMUNITY_MEMBER_LIST", 12, "community_member_list");
        A07 = clr13;
        CLR clr14 = new CLR("CHANNEL_LIST", 13, "channel_list");
        A04 = clr14;
        CLR clr15 = new CLR("ADMIN_ONBOARDING_SUGGESTED_ACTIONS", 14, "admin_onboarding_suggested_actions");
        A03 = clr15;
        CLR[] clrArr = {clr, clr2, clr3, clr4, clr5, clr6, clr7, clr8, clr9, clr10, clr11, clr12, clr13, clr14, clr15, new CLR("COMMUNITY_SUGGESTED_ACTIONS", 15, "thread_view")};
        A01 = clrArr;
        A00 = AbstractC269016z.A00(clrArr);
    }

    public CLR(String str, int i, String str2) {
        this.parentSurface = str2;
    }

    public static CLR valueOf(String str) {
        return (CLR) Enum.valueOf(CLR.class, str);
    }

    public static CLR[] values() {
        return (CLR[]) A01.clone();
    }
}
