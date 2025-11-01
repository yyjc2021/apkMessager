package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.5VO */
/* loaded from: classes4.dex */
public final class C5VO extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C5VO[] A02;
    public static final C5VO A03;
    public static final C5VO A04;
    public static final C5VO A05;
    public static final C5VO A06;
    public static final C5VO A07;
    public static final C5VO A08;
    public static final C5VO A09;
    public static final C5VO A0A;
    public static final C5VO A0B;
    public static final C5VO A0C;
    public static final C5VO A0D;
    public static final C5VO A0E;
    public static final C5VO A0F;
    public static final C5VO A0G;
    public static final C5VO A0H;
    public static final C5VO A0I;
    public final String DBSerialValue;

    static {
        C5VO c5vo = new C5VO("PHOTO", 0, "PHOTO");
        A0G = c5vo;
        C5VO c5vo2 = new C5VO("VIDEO", 1, "VIDEO");
        A0I = c5vo2;
        C5VO c5vo3 = new C5VO("AUDIO", 2, "AUDIO");
        A04 = c5vo3;
        C5VO c5vo4 = new C5VO("FILE", 3, "FILE");
        A0A = c5vo4;
        C5VO c5vo5 = new C5VO("OTHER", 4, "OTHER");
        A0F = c5vo5;
        C5VO c5vo6 = new C5VO("ENCRYPTED_PHOTO", 5, "ENCRYPTED_PHOTO");
        A06 = c5vo6;
        C5VO c5vo7 = new C5VO("ENCRYPTED_AUDIO", 6, "ENCRYPTED_AUDIO");
        A05 = c5vo7;
        C5VO c5vo8 = new C5VO("ENCRYPTED_VIDEO", 7, "ENCRYPTED_VIDEO");
        A07 = c5vo8;
        C5VO c5vo9 = new C5VO("ENT_PHOTO", 8, "ENT_PHOTO");
        A08 = c5vo9;
        C5VO c5vo10 = new C5VO("ENT_VIDEO", 9, "ENT_VIDEO");
        A09 = c5vo10;
        C5VO c5vo11 = new C5VO("ANIMATED_PHOTO", 10, "ANIMATED_PHOTO");
        A03 = c5vo11;
        C5VO c5vo12 = new C5VO("INTEGRITY_PHOTO", 11, "INTEGRITY_PHOTO");
        A0B = c5vo12;
        C5VO c5vo13 = new C5VO("INTEGRITY_VIDEO", 12, "INTEGRITY_VIDEO");
        A0C = c5vo13;
        C5VO c5vo14 = new C5VO("SELFIE_STICKER", 13, "SELFIE_STICKER");
        A0H = c5vo14;
        C5VO c5vo15 = new C5VO("MEMORIES", 14, "MEMORIES");
        A0D = c5vo15;
        C5VO c5vo16 = new C5VO("MUSIC_MEDIA", 15, "MUSIC_MEDIA");
        A0E = c5vo16;
        C5VO[] c5voArr = {c5vo, c5vo2, c5vo3, c5vo4, c5vo5, c5vo6, c5vo7, c5vo8, c5vo9, c5vo10, c5vo11, c5vo12, c5vo13, c5vo14, c5vo15, c5vo16};
        A02 = c5voArr;
        A01 = AbstractC269016z.A00(c5voArr);
        A00 = AnonymousClass016.A01(C5VP.A00);
    }

    public C5VO(String str, int i, String str2) {
        super(str, i);
        this.DBSerialValue = str2;
    }

    public static C5VO valueOf(String str) {
        return (C5VO) Enum.valueOf(C5VO.class, str);
    }

    public static C5VO[] values() {
        return (C5VO[]) A02.clone();
    }
}
