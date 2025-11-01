package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.39I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C39I implements AnonymousClass088 {
    public static final /* synthetic */ C39I[] A00;
    public static final C39I A01;
    public static final C39I A02;
    public final String mValue;

    static {
        C39I c39iA00 = A00("ACCOUNT_SWITCHER", "account_switcher", 0);
        C39I c39iA002 = A00("ACCOUNTS_CENTER", "accounts_center", 1);
        C39I c39iA003 = A00("ACTIVE_NOW_LIST", "active_now_list", 2);
        C39I c39iA004 = A00("APP_LAUNCH", "app_launch", 3);
        C39I c39iA005 = A00("ARCHIVE", "archive", 4);
        C39I c39iA006 = A00("COMBINED_VIEWER", "combined_viewer", 5);
        C39I c39iA007 = A00("COMET_HOME", "comet_home", 6);
        C39I c39iA008 = A00("FRIEND_REQUESTS", "friend_requests", 7);
        C39I c39iA009 = A00("FRIEND_SUGGESTIONS", "friend_suggestions", 8);
        C39I c39iA0010 = A00("FRIENDS_TAB", "friends_tab", 9);
        C39I c39iA0011 = A00("GROUP_MEMBERS", "group_members", 10);
        C39I c39iA0012 = A00("GROUP_MEMBERS_COMMUNITY_CHATS", "group_members_community_chats", 11);
        C39I c39iA0013 = A00("HIGHLIGHTS_TAB", "highlights_tab", 12);
        C39I c39iA0014 = A00("IMMERSIVE_PROFILE_VIEW", "immersive_profile_view", 13);
        C39I c39iA0015 = A00("INBOX_TAB", "inbox_tab", 14);
        C39I c39iA0016 = A00("JEWEL", "jewel", 15);
        C39I c39iA0017 = A00("LEFT_NAV", "left_nav", 16);
        C39I c39iA0018 = A00("MARKETPLACE", "marketplace", 17);
        C39I c39iA0019 = A00("MEMBER_LIST", "member_list", 18);
        C39I c39iA0020 = A00("MENU_TAB", "menu_tab", 19);
        C39I c39iA0021 = A00("MESSAGE_REQUESTS_SPAM", "message_requests_spam", 20);
        C39I c39iA0022 = A00("MESSAGE_REQUESTS_YOU_MAY_KNOW", "message_requests_you_may_know", 21);
        C39I c39iA0023 = A00("MSGR_SETTINGS", "msgr_settings", 22);
        C39I c39iA0024 = A00("NOTE_CREATION_SHEET", "note_creation_sheet", 23);
        C39I c39iA0025 = A00("NOTE_VIEWER", "note_viewer", 24);
        C39I c39iA0026 = A00("PROFILES_MANAGEMENT", "profiles_management", 25);
        C39I c39iA0027 = A00("PUSH_NOTIFICATIONS", "push_notifications", 26);
        C39I c39iA0028 = A00("QR_CODE", "qr_code", 27);
        C39I c39iA0029 = A00("SELF_PROFILE_VIEW", "self_profile_view", 28);
        C39I c39iA0030 = A00("SIGN_IN", "sign_in", 29);
        C39I c39iA0031 = A00("SIGN_UP", "sign_up", 30);
        C39I c39iA0032 = A00("STORIES_TAB", "stories_tab", 31);
        C39I c39iA0033 = A00("STORY_COMPOSER_EDITOR", "story_composer_editor", 32);
        C39I c39iA0034 = A00("STORY_COMPOSER_HOMEBASE", "story_composer_homebase", 33);
        C39I c39iA0035 = A00("STORY_VIEWER", "story_viewer", 34);
        C39I c39iA0036 = A00("THREAD_VIEW", "thread_view", 35);
        C39I c39iA0037 = A00("THREAD_VIEW_DETAILS", "thread_view_details", 36);
        C39I c39iA0038 = A00("UNIVERSAL_SEARCH", "universal_search", 37);
        C39I c39iA0039 = A00("USERNAME_MANAGEMENT", "username_management", 38);
        C39I c39iA0040 = A00("USERNAME_UPDATE_SHEET", "username_update_sheet", 39);
        C39I c39iA0041 = A00("FB_APP_FEED", "fb_feed", 40);
        A01 = c39iA0041;
        C39I c39iA0042 = A00("FB_APP_NOTIFICATION_TAB", "fb_notification_tab", 41);
        A02 = c39iA0042;
        C39I[] c39iArr = new C39I[43];
        System.arraycopy(new C39I[]{c39iA0028, c39iA0029, c39iA0030, c39iA0031, c39iA0032, c39iA0033, c39iA0034, c39iA0035, c39iA0036, c39iA0037, c39iA0038, c39iA0039, c39iA0040, c39iA0041, c39iA0042, A00("FB_MOBILE_WEB", "fb_mobile_web", 42)}, C18O.A1X(new C39I[]{c39iA00, c39iA002, c39iA003, c39iA004, c39iA005, c39iA006, c39iA007, c39iA008, c39iA009, c39iA0010, c39iA0011, c39iA0012, c39iA0013, c39iA0014, c39iA0015, c39iA0016, c39iA0017, c39iA0018, c39iA0019, c39iA0020, c39iA0021, c39iA0022, c39iA0023, c39iA0024, c39iA0025, c39iA0026, c39iA0027}, c39iArr) ? 1 : 0, c39iArr, 27, 16);
        A00 = c39iArr;
    }

    public C39I(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static C39I A00(String str, String str2, int i) {
        return new C39I(str, i, str2);
    }

    public static C39I valueOf(String str) {
        return (C39I) Enum.valueOf(C39I.class, str);
    }

    public static C39I[] values() {
        return (C39I[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
