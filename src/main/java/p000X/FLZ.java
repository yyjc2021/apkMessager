package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLZ[] A01;
    public static final FLZ A02;
    public static final FLZ A04;
    public static final FLZ A05;
    public static final FLZ A0C;
    public static final FLZ A0D;
    public final String loggingName;
    public static final FLZ A03 = new FLZ("DEFAULT_SEND_REPLY", 0, "montage_reply");
    public static final FLZ A0B = new FLZ("MESSENGER_MONTAGE_REPLY_THREAD_NAV_BAR", 1, "messenger_montage_reply:thread_nav_bar");
    public static final FLZ A0A = new FLZ("MESSENGER_MONTAGE_REPLY_INBOX_THREAD_LIST_PROFILE", 2, "MESSENGER_MONTAGE_REPLY_INBOX_THREAD_LIST_PROFILE");
    public static final FLZ A07 = new FLZ("INBOX_UNIT_INACTIVE_REPLY", 3, "montage_reply_inbox_inactive");
    public static final FLZ A06 = new FLZ("INBOX_UNIT_ACTIVE_REPLY", 4, "montage_reply_inbox_active");
    public static final FLZ A08 = new FLZ("MESSENGER_MONTAGE_COMPOSER_FRIENDS_TAB", 5, "messenger_montage_composer:friends_tab");
    public static final FLZ A09 = new FLZ("MESSENGER_MONTAGE_COMPOSER_FRIENDS_TAB_STORY_AND_ACTIVE_NOW", 6, "messenger_montage_composer:friends_tab_story_and_active_now");

    static {
        FLZ flz = new FLZ("HIGHLIGHTS_TAB_STORIES_TRAY", 7, C52N.A00(C0RG.A0K));
        A04 = flz;
        FLZ flz2 = new FLZ("PEOPLE_TAB_MONTAGE_REPLY", 8, "people_tab_montage_reply");
        A0D = flz2;
        FLZ flz3 = new FLZ("AN_TRAY_STORY_REPLY", 9, "montage_and_active_now:an_tray_story_reply");
        A02 = flz3;
        FLZ flz4 = new FLZ("MESSENGER_PEOPLE_TAB", 10, "messenger_people_tab");
        A0C = flz4;
        FLZ flz5 = new FLZ("IG_CROSS_POST_SELF_POG", 11, "ig_cross_post_self_pog");
        A05 = flz5;
        FLZ[] flzArr = {A03, A0B, A0A, A07, A06, A08, A09, flz, flz2, flz3, flz4, flz5};
        A01 = flzArr;
        A00 = AbstractC269016z.A00(flzArr);
    }

    public FLZ(String str, int i, String str2) {
        this.loggingName = str2;
    }

    public static FLZ valueOf(String str) {
        return (FLZ) Enum.valueOf(FLZ.class, str);
    }

    public static FLZ[] values() {
        return (FLZ[]) A01.clone();
    }
}
