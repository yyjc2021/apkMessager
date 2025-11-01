package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56747SUf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56747SUf[] A01;
    public static final EnumC56747SUf A02;
    public static final EnumC56747SUf A03;
    public static final EnumC56747SUf A04;
    public static final EnumC56747SUf A05;
    public static final EnumC56747SUf A06;
    public static final EnumC56747SUf A07;
    public static final EnumC56747SUf A08;
    public final int value;

    static {
        EnumC56747SUf enumC56747SUf = new EnumC56747SUf("INDEX_MESSAGE_TYPE_0", 0, 0);
        A07 = enumC56747SUf;
        EnumC56747SUf enumC56747SUf2 = new EnumC56747SUf("INDEX_MEDIA_ID_0", 1, 1);
        A03 = enumC56747SUf2;
        EnumC56747SUf enumC56747SUf3 = new EnumC56747SUf("INDEX_MEDIA_ID_1", 2, 2);
        A04 = enumC56747SUf3;
        EnumC56747SUf enumC56747SUf4 = new EnumC56747SUf("INDEX_MEDIA_ID_2", 3, 3);
        A05 = enumC56747SUf4;
        EnumC56747SUf enumC56747SUf5 = new EnumC56747SUf("INDEX_MEDIA_ID_3", 4, 4);
        A06 = enumC56747SUf5;
        EnumC56747SUf enumC56747SUf6 = new EnumC56747SUf("INDEX_CHUNK_INDEX", 5, 5);
        A02 = enumC56747SUf6;
        EnumC56747SUf enumC56747SUf7 = new EnumC56747SUf("INDEX_TOTAL_CHUNK_NUM", 6, 6);
        A08 = enumC56747SUf7;
        EnumC56747SUf[] enumC56747SUfArr = {enumC56747SUf, enumC56747SUf2, enumC56747SUf3, enumC56747SUf4, enumC56747SUf5, enumC56747SUf6, enumC56747SUf7};
        A01 = enumC56747SUfArr;
        A00 = AbstractC269016z.A00(enumC56747SUfArr);
    }

    public EnumC56747SUf(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC56747SUf valueOf(String str) {
        return (EnumC56747SUf) Enum.valueOf(EnumC56747SUf.class, str);
    }

    public static EnumC56747SUf[] values() {
        return (EnumC56747SUf[]) A01.clone();
    }
}
