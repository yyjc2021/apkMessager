package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Phq {
    public static final /* synthetic */ Phq[] A00;
    public static final Phq A01;
    public final String serverValue;

    static {
        Phq phqA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = phqA00;
        Phq phqA002 = A00("ANGRY", 1);
        Phq phqA003 = A00("ATTACHMENT", 2);
        Phq phqA004 = A00("AUTO_EXPAND", 3);
        Phq phqA005 = A00("COMMENT", 4);
        Phq phqA006 = A00("COMMENT_POSTED", 5);
        Phq phqA007 = A00("COMPOSER_POST", 6);
        Phq phqA008 = A00("EVENT_JOIN", 7);
        Phq phqA009 = A00("EVENT_VIEW_PERMALINK", 8);
        Phq phqA0010 = A00("FEED_STORY_INSERT", 9);
        Phq phqA0011 = A00("FEED_STORY_PERMALINK", 10);
        Phq phqA0012 = A00("FOLLOW", 11);
        Phq phqA0013 = A00("GROUP_JOIN", 12);
        Phq phqA0014 = A00("GROUP_LIKE", 13);
        Phq phqA0015 = A00("GROUP_VIEW_PERMALINK", 14);
        Phq phqA0016 = A00("HAHA", 15);
        Phq phqA0017 = A00("HOVER", 16);
        Phq phqA0018 = A00("LIKE", 17);
        Phq phqA0019 = A00("LOVE", 18);
        Phq phqA0020 = A00("MAP_ATTACHMENT_TAP", 19);
        Phq phqA0021 = A00("MISC_ATTACHMENT_CTA_TAP", 20);
        Phq phqA0022 = A00("OUTBOUND_CLICK", 21);
        Phq phqA0023 = A00("PAGE_LIKE", 22);
        Phq phqA0024 = A00("PHOTO_CLICK", 23);
        Phq phqA0025 = A00("PIVOT", 24);
        Phq phqA0026 = A00("REACT", 25);
        Phq phqA0027 = A00("SAD", 26);
        Phq[] phqArr = new Phq[35];
        System.arraycopy(new Phq[]{A00("SALE_POST_CREATION", 27), A00("SAVE", 28), A00("SEND_REQUEST", 29), A00("SHARE", 30), A00("SHOW_INLINE_PIVOT_VIDEOS", 31), A00("TIMELINE_PROFILE_PICTURE_CLICK", 32), A00("VIDEO_PLAY", 33), A00("WOW", 34)}, C18O.A1X(new Phq[]{phqA00, phqA002, phqA003, phqA004, phqA005, phqA006, phqA007, phqA008, phqA009, phqA0010, phqA0011, phqA0012, phqA0013, phqA0014, phqA0015, phqA0016, phqA0017, phqA0018, phqA0019, phqA0020, phqA0021, phqA0022, phqA0023, phqA0024, phqA0025, phqA0026, phqA0027}, phqArr) ? 1 : 0, phqArr, 27, 8);
        A00 = phqArr;
    }

    public Phq(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static Phq A00(String str, int i) {
        return new Phq(str, i, str);
    }

    public static Phq valueOf(String str) {
        return (Phq) Enum.valueOf(Phq.class, str);
    }

    public static Phq[] values() {
        return (Phq[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
