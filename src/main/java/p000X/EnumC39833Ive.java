package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ive, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39833Ive {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39833Ive[] A01;
    public static final EnumC39833Ive A02;
    public static final EnumC39833Ive A03;
    public static final EnumC39833Ive A04;
    public static final EnumC39833Ive A05;
    public static final EnumC39833Ive A06;
    public static final EnumC39833Ive A07;
    public static final EnumC39833Ive A08;

    static {
        EnumC39833Ive enumC39833Ive = new EnumC39833Ive("TEXT_CHANGE", 0);
        A05 = enumC39833Ive;
        EnumC39833Ive enumC39833Ive2 = new EnumC39833Ive("TEXT_COLOR_CHANGE", 1);
        A06 = enumC39833Ive2;
        EnumC39833Ive enumC39833Ive3 = new EnumC39833Ive("TEXT_FONT_CHANGE", 2);
        A07 = enumC39833Ive3;
        EnumC39833Ive enumC39833Ive4 = new EnumC39833Ive("BACKGROUND_COLOR_CHANGE", 3);
        A03 = enumC39833Ive4;
        EnumC39833Ive enumC39833Ive5 = new EnumC39833Ive("ALIGNMENT_CHANGE", 4);
        A02 = enumC39833Ive5;
        EnumC39833Ive enumC39833Ive6 = new EnumC39833Ive("BACKGROUND_MODE_CHANGE", 5);
        A04 = enumC39833Ive6;
        EnumC39833Ive enumC39833Ive7 = new EnumC39833Ive("TEXT_STYLING_CHANGE", 6);
        A08 = enumC39833Ive7;
        EnumC39833Ive[] enumC39833IveArr = {enumC39833Ive, enumC39833Ive2, enumC39833Ive3, enumC39833Ive4, enumC39833Ive5, enumC39833Ive6, enumC39833Ive7};
        A01 = enumC39833IveArr;
        A00 = AbstractC269016z.A00(enumC39833IveArr);
    }

    public EnumC39833Ive(String str, int i) {
    }

    public static EnumC39833Ive valueOf(String str) {
        return (EnumC39833Ive) Enum.valueOf(EnumC39833Ive.class, str);
    }

    public static EnumC39833Ive[] values() {
        return (EnumC39833Ive[]) A01.clone();
    }
}
