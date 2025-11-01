package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39950IxX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39950IxX[] A01;
    public static final EnumC39950IxX A02;
    public static final EnumC39950IxX A03;
    public static final EnumC39950IxX A04;
    public final float cornerRadiusDip;
    public final int heightDip;
    public final int horizontalPaddingDip;
    public final EnumC40079Izt iconSize;
    public final int verticalPaddingDip;

    static {
        EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_12;
        EnumC39950IxX enumC39950IxX = new EnumC39950IxX(enumC40079Izt, "SMALL", 4.0f, 0, 4, 3, 16);
        A04 = enumC39950IxX;
        EnumC39950IxX enumC39950IxX2 = new EnumC39950IxX(enumC40079Izt, "MEDIUM", 6.0f, 1, 4, 3, 20);
        A03 = enumC39950IxX2;
        EnumC39950IxX enumC39950IxX3 = new EnumC39950IxX(EnumC40079Izt.SIZE_16, "LARGE", 6.0f, 2, 8, 4, 24);
        A02 = enumC39950IxX3;
        EnumC39950IxX[] enumC39950IxXArr = {enumC39950IxX, enumC39950IxX2, enumC39950IxX3};
        A01 = enumC39950IxXArr;
        A00 = AbstractC269016z.A00(enumC39950IxXArr);
    }

    public EnumC39950IxX(EnumC40079Izt enumC40079Izt, String str, float f, int i, int i2, int i3, int i4) {
        this.horizontalPaddingDip = i2;
        this.verticalPaddingDip = i3;
        this.cornerRadiusDip = f;
        this.heightDip = i4;
        this.iconSize = enumC40079Izt;
    }

    public static EnumC39950IxX valueOf(String str) {
        return (EnumC39950IxX) Enum.valueOf(EnumC39950IxX.class, str);
    }

    public static EnumC39950IxX[] values() {
        return (EnumC39950IxX[]) A01.clone();
    }
}
