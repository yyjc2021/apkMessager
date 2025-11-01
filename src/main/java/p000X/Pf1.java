package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pf1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pf1[] A01;
    public static final Pf1 A02;
    public static final Pf1 A03;
    public static final Pf1 A04;
    public static final Pf1 A05;
    public static final Pf1 A06;
    public static final Pf1 A07;
    public static final Pf1 A08;
    public static final Pf1 A09;
    public static final Pf1 A0A;
    public static final Pf1 A0B;
    public static final Pf1 A0C;
    public static final Pf1 A0D;
    public static final Pf1 A0E;
    public static final Pf1 A0F;
    public static final Pf1 A0G;
    public static final Pf1 A0H;
    public static final Pf1 A0I;
    public static final Pf1 A0J;
    public static final Pf1 A0K;
    public static final Pf1 A0L;
    public static final Pf1 A0M;
    public static final Pf1 A0N;
    public static final Pf1 A0O;

    static {
        Pf1 pf1 = new Pf1(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A0O = pf1;
        Pf1 pf12 = new Pf1("NEWSFEED_MEDIA_POST", 1);
        A0G = pf12;
        Pf1 pf13 = new Pf1("NEWSFEED_LINK_POST", 2);
        A0F = pf13;
        Pf1 pf14 = new Pf1("NEWSFEED_LINK_ONLY", 3);
        A0E = pf14;
        Pf1 pf15 = new Pf1("NEWSFEED_TEXT_POST", 4);
        A0H = pf15;
        Pf1 pf16 = new Pf1("GOODWILL_SINGLE_PHOTO_OWNED", 5);
        A08 = pf16;
        Pf1 pf17 = new Pf1("GOODWILL_SINGLE_PHOTO_UNOWNED", 6);
        A09 = pf17;
        Pf1 pf18 = new Pf1("GOODWILL_RESHARE_OWNED", 7);
        A04 = pf18;
        Pf1 pf19 = new Pf1("GOODWILL_RESHARE_OWNED_NO_CAPTION", 8);
        A05 = pf19;
        Pf1 pf110 = new Pf1("GOODWILL_RESHARE_UNOWNED", 9);
        A06 = pf110;
        Pf1 pf111 = new Pf1("GOODWILL_RESHARE_UNOWNED_NO_CAPTION", 10);
        A07 = pf111;
        Pf1 pf112 = new Pf1("GOODWILL_MULTI_PHOTO_OWNED", 11);
        A02 = pf112;
        Pf1 pf113 = new Pf1("GOODWILL_MULTI_PHOTO_UNOWNED", 12);
        A03 = pf113;
        Pf1 pf114 = new Pf1("GOODWILL_VIDEO_OWNED", 13);
        A0C = pf114;
        Pf1 pf115 = new Pf1("GOODWILL_VIDEO_UNOWNED", 14);
        A0D = pf115;
        Pf1 pf116 = new Pf1("STORY_SINGLE_PHOTO", 15);
        A0M = pf116;
        Pf1 pf117 = new Pf1("STORY_SINGLE_VIDEO", 16);
        A0N = pf117;
        Pf1 pf118 = new Pf1("STORY_MEMORIES_RESHARE", 17);
        A0L = pf118;
        Pf1 pf119 = new Pf1("GOODWILL_STATUS_UPDATE", 18);
        A0A = pf119;
        Pf1 pf120 = new Pf1("GOODWILL_STATUS_UPDATE_UNOWNED", 19);
        A0B = pf120;
        Pf1 pf121 = new Pf1("STORY_CONTRIBUTION", 20);
        A0J = pf121;
        Pf1 pf122 = new Pf1("STORY_IMMERSIVE", 21);
        A0K = pf122;
        Pf1 pf123 = new Pf1("REELS", 22);
        A0I = pf123;
        Pf1[] pf1Arr = {pf1, pf12, pf13, pf14, pf15, pf16, pf17, pf18, pf19, pf110, pf111, pf112, pf113, pf114, pf115, pf116, pf117, pf118, pf119, pf120, pf121, pf122, pf123};
        A01 = pf1Arr;
        A00 = AbstractC269016z.A00(pf1Arr);
    }

    public Pf1(String str, int i) {
    }

    public static Pf1 valueOf(String str) {
        return (Pf1) Enum.valueOf(Pf1.class, str);
    }

    public static Pf1[] values() {
        return (Pf1[]) A01.clone();
    }
}
