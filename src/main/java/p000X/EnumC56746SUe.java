package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUe, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56746SUe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56746SUe[] A01;
    public static final EnumC56746SUe A02;
    public static final EnumC56746SUe A03;
    public static final EnumC56746SUe A04;
    public static final EnumC56746SUe A05;
    public static final EnumC56746SUe A06;
    public static final EnumC56746SUe A07;
    public final int value;

    static {
        EnumC56746SUe enumC56746SUe = new EnumC56746SUe("INDEX_MEDIA_ID_0", 0, 0);
        A03 = enumC56746SUe;
        EnumC56746SUe enumC56746SUe2 = new EnumC56746SUe("INDEX_MEDIA_ID_1", 1, 1);
        A04 = enumC56746SUe2;
        EnumC56746SUe enumC56746SUe3 = new EnumC56746SUe("INDEX_MEDIA_ID_2", 2, 2);
        A05 = enumC56746SUe3;
        EnumC56746SUe enumC56746SUe4 = new EnumC56746SUe("INDEX_MEDIA_ID_3", 3, 3);
        A06 = enumC56746SUe4;
        EnumC56746SUe enumC56746SUe5 = new EnumC56746SUe("INDEX_CHUNK_INDEX", 4, 4);
        A02 = enumC56746SUe5;
        EnumC56746SUe enumC56746SUe6 = new EnumC56746SUe("INDEX_TOTAL_CHUNK_NUM", 5, 5);
        A07 = enumC56746SUe6;
        EnumC56746SUe[] enumC56746SUeArr = {enumC56746SUe, enumC56746SUe2, enumC56746SUe3, enumC56746SUe4, enumC56746SUe5, enumC56746SUe6};
        A01 = enumC56746SUeArr;
        A00 = AbstractC269016z.A00(enumC56746SUeArr);
    }

    public EnumC56746SUe(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC56746SUe valueOf(String str) {
        return (EnumC56746SUe) Enum.valueOf(EnumC56746SUe.class, str);
    }

    public static EnumC56746SUe[] values() {
        return (EnumC56746SUe[]) A01.clone();
    }
}
