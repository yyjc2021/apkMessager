package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.72M, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72M implements AnonymousClass088 {
    public static final /* synthetic */ C72M[] A00;
    public static final C72M A01;
    public static final C72M A02;
    public static final C72M A03;
    public static final C72M A04;
    public static final C72M A05;
    public static final C72M A06;
    public static final C72M A07;
    public static final C72M A08;
    public static final C72M A09;
    public static final C72M A0A;
    public static final C72M A0B;
    public static final C72M A0C;
    public static final C72M A0D;
    public final long mValue;

    static {
        C72M c72m = new C72M("KEYBOARD", 0, 1L);
        A07 = c72m;
        C72M c72m2 = new C72M("STICKER", 1, 2L);
        C72M c72m3 = new C72M("MEDIA_PICKER", 2, 3L);
        A09 = c72m3;
        C72M c72m4 = new C72M("GIF", 3, 4L);
        C72M c72m5 = new C72M("CAMERA", 4, 5L);
        A02 = c72m5;
        C72M c72m6 = new C72M("PAYMENT", 5, 6L);
        A0B = c72m6;
        C72M c72m7 = new C72M("M_SUGGESTION", 6, 8L);
        C72M c72m8 = new C72M("REPLY", 7, 9L);
        C72M c72m9 = new C72M("QUICK_REPLY", 8, 10L);
        C72M c72m10 = new C72M("MENTION", 9, 11L);
        C72M c72m11 = new C72M("PAGE_MENU", 10, 12L);
        C72M c72m12 = new C72M("AUDIO_CLIP", 11, 13L);
        A01 = c72m12;
        C72M c72m13 = new C72M("EPHEMERAL_TIMER", 12, 14L);
        C72M c72m14 = new C72M("EXTENSION_BAR", 13, 15L);
        C72M c72m15 = new C72M("LOCATION_SHARING", 14, 16L);
        A08 = c72m15;
        C72M c72m16 = new C72M("WELCOME_PAGE", 15, 17L);
        C72M c72m17 = new C72M("MESSAGE_REQUEST", 16, 18L);
        C72M c72m18 = new C72M("POLL_CREATION", 17, 19L);
        A0C = c72m18;
        C72M c72m19 = new C72M("SEND", 18, 20L);
        A0D = c72m19;
        C72M c72m20 = new C72M("HOT_LIKE", 19, 21L);
        A06 = c72m20;
        C72M c72m21 = new C72M("CHEVRON", 20, 22L);
        A03 = c72m21;
        C72M c72m22 = new C72M("MEDIAPASTE", 21, 23L);
        C72M c72m23 = new C72M("SUGGESTED_TAB", 22, 24L);
        C72M c72m24 = new C72M("ROOMS", 23, 25L);
        C72M c72m25 = new C72M("IGNORED_THREAD", 24, 26L);
        C72M c72m26 = new C72M("MORE_DRAWER", 25, 27L);
        A0A = c72m26;
        C72M c72m27 = new C72M("SOUND_BITES", 26, 28L);
        C72M c72m28 = new C72M("MARKETPLACE_COMPOSER_BANNER", 27, 29L);
        C72M c72m29 = new C72M("ATC_DAEMON", 28, 30L);
        C72M c72m30 = new C72M("EVENTS", 29, 31L);
        A04 = c72m30;
        C72M c72m31 = new C72M("ROLL_CALL", 30, 32L);
        C72M c72m32 = new C72M("COMPOSER_PREVIEW", 31, 33L);
        C72M c72m33 = new C72M("AVATAR", 32, 34L);
        C72M c72m34 = new C72M("PUBLIC_CHAT_ICE_BREAKERS", 33, 35L);
        C72M c72m35 = new C72M("ADD_YOURS", 34, 36L);
        C72M c72m36 = new C72M("AI_BOT", 35, 37L);
        C72M c72m37 = new C72M("EDIT", 36, 38L);
        C72M c72m38 = new C72M("PROMPTS", 37, 39L);
        C72M c72m39 = new C72M("FILE_SHARING", 38, 40L);
        A05 = c72m39;
        C72M c72m40 = new C72M("WRITE_WITH_AI", 39, 41L);
        C72M c72m41 = new C72M("EMOJI", 40, 42L);
        C72M c72m42 = new C72M("ENTITY_DETECTION", 41, 43L);
        C72M c72m43 = new C72M("MARKETPLACE_QUICK_REPLY", 42, 44L);
        C72M[] c72mArr = new C72M[43];
        System.arraycopy(new C72M[]{c72m, c72m2, c72m3, c72m4, c72m5, c72m6, c72m7, c72m8, c72m9, c72m10, c72m11, c72m12, c72m13, c72m14, c72m15, c72m16, c72m17, c72m18, c72m19, c72m20, c72m21, c72m22, c72m23, c72m24, c72m25, c72m26, c72m27}, 0, c72mArr, 0, 27);
        System.arraycopy(new C72M[]{c72m28, c72m29, c72m30, c72m31, c72m32, c72m33, c72m34, c72m35, c72m36, c72m37, c72m38, c72m39, c72m40, c72m41, c72m42, c72m43}, 0, c72mArr, 27, 16);
        A00 = c72mArr;
    }

    public C72M(String str, int i, long j) {
        this.mValue = j;
    }

    public static C72M valueOf(String str) {
        return (C72M) Enum.valueOf(C72M.class, str);
    }

    public static C72M[] values() {
        return (C72M[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
