package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MI8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI8[] A01;
    public static final MI8 A02;
    public static final MI8 A03;
    public static final MI8 A04;
    public static final MI8 A05;
    public static final MI8 A06;
    public static final MI8 A07;
    public static final MI8 A08;
    public static final MI8 A09;
    public static final MI8 A0A;
    public static final MI8 A0B;
    public static final MI8 A0C;
    public static final MI8 A0D;
    public static final MI8 A0E;
    public static final MI8 A0F;
    public static final MI8 A0G;
    public static final MI8 A0H;
    public final EnumC46652MKe interactionSource;
    public final EnumC46665MKr surface;

    static {
        EnumC46652MKe enumC46652MKe = EnumC46652MKe.OTHER;
        MI8 mi8 = new MI8(enumC46652MKe, EnumC46665MKr.A01, "FB_BOOKMARK", 0);
        A02 = mi8;
        MI8 mi82 = new MI8(enumC46652MKe, EnumC46665MKr.A02, "FB_BOOKMARK_QP", 1);
        A03 = mi82;
        MI8 mi83 = new MI8(EnumC46652MKe.META_AI_CHAT, EnumC46665MKr.A0C, "MSGR_THREAD_HEADER_SUBTITLE", 2);
        A0E = mi83;
        EnumC46652MKe enumC46652MKe2 = EnumC46652MKe.THREAD_INFO;
        MI8 mi84 = new MI8(enumC46652MKe2, EnumC46665MKr.A0E, "MSGR_THREAD_INFO_SUBTITLE", 3);
        A0G = mi84;
        MI8 mi85 = new MI8(enumC46652MKe2, EnumC46665MKr.A0D, "MSGR_THREAD_INFO", 4);
        A0F = mi85;
        MI8 mi86 = new MI8(EnumC46652MKe.MUSTACHE_UPSELL, EnumC46665MKr.A0B, "MSGR_CONTEXTUAL_IMAGINE_MUSTACHE_UPSELL", 5);
        A0D = mi86;
        MI8 mi87 = new MI8(EnumC46652MKe.IMAGINE_INTENT_SHEET, EnumC46665MKr.A05, "FB_IMAGINE_INTENT_SHEET_CONTEXTUAL_UPSELL", 6);
        A07 = mi87;
        EnumC46652MKe enumC46652MKe3 = EnumC46652MKe.REEL;
        MI8 mi88 = new MI8(enumC46652MKe3, EnumC46665MKr.A06, "FB_REEL_DIRECT_SHARE", 7);
        A09 = mi88;
        EnumC46652MKe enumC46652MKe4 = EnumC46652MKe.STORY;
        MI8 mi89 = new MI8(enumC46652MKe4, EnumC46665MKr.A08, "FB_STORY_DIRECT_SHARE", 8);
        A0B = mi89;
        MI8 mi810 = new MI8(enumC46652MKe3, EnumC46665MKr.A07, "FB_REEL_RESHARE", 9);
        A0A = mi810;
        MI8 mi811 = new MI8(enumC46652MKe4, EnumC46665MKr.A09, "FB_STORY_RESHARE", 10);
        A0C = mi811;
        MI8 mi812 = new MI8(enumC46652MKe, EnumC46665MKr.A03, "FB_CONCORD_RIFU", 11);
        A05 = mi812;
        MI8 mi813 = new MI8(enumC46652MKe, EnumC46665MKr.A04, "FB_CONCORD_RIFU_RETENTION", 12);
        A06 = mi813;
        MI8 mi814 = new MI8(enumC46652MKe, EnumC46665MKr.A0A, "FB_C50_FRIEND_JOIN_NOTIFICATION", 13);
        A04 = mi814;
        MI8 mi815 = new MI8(enumC46652MKe, EnumC46665MKr.A0G, "FB_MESSENGER_PROMOTIONAL_MESSAGE", 14);
        A08 = mi815;
        MI8 mi816 = new MI8(enumC46652MKe, EnumC46665MKr.A0F, "OTHER", 15);
        A0H = mi816;
        MI8[] mi8Arr = {mi8, mi82, mi83, mi84, mi85, mi86, mi87, mi88, mi89, mi810, mi811, mi812, mi813, mi814, mi815, mi816};
        A01 = mi8Arr;
        A00 = AbstractC269016z.A00(mi8Arr);
    }

    public MI8(EnumC46652MKe enumC46652MKe, EnumC46665MKr enumC46665MKr, String str, int i) {
        this.interactionSource = enumC46652MKe;
        this.surface = enumC46665MKr;
    }

    public static MI8 valueOf(String str) {
        return (MI8) Enum.valueOf(MI8.class, str);
    }

    public static MI8[] values() {
        return (MI8[]) A01.clone();
    }
}
