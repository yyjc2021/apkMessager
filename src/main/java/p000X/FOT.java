package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* loaded from: classes7.dex */
public final class FOT extends Enum implements AnonymousClass088 {
    public static final /* synthetic */ FOT[] A00;
    public static final FOT A01;
    public static final FOT A02;
    public static final FOT A03;
    public static final FOT A04;
    public static final FOT A05;
    public static final FOT A06;
    public static final FOT A07;
    public static final FOT A08;
    public static final FOT A09;
    public static final FOT A0A;
    public static final FOT A0B;
    public static final FOT A0C;
    public static final FOT A0D;
    public static final FOT A0E;
    public static final FOT A0F;
    public static final FOT A0G;
    public static final FOT A0H;
    public static final FOT A0I;
    public static final FOT A0J;
    public static final FOT A0K;
    public static final FOT A0L;
    public static final FOT A0M;
    public static final FOT A0N;
    public final long mValue;

    static {
        FOT fotA00 = A00("RECENT_THREADS", 0, 0L);
        A0A = fotA00;
        FOT fotA002 = A00("BCF_TOP_THREADS", 1, 1L);
        A02 = fotA002;
        FOT fotA003 = A00("BCF_TOP_CONTACTS", 2, 2L);
        A01 = fotA003;
        FOT fotA004 = A00("IG_CONTACTS", 3, 3L);
        FOT fotA005 = A00("LOCAL_BLENDING", 4, 4L);
        A03 = fotA005;
        FOT fotA006 = A00("LOCAL_CONTACTS", 5, 5L);
        A04 = fotA006;
        FOT fotA007 = A00("LOCAL_GROUPS", 6, 6L);
        A05 = fotA007;
        FOT fotA008 = A00("LOCAL_NON_CONTACT_USERS", 7, 7L);
        A06 = fotA008;
        FOT fotA009 = A00("LOCAL_PAGES", 8, 8L);
        A07 = fotA009;
        FOT fotA0010 = A00("LOCAL_TINCAN", 9, 9L);
        A08 = fotA0010;
        FOT fotA0011 = A00("LOCAL_USERS_GROUPS_BLENDED", 10, 10L);
        FOT fotA0012 = A00("MQTT_BLENDED_RESULTS", 11, 11L);
        FOT fotA0013 = A00("NULL_STATE_INSTAGRAM_FOLLOWINGS", 12, 12L);
        FOT fotA0014 = A00("NULL_STATE_RECENTS", 13, 13L);
        FOT fotA0015 = A00("NULL_STATE_SUGGESTIONS", 14, 14L);
        FOT fotA0016 = A00("QUERY_CACHE", 15, 15L);
        A09 = fotA0016;
        FOT fotA0017 = A00("SERVER_DOUBLE_QUERY1", 16, 16L);
        FOT fotA0018 = A00("SERVER_DOUBLE_QUERY2", 17, 17L);
        FOT fotA0019 = A00("SERVER_ENTITIES_NAMED_DSQ1_CONTACT_AND_GROUP", 18, 18L);
        A0B = fotA0019;
        FOT fotA0020 = A00("SERVER_ENTITIES_NAMED_DSQ1_IG_FOLLOWING", 19, 19L);
        A0C = fotA0020;
        FOT fotA0021 = A00("SERVER_ENTITIES_NAMED_DSQ1_IG_NON_FOLLOWING_LINKED", 20, 20L);
        A0D = fotA0021;
        FOT fotA0022 = A00("SERVER_ENTITIES_NAMED_DSQ1_IG_NON_FOLLOWING_UNLINKED", 21, 21L);
        A0E = fotA0022;
        FOT fotA0023 = A00("SERVER_ENTITIES_NAMED_DSQ1_NON_CONTACT", 22, 22L);
        A0F = fotA0023;
        FOT fotA0024 = A00("SERVER_ENTITIES_NAMED_DSQ1_PAGE_AND_GAME", 23, 23L);
        A0G = fotA0024;
        FOT fotA0025 = A00("SERVER_ENTITIES_NAMED_DSQ2_CONTACT_AND_GROUP", 24, 24L);
        A0H = fotA0025;
        FOT fotA0026 = A00("SERVER_ENTITIES_NAMED_DSQ2_IG_FOLLOWING", 25, 25L);
        A0I = fotA0026;
        FOT fotA0027 = A00("SERVER_ENTITIES_NAMED_DSQ2_IG_NON_FOLLOWING_LINKED", 26, 26L);
        A0J = fotA0027;
        FOT fotA0028 = A00("SERVER_ENTITIES_NAMED_DSQ2_IG_NON_FOLLOWING_UNLINKED", 27, 27L);
        A0K = fotA0028;
        FOT fotA0029 = A00("SERVER_ENTITIES_NAMED_DSQ2_NON_CONTACT", 28, 28L);
        A0L = fotA0029;
        FOT fotA0030 = A00("SERVER_ENTITIES_NAMED_DSQ2_PAGE_AND_GAME", 29, 29L);
        A0M = fotA0030;
        FOT fotA0031 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 30, 30L);
        A0N = fotA0031;
        FOT[] fotArr = new FOT[32];
        ECH.A1X(new FOT[]{fotA0028, fotA0029, fotA0030, fotA0031, A00("MESSENGER_BLENDED_KEYPRESS", 31, 31L)}, C18O.A1X(new FOT[]{fotA00, fotA002, fotA003, fotA004, fotA005, fotA006, fotA007, fotA008, fotA009, fotA0010, fotA0011, fotA0012, fotA0013, fotA0014, fotA0015, fotA0016, fotA0017, fotA0018, fotA0019, fotA0020, fotA0021, fotA0022, fotA0023, fotA0024, fotA0025, fotA0026, fotA0027}, fotArr) ? 1 : 0, fotArr);
        A00 = fotArr;
    }

    public FOT(String str, int i, long j) {
        super(str, i);
        this.mValue = j;
    }

    public static FOT A00(String str, int i, long j) {
        return new FOT(str, i, j);
    }

    public static FOT valueOf(String str) {
        return (FOT) Enum.valueOf(FOT.class, str);
    }

    public static FOT[] values() {
        return (FOT[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
