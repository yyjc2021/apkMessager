package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pi2 {
    public static final /* synthetic */ Pi2[] A00;
    public static final Pi2 A01;
    public static final Pi2 A02;
    public final String serverValue;

    static {
        Pi2 pi2A00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A02 = pi2A00;
        Pi2 pi2A002 = A00("BLOCK_VIA_EMAIL", 1);
        Pi2 pi2A003 = A00("BREAKUP", 2);
        Pi2 pi2A004 = A00("BREAKUP_CANCEL", 3);
        Pi2 pi2A005 = A00("CAMPUS_PROFILE", 4);
        Pi2 pi2A006 = A00("COMMENT_MODERATION", 5);
        Pi2 pi2A007 = A00("COMMUNITY_MESSAGING", 6);
        Pi2 pi2A008 = A00("COMMUNITY_PROFILE_MIGRATION", 7);
        Pi2 pi2A009 = A00("DEVICE_BLOCK_PROPAGATION", 8);
        Pi2 pi2A0010 = A00("FB_APP_MESSAGING_INBOX", 9);
        Pi2 pi2A0011 = A00("FRIEND_LIST", 10);
        Pi2 pi2A0012 = A00("FRIEND_REQUEST_REJECTED", 11);
        Pi2 pi2A0013 = A00("FRX", 12);
        Pi2 pi2A0014 = A00("GRAPH_API", 13);
        Pi2 pi2A0015 = A00("GROUP_FOLLOWER_LIST", 14);
        Pi2 pi2A0016 = A00("GROUP_FOLLOWING_LIST", 15);
        Pi2 pi2A0017 = A00("GROUP_FOLLOW_LIST", 16);
        Pi2 pi2A0018 = A00("HUDDLE", 17);
        Pi2 pi2A0019 = A00("INSTAGRAM_PROACTIVE_WARNING", 18);
        Pi2 pi2A0020 = A00("INSTAGRAM_STORIES", 19);
        Pi2 pi2A0021 = A00("INTERNAL_TOOL", 20);
        Pi2 pi2A0022 = A00("LIVE_VIDEO", 21);
        Pi2 pi2A0023 = A00("LOCAL_COMMUNITIES", 22);
        Pi2 pi2A0024 = A00("MARKETPLACE", 23);
        Pi2 pi2A0025 = A00("MENTORSHIP", 24);
        Pi2 pi2A0026 = A00("MESSENGER", 25);
        Pi2 pi2A0027 = A00("MESSENGER_FACEWEB", 26);
        Pi2 pi2A0028 = A00("MESSENGER_FOR_BUSINESS", 27);
        Pi2 pi2A0029 = A00("MIGRATION_JOB", 28);
        Pi2 pi2A0030 = A00("NFX", 29);
        Pi2 pi2A0031 = A00("NOTIFICATIONS", 30);
        Pi2 pi2A0032 = A00("PLATFORM_TOOL", 31);
        Pi2 pi2A0033 = A00("PRIVACY_CENTER", 32);
        Pi2 pi2A0034 = A00("PRIVACY_INSIGHTS", 33);
        Pi2 pi2A0035 = A00("PRIVACY_NATIVE_BLOCKING", 34);
        Pi2 pi2A0036 = A00("PRIVACY_SETTINGS_PAGE", 35);
        Pi2 pi2A0037 = A00("PROFILE", 36);
        Pi2 pi2A0038 = A00("SEV_RECOVERY_BACKFILL", 37);
        Pi2 pi2A0039 = A00("SOAP_BLOCK_PROPAGATION", 38);
        Pi2 pi2A0040 = A00("SRT_ABUSE_PREVENTION", 39);
        Pi2 pi2A0041 = A00("SUPPORT_INBOX", 40);
        Pi2 pi2A0042 = A00("SYNC_GROUP_BLOCK_TO_PROFILE", 41);
        Pi2 pi2A0043 = A00("SYNC_PAGE_BLOCK_TO_PROFILE", 42);
        Pi2 pi2A0044 = A00("TEST", 43);
        Pi2 pi2A0045 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 44);
        A01 = pi2A0045;
        Pi2[] pi2Arr = new Pi2[49];
        System.arraycopy(new Pi2[]{pi2A0028, pi2A0029, pi2A0030, pi2A0031, pi2A0032, pi2A0033, pi2A0034, pi2A0035, pi2A0036, pi2A0037, pi2A0038, pi2A0039, pi2A0040, pi2A0041, pi2A0042, pi2A0043, pi2A0044, pi2A0045, A00("USF_FB_SETTINGS", 45), A00("VALIDATION", 46), A00("VOLUNTEERING", 47), A00("WHITEHAT_FBDL", 48)}, C18O.A1X(new Pi2[]{pi2A00, pi2A002, pi2A003, pi2A004, pi2A005, pi2A006, pi2A007, pi2A008, pi2A009, pi2A0010, pi2A0011, pi2A0012, pi2A0013, pi2A0014, pi2A0015, pi2A0016, pi2A0017, pi2A0018, pi2A0019, pi2A0020, pi2A0021, pi2A0022, pi2A0023, pi2A0024, pi2A0025, pi2A0026, pi2A0027}, pi2Arr) ? 1 : 0, pi2Arr, 27, 22);
        A00 = pi2Arr;
    }

    public Pi2(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static Pi2 A00(String str, int i) {
        return new Pi2(str, i, str);
    }

    public static Pi2 valueOf(String str) {
        return (Pi2) Enum.valueOf(Pi2.class, str);
    }

    public static Pi2[] values() {
        return (Pi2[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
