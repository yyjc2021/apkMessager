package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ixa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39953Ixa {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39953Ixa[] A01;
    public static final EnumC39953Ixa A02;
    public static final EnumC39953Ixa A03;
    public static final EnumC39953Ixa A04;
    public final int backgroundColor;
    public final int disabledTextColor;
    public final int disabledbackgroundColor;
    public final int enabledTextColor;
    public final int pressedBackgroundColor;
    public final SX9 textStyle;
    public final int widgetStyleType = 2;

    static {
        SX9 sx9 = SX9.A09;
        EnumC39953Ixa enumC39953Ixa = new EnumC39953Ixa(sx9, "PRIMARY_BUTTON", 0, 7, 35, 9, 10, 9);
        A02 = enumC39953Ixa;
        EnumC39953Ixa enumC39953Ixa2 = new EnumC39953Ixa(SX9.A0A, "PRIMARY_BUTTON_EMPHASIZED", 1, 7, 35, 9, 10, 9);
        A03 = enumC39953Ixa2;
        EnumC39953Ixa enumC39953Ixa3 = new EnumC39953Ixa(sx9, "SECONDARY_BUTTON", 2, 29, 29, 4, 4, 29);
        A04 = enumC39953Ixa3;
        EnumC39953Ixa[] enumC39953IxaArr = {enumC39953Ixa, enumC39953Ixa2, enumC39953Ixa3, new EnumC39953Ixa(sx9, "SECONDARY_SOLID_BUTTON", 3, 0, 35, 47, 11, 47)};
        A01 = enumC39953IxaArr;
        A00 = AbstractC269016z.A00(enumC39953IxaArr);
    }

    public EnumC39953Ixa(SX9 sx9, String str, int i, int i2, int i3, int i4, int i5, int i6) {
        this.textStyle = sx9;
        this.enabledTextColor = i2;
        this.disabledTextColor = i3;
        this.backgroundColor = i4;
        this.pressedBackgroundColor = i5;
        this.disabledbackgroundColor = i6;
    }

    public static EnumC39953Ixa valueOf(String str) {
        return (EnumC39953Ixa) Enum.valueOf(EnumC39953Ixa.class, str);
    }

    public static EnumC39953Ixa[] values() {
        return (EnumC39953Ixa[]) A01.clone();
    }
}
