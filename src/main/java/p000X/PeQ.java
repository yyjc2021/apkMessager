package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeQ[] A01;
    public static final PeQ A02;
    public static final PeQ A03;
    public static final PeQ A04;
    public static final PeQ A05;

    static {
        PeQ peQ = new PeQ("SAMPLE_STICKER_IMAGE_FOR_GRADIENT", 0);
        A05 = peQ;
        PeQ peQ2 = new PeQ("PROVIDED_COLORS_FOR_GRADIENT", 1);
        A04 = peQ2;
        PeQ peQ3 = new PeQ("PHOTO_FOR_BACKGROUND_AND_GRADIENT", 2);
        A03 = peQ3;
        PeQ peQ4 = new PeQ("BLURRED_PHOTO_BACKGROUND", 3);
        A02 = peQ4;
        PeQ[] peQArr = {peQ, peQ2, peQ3, peQ4, new PeQ("DEFAULT_STORY_WITH_STICKER_BACKGROUND_GRADIENT", 4)};
        A01 = peQArr;
        A00 = AbstractC269016z.A00(peQArr);
    }

    public PeQ(String str, int i) {
    }

    public static PeQ valueOf(String str) {
        return (PeQ) Enum.valueOf(PeQ.class, str);
    }

    public static PeQ[] values() {
        return (PeQ[]) A01.clone();
    }
}
