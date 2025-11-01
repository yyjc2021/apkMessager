package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52210Pfz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52210Pfz[] A01;
    public static final EnumC52210Pfz A02;
    public static final EnumC52210Pfz A03;
    public static final EnumC52210Pfz A04;
    public static final EnumC52210Pfz A05;
    public static final EnumC52210Pfz A06;
    public static final EnumC52210Pfz A07;
    public static final EnumC52210Pfz A08;
    public static final EnumC52210Pfz A09;
    public static final EnumC52210Pfz A0A;
    public static final EnumC52210Pfz A0B;
    public static final EnumC52210Pfz A0C;
    public final EnumC52157Pdh modelVariant;
    public final String shortName;

    static {
        EnumC52210Pfz enumC52210Pfz = new EnumC52210Pfz(null, "DEFAULT_DUMMY_VALUE", "dummy", 0);
        A03 = enumC52210Pfz;
        EnumC52157Pdh enumC52157Pdh = EnumC52157Pdh.A02;
        EnumC52210Pfz enumC52210Pfz2 = new EnumC52210Pfz(enumC52157Pdh, "EMBEDDING_IMAGE_EMBEDDING", "embed", 1);
        A04 = enumC52210Pfz2;
        EnumC52210Pfz enumC52210Pfz3 = new EnumC52210Pfz(enumC52157Pdh, "ID_SCORE_LIST_IMAGE_SUBTOPICS", "xray", 2);
        A05 = enumC52210Pfz3;
        EnumC52210Pfz enumC52210Pfz4 = new EnumC52210Pfz(null, "CROP_IMAGE_CROP", "crop", 3);
        A02 = enumC52210Pfz4;
        EnumC52157Pdh enumC52157Pdh2 = EnumC52157Pdh.A03;
        EnumC52210Pfz enumC52210Pfz5 = new EnumC52210Pfz(enumC52157Pdh2, "SCENEX_EMBEDDINGS", "sx_embed", 4);
        A07 = enumC52210Pfz5;
        EnumC52210Pfz enumC52210Pfz6 = new EnumC52210Pfz(enumC52157Pdh2, "SCENEX_FB_CONCEPTS_ID_SCORE_LIST", "sx_fbconcepts", 5);
        A08 = enumC52210Pfz6;
        EnumC52210Pfz enumC52210Pfz7 = new EnumC52210Pfz(enumC52157Pdh2, "SCENEX_KEYWORDS_ID_SCORE_LIST", "sx_keywords", 6);
        A09 = enumC52210Pfz7;
        EnumC52210Pfz enumC52210Pfz8 = new EnumC52210Pfz(enumC52157Pdh2, "SCENEX_NUDITY_SCORE", "sx_nudity", 7);
        A0A = enumC52210Pfz8;
        EnumC52210Pfz enumC52210Pfz9 = new EnumC52210Pfz(enumC52157Pdh2, "SCENEX_VIOLENCE_SCORE", "sx_violence", 8);
        A0B = enumC52210Pfz9;
        EnumC52210Pfz enumC52210Pfz10 = new EnumC52210Pfz(enumC52157Pdh2, "SCENEX_XRAY_CONCEPTS_ID_SCORE_LIST", "sx_xray", 9);
        A0C = enumC52210Pfz10;
        EnumC52210Pfz enumC52210Pfz11 = new EnumC52210Pfz(enumC52157Pdh2, "SCENEX_AESTHETIC_SCORE", "sx_aesthetic", 10);
        A06 = enumC52210Pfz11;
        EnumC52210Pfz[] enumC52210PfzArr = {enumC52210Pfz, enumC52210Pfz2, enumC52210Pfz3, enumC52210Pfz4, enumC52210Pfz5, enumC52210Pfz6, enumC52210Pfz7, enumC52210Pfz8, enumC52210Pfz9, enumC52210Pfz10, enumC52210Pfz11, new EnumC52210Pfz(null, "IMAGE_CAPTION_STRING", "caption", 11)};
        A01 = enumC52210PfzArr;
        A00 = AbstractC269016z.A00(enumC52210PfzArr);
    }

    public EnumC52210Pfz(EnumC52157Pdh enumC52157Pdh, String str, String str2, int i) {
        this.shortName = str2;
        this.modelVariant = enumC52157Pdh;
    }

    public static EnumC52210Pfz valueOf(String str) {
        return (EnumC52210Pfz) Enum.valueOf(EnumC52210Pfz.class, str);
    }

    public static EnumC52210Pfz[] values() {
        return (EnumC52210Pfz[]) A01.clone();
    }
}
