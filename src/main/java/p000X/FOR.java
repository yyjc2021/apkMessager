package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FOR implements AnonymousClass088 {
    public static final /* synthetic */ FOR[] A00;
    public static final FOR A01;
    public static final FOR A02;
    public static final FOR A03;
    public static final FOR A04;
    public static final FOR A05;
    public static final FOR A06;
    public static final FOR A07;
    public static final FOR A08;
    public static final FOR A09;
    public static final FOR A0A;
    public static final FOR A0B;
    public static final FOR A0C;
    public static final FOR A0D;
    public final long mValue;

    static {
        FOR forA00 = A00("USER", 0, 0L);
        FOR forA002 = A00("GROUP", 1, 1L);
        FOR forA003 = A00("ACTIVITY", 2, 2L);
        FOR forA004 = A00("NEWCONNECTION", 3, 3L);
        FOR forA005 = A00("CYMK", 4, 4L);
        FOR forA006 = A00("BONFIRE", 5, 5L);
        FOR forA007 = A00("BONFIRE_FRIEND_REQUEST", 6, 6L);
        FOR forA008 = A00("START_BONFIRE", 7, 7L);
        FOR forA009 = A00("ROOM", 8, 8L);
        FOR forA0010 = A00("CONTACT", 9, 11L);
        A03 = forA0010;
        FOR forA0011 = A00("NON_CONTACT", 10, 12L);
        FOR forA0012 = A00("XAC_CONTACT", 11, 13L);
        FOR forA0013 = A00("XAC_NON_CONTACT", 12, 14L);
        FOR forA0014 = A00("XAC_GROUP", 13, 15L);
        FOR forA0015 = A00("OTHER", 14, 16L);
        FOR forA0016 = A00("PAGE", 15, 17L);
        FOR forA0017 = A00("MARKETPLACE", 16, 18L);
        FOR forA0018 = A00("COMMUNITY_CHAT", 17, 19L);
        A02 = forA0018;
        FOR forA0019 = A00("EDIT_STATUS", 18, 20L);
        FOR forA0020 = A00("CREATE_STATUS", 19, 21L);
        FOR forA0021 = A00("COMMUNITY", 20, 22L);
        A01 = forA0021;
        FOR forA0022 = A00("SEE_MORE_BUTTON", 21, 23L);
        A07 = forA0022;
        FOR forA0023 = A00("SEE_MORE_COMMUNITY_CHAT", 22, 24L);
        A09 = forA0023;
        FOR forA0024 = A00("CREATE_NOTE", 23, 25L);
        A04 = forA0024;
        FOR forA0025 = A00("FRIEND_WITH_NOTE", 24, 26L);
        A05 = forA0025;
        FOR forA0026 = A00("SEE_ALL_ACTIVE", 25, 27L);
        FOR forA0027 = A00("SEE_ALL_ACTIVE_CONTACT", 26, 28L);
        FOR forA0028 = A00("JOINED_COMMUNITY_CHAT", 27, 29L);
        A06 = forA0028;
        FOR forA0029 = A00("UNJOINED_COMMUNITY_CHAT", 28, 30L);
        FOR forA0030 = A00("SEE_MORE_JOINED_COMMUNITY_CAT", 29, 31L);
        A0A = forA0030;
        FOR forA0031 = A00("SEE_MORE_UNJOINED_COMMUNITY_CAT", 30, 32L);
        A0B = forA0031;
        FOR forA0032 = A00("SEE_MORE_COMMUNITY", 31, 33L);
        A08 = forA0032;
        FOR forA0033 = A00("PUBLIC_CHANNEL", 32, 34L);
        FOR forA0034 = A00("UNJOINED_CHAT_IN_JOINED_COMMUNITY", 33, 36L);
        A0C = forA0034;
        FOR forA0035 = A00("UNJOINED_CHAT_IN_UNJOINED_COMMUNITY", 34, 37L);
        A0D = forA0035;
        FOR[] forArr = new FOR[40];
        System.arraycopy(new FOR[]{forA0028, forA0029, forA0030, forA0031, forA0032, forA0033, forA0034, forA0035, A00("STORY", 35, 9L), A00("USER_WITH_STORY", 36, 10L), A00("SELF_STORY", 37, 35L), A00("NOTE_AND_STORY", 38, 38L), A00("CREATE_STORY", 39, 39L)}, C18O.A1X(new FOR[]{forA00, forA002, forA003, forA004, forA005, forA006, forA007, forA008, forA009, forA0010, forA0011, forA0012, forA0013, forA0014, forA0015, forA0016, forA0017, forA0018, forA0019, forA0020, forA0021, forA0022, forA0023, forA0024, forA0025, forA0026, forA0027}, forArr) ? 1 : 0, forArr, 27, 13);
        A00 = forArr;
    }

    public FOR(String str, int i, long j) {
        this.mValue = j;
    }

    public static FOR A00(String str, int i, long j) {
        return new FOR(str, i, j);
    }

    public static FOR valueOf(String str) {
        return (FOR) Enum.valueOf(FOR.class, str);
    }

    public static FOR[] values() {
        return (FOR[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
