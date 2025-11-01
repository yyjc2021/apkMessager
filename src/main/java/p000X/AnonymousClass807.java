package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.807, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass807 implements InterfaceC22144AgU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ AnonymousClass807[] A01;
    public static final AnonymousClass807 A02;
    public static final AnonymousClass807 A03;
    public static final AnonymousClass807 A04;
    public static final AnonymousClass807 A05;
    public static final AnonymousClass807 A06;
    public static final AnonymousClass807 A07;
    public static final AnonymousClass807 A08;
    public static final AnonymousClass807 A09;
    public static final AnonymousClass807 A0A;
    public static final AnonymousClass807 A0B;
    public static final AnonymousClass807 A0C;
    public static final AnonymousClass807 A0D;
    public static final AnonymousClass807 A0E;
    public static final AnonymousClass807 A0F;
    public static final AnonymousClass807 A0G;
    public static final AnonymousClass807 A0H;
    public static final AnonymousClass807 A0I;
    public static final AnonymousClass807 A0J;
    public final String soundName;
    public final float volume;

    static {
        AnonymousClass807 anonymousClass807 = new AnonymousClass807("OUTGOING_STICKER_MESSAGE", "outgoing_sticker_message", 1.0f, 0);
        A0G = anonymousClass807;
        AnonymousClass807 anonymousClass8072 = new AnonymousClass807("SEND", "send", 1.0f, 1);
        A0H = anonymousClass8072;
        AnonymousClass807 anonymousClass8073 = new AnonymousClass807("HOT_LIKE_GROWING", "hot_like_growing", 0.09f, 2);
        A09 = anonymousClass8073;
        AnonymousClass807 anonymousClass8074 = new AnonymousClass807("HOT_LIKE_SMALL", "hot_like_small", 0.2f, 3);
        A0C = anonymousClass8074;
        AnonymousClass807 anonymousClass8075 = new AnonymousClass807("HOT_LIKE_MEDIUM", "hot_like_medium", 0.2f, 4);
        A0B = anonymousClass8075;
        AnonymousClass807 anonymousClass8076 = new AnonymousClass807("HOT_LIKE_LARGE", "hot_like_large", 0.25f, 5);
        A0A = anonymousClass8076;
        AnonymousClass807 anonymousClass8077 = new AnonymousClass807("HOT_LIKE_TIMEOUT", "hot_like_timeout", 0.25f, 6);
        A0D = anonymousClass8077;
        AnonymousClass807 anonymousClass8078 = new AnonymousClass807("HOT_LIKE_CANCEL", "hot_like_cancel", 0.15f, 7);
        A08 = anonymousClass8078;
        AnonymousClass807 anonymousClass8079 = new AnonymousClass807("AUDIO_CLIP_START", "audio_clip_start", 1.0f, 8);
        A03 = anonymousClass8079;
        AnonymousClass807 anonymousClass80710 = new AnonymousClass807("AUDIO_CLIP_SEND", "audio_clip_send", 1.0f, 9);
        A02 = anonymousClass80710;
        AnonymousClass807 anonymousClass80711 = new AnonymousClass807("VOICE_CLIP_TIMEOUT", "voice_clip_timeout", 1.0f, 10);
        A0J = anonymousClass80711;
        AnonymousClass807 anonymousClass80712 = new AnonymousClass807("CLIP_CANCEL", "clip_cancel", 1.0f, 11);
        A04 = anonymousClass80712;
        AnonymousClass807 anonymousClass80713 = new AnonymousClass807("COMPOSER_TAB_SELECTED", "composer_tab_selected", 1.0f, 12);
        A05 = anonymousClass80713;
        AnonymousClass807 anonymousClass80714 = new AnonymousClass807("VIDEO_CLIP_SEND", "video_clip_send", 1.0f, 13);
        A0I = anonymousClass80714;
        AnonymousClass807 anonymousClass80715 = new AnonymousClass807("EPHEMERAL_BUTTON_EVENT_DOWN", "ephemeral_button_event_down", 0.15f, 14);
        A06 = anonymousClass80715;
        AnonymousClass807 anonymousClass80716 = new AnonymousClass807("EPHEMERAL_BUTTON_EVENT_RELEASE", "ephemeral_button_event_release", 0.15f, 15);
        A07 = anonymousClass80716;
        AnonymousClass807 anonymousClass80717 = new AnonymousClass807("META_AI_VOICE_ACTIVE", "meta_ai_voice_active", 1.0f, 16);
        A0E = anonymousClass80717;
        AnonymousClass807 anonymousClass80718 = new AnonymousClass807("META_AI_VOICE_INACTIVE", "meta_ai_voice_inactive", 1.0f, 17);
        A0F = anonymousClass80718;
        AnonymousClass807[] anonymousClass807Arr = {anonymousClass807, anonymousClass8072, anonymousClass8073, anonymousClass8074, anonymousClass8075, anonymousClass8076, anonymousClass8077, anonymousClass8078, anonymousClass8079, anonymousClass80710, anonymousClass80711, anonymousClass80712, anonymousClass80713, anonymousClass80714, anonymousClass80715, anonymousClass80716, anonymousClass80717, anonymousClass80718};
        A01 = anonymousClass807Arr;
        A00 = AbstractC269016z.A00(anonymousClass807Arr);
    }

    public AnonymousClass807(String str, String str2, float f, int i) {
        this.soundName = str2;
        this.volume = f;
    }

    public static AnonymousClass807 valueOf(String str) {
        return (AnonymousClass807) Enum.valueOf(AnonymousClass807.class, str);
    }

    public static AnonymousClass807[] values() {
        return (AnonymousClass807[]) A01.clone();
    }

    @Override // p000X.InterfaceC22144AgU
    public String BEn() {
        return this.soundName;
    }

    @Override // p000X.InterfaceC22144AgU
    public float BOO() {
        return this.volume;
    }
}
