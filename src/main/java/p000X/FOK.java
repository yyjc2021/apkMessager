package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FOK implements AnonymousClass088 {
    public static final /* synthetic */ FOK[] A00;
    public static final FOK A01;
    public final long mValue;

    static {
        FOK fokA00 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0L);
        A01 = fokA00;
        FOK fokA002 = A00("MESSENGER_DIRECT_THREAD_DETAILS", 1, 1L);
        FOK fokA003 = A00("MESSENGER_GROUP_THREAD_DETAILS", 2, 2L);
        FOK fokA004 = A00("MESSENGER_ENCRYPTED_THREAD", 3, 3L);
        FOK fokA005 = A00("MESSENGER_P2B_DIRECT_THREAD_DETAILS", 4, 4L);
        FOK fokA006 = A00("MESSENGER_THREAD", 5, 5L);
        FOK fokA007 = A00("MESSENGER_INBOX_AD", 6, 6L);
        FOK fokA008 = A00("MESSENGER_STORY_AD", 7, 7L);
        FOK fokA009 = A00("MESSENGER_SPONSORED_MESSAGE", 8, 8L);
        FOK fokA0010 = A00("MESSENGER_STORY_VIEWER", 9, 9L);
        FOK fokA0011 = A00("MARKETPLACE_RATE_SELLER", 10, 10L);
        FOK fokA0012 = A00("MARKETPLACE_RATE_BUYER", 11, 11L);
        FOK fokA0013 = A00("MARKETPLACE_C2C_TRANSACTION_SURVEY", 12, 12L);
        FOK fokA0014 = A00("MARKETPLACE_SCALED_RATE_SELLER", 13, 13L);
        FOK fokA0015 = A00("MARKETPLACE_SCALED_RATE_BUYER", 14, 14L);
        FOK fokA0016 = A00("MESSENGER_DIRECT_THREAD_MESSAGE_REQUEST", 15, 15L);
        FOK fokA0017 = A00("MESSENGER_GROUP_THREAD_MESSAGE_REQUEST", 16, 16L);
        FOK fokA0018 = A00("MESSENGER_DIRECT_THREAD_FILTERED_REQUEST", 17, 17L);
        FOK fokA0019 = A00("MESSENGER_GROUP_THREAD_FILTERED_REQUEST", 18, 18L);
        FOK fokA0020 = A00("MESSENGER_P2B_DIRECT_THREAD", 19, 19L);
        FOK fokA0021 = A00("MESSENGER_EMPTY_DIRECT_THREAD", 20, 20L);
        FOK fokA0022 = A00("MARKETPLACE_MESSENGER_REPORT_SELLER", 21, 21L);
        FOK fokA0023 = A00("MARKETPLACE_MESSENGER_REPORT_BUYER", 22, 22L);
        FOK fokA0024 = A00("MESSENGER_RTC_COWATCH", 23, 23L);
        FOK fokA0025 = A00("MESSENGER_ROOM", 24, 24L);
        FOK fokA0026 = A00("MESSENGER_ROOM_LOBBY", 25, 25L);
        FOK fokA0027 = A00("MESSENGER_ROOM_TRAY", 26, 26L);
        FOK[] fokArr = new FOK[42];
        System.arraycopy(new FOK[]{A00("MESSENGER_DISAPPEARING_MODE_THREAD_DETAILS", 27, 27L), A00("IMBE_STORY", 28, 28L), A00("S4MI_STORY", 29, 29L), A00("MESSENGER_DM_THREAD_WITH_EMPTY_DIRECT_THREAD", 30, 30L), A00("MESSENGER_EMPTY_DIRECT_THREAD_WITH_DM_THREAD", 31, 31L), A00("MARKETPLACE_C2C_TRANSACTION_SURVEY_SELECT_BUYER_ONLY", 32, 32L), A00("MESSENGER_RTC_AR_EFFECT", 33, 33L), A00("MESSENGER_ENCRYPTED_DIRECT_THREAD", 34, 34L), A00("MESSENGER_ENCRYPTED_GROUP_THREAD", 35, 35L), A00("MESSENGER_COMMUNITY_MESSAGING_GROUP_THREAD_DETAILS", 36, 36L), A00("MESSENGER_RTC_COWATCH_AD", 37, 37L), A00("MESSENGER_DIRECT_THREAD_WITH_DM", 38, 38L), A00("MESSENGER_B2P_DIRECT_THREAD_DETAILS", 39, 39L), A00("MESSENGER_PROACTIVE_WARNING_WEB_BANNER", 40, 40L), A00("MESSENGER_COMMUNITY_MESSAGING_CHANNEL_LIST", 41, 41L)}, C18O.A1X(new FOK[]{fokA00, fokA002, fokA003, fokA004, fokA005, fokA006, fokA007, fokA008, fokA009, fokA0010, fokA0011, fokA0012, fokA0013, fokA0014, fokA0015, fokA0016, fokA0017, fokA0018, fokA0019, fokA0020, fokA0021, fokA0022, fokA0023, fokA0024, fokA0025, fokA0026, fokA0027}, fokArr) ? 1 : 0, fokArr, 27, 15);
        A00 = fokArr;
    }

    public FOK(String str, int i, long j) {
        this.mValue = j;
    }

    public static FOK A00(String str, int i, long j) {
        return new FOK(str, i, j);
    }

    public static FOK valueOf(String str) {
        return (FOK) Enum.valueOf(FOK.class, str);
    }

    public static FOK[] values() {
        return (FOK[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
