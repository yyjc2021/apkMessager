package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PhS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PhS[] A01;
    public static final PhS A02;
    public static final PhS A03;
    public static final PhS A04;
    public static final PhS A05;
    public static final PhS A06;
    public static final PhS A07;
    public static final PhS A08;
    public static final PhS A09;
    public static final PhS A0A;
    public static final PhS A0B;
    public static final PhS A0C;
    public static final PhS A0D;
    public static final PhS A0E;
    public static final PhS A0F;
    public static final PhS A0G;
    public static final PhS A0H;
    public static final PhS A0I;
    public static final PhS A0J;
    public static final PhS A0K;
    public static final PhS A0L;
    public static final PhS A0M;
    public static final PhS A0N;
    public static final PhS A0O;
    public static final PhS A0P;
    public static final PhS A0Q;
    public static final PhS A0R;
    public static final PhS A0S;
    public static final PhS A0T;
    public static final PhS A0U;
    public static final PhS A0V;
    public static final PhS A0W;
    public static final PhS A0X;
    public static final PhS A0Y;

    static {
        PhS phSA00 = A00("AB_TEST", 0);
        A02 = phSA00;
        PhS phSA002 = A00("ASPECT_RATIO", 1);
        A03 = phSA002;
        PhS phSA003 = A00("ASPECT_RATIO_TOLERANCE", 2);
        A04 = phSA003;
        PhS phSA004 = A00("AUDIENCE", 3);
        A05 = phSA004;
        PhS phSA005 = A00("CAPTION_TOO_LONG", 4);
        A06 = phSA005;
        PhS phSA006 = A00("COLLECTIBLE", 5);
        A07 = phSA006;
        PhS phSA007 = A00("EARLY_ACCESS", 6);
        A08 = phSA007;
        PhS phSA008 = A00("FEED_ATTACHMENT_TYPE", 7);
        A09 = phSA008;
        PhS phSA009 = A00("FOOTER_ATTACHMENT", 8);
        A0A = phSA009;
        PhS phSA0010 = A00("GRAPHQL_OR_OTHER_TYPES", 9);
        A0B = phSA0010;
        PhS phSA0011 = A00("GROUPS", 10);
        A0C = phSA0011;
        PhS phSA0012 = A00("HEADER_ATTACHMENT", 11);
        A0D = phSA0012;
        PhS phSA0013 = A00("IN_REMIX_MODE", 12);
        A0E = phSA0013;
        PhS phSA0014 = A00("LOCATION", 13);
        A0F = phSA0014;
        PhS phSA0015 = A00("MEDIA_COUNT_MAX", 14);
        A0G = phSA0015;
        PhS phSA0016 = A00("MEDIA_COUNT_MIN", 15);
        A0H = phSA0016;
        PhS phSA0017 = A00("MEDIA_LENGTH", 16);
        A0I = phSA0017;
        PhS phSA0018 = A00("MISSING_CONFIG", 17);
        A0J = phSA0018;
        PhS phSA0019 = A00("MULTI_MEDIA", 18);
        A0K = phSA0019;
        PhS phSA0020 = A00("MULTI_PHOTO", 19);
        A0L = phSA0020;
        PhS phSA0021 = A00("MULTI_VIDEO", 20);
        A0M = phSA0021;
        PhS phSA0022 = A00("MUSIC_TRACK", 21);
        A0N = phSA0022;
        PhS phSA0023 = A00("NO_CONTENT", 22);
        A0P = phSA0023;
        PhS phSA0024 = A00("NO_MEDIA", 23);
        A0Q = phSA0024;
        PhS phSA0025 = A00("NONE", 24);
        A0O = phSA0025;
        PhS phSA0026 = A00("POST_TEXT", 25);
        A0R = phSA0026;
        PhS phSA0027 = A00("REEL_TEMPLATE_OWNER_NO_XSU_CONSENT", 26);
        A0S = phSA0027;
        PhS phSA0028 = A00("REUSE_ORIGINAL_AUDIO", 27);
        A0T = phSA0028;
        PhS phSA0029 = A00("SCHEDULED_POST", 28);
        A0U = phSA0029;
        PhS phSA0030 = A00("SINGLE_PHOTO", 29);
        A0V = phSA0030;
        PhS phSA0031 = A00("SINGLE_VIDEO", 30);
        A0W = phSA0031;
        PhS phSA0032 = A00("UEG_DATA", 31);
        A0X = phSA0032;
        PhS phSA0033 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 32);
        A0Y = phSA0033;
        PhS[] phSArr = new PhS[33];
        System.arraycopy(new PhS[]{phSA0028, phSA0029, phSA0030, phSA0031, phSA0032, phSA0033}, C18O.A1X(new PhS[]{phSA00, phSA002, phSA003, phSA004, phSA005, phSA006, phSA007, phSA008, phSA009, phSA0010, phSA0011, phSA0012, phSA0013, phSA0014, phSA0015, phSA0016, phSA0017, phSA0018, phSA0019, phSA0020, phSA0021, phSA0022, phSA0023, phSA0024, phSA0025, phSA0026, phSA0027}, phSArr) ? 1 : 0, phSArr, 27, 6);
        A01 = phSArr;
        A00 = AbstractC269016z.A00(phSArr);
    }

    public PhS(String str, int i) {
    }

    public static PhS A00(String str, int i) {
        return new PhS(str, i);
    }

    public static PhS valueOf(String str) {
        return (PhS) Enum.valueOf(PhS.class, str);
    }

    public static PhS[] values() {
        return (PhS[]) A01.clone();
    }
}
