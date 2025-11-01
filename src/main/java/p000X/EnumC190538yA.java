package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC190538yA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC190538yA[] A01;
    public static final EnumC190538yA A02;
    public static final EnumC190538yA A03;
    public static final EnumC190538yA A04;
    public static final EnumC190538yA A05;
    public static final EnumC190538yA A06;
    public final int cardHeightDp;
    public final float cardRotationDeg;
    public final int cardWidthDp;
    public final int cardWithShadowHeightDp;
    public final int cardWithShadowWidthDp;
    public final int cornerRadiusDp;
    public final boolean hasDefaultBorder;
    public final int maxCard;
    public final float offsetPercentage;
    public final int stackWidthDp;
    public final int xmaBottomMarginDp;

    static {
        EnumC190538yA enumC190538yA = new EnumC190538yA("SQUARE", 1.0f, 4.0f, 0, 160, 160, 240, 16, 16, 4, false);
        A05 = enumC190538yA;
        EnumC190538yA enumC190538yA2 = new EnumC190538yA("SMALL_SQUARE", 0.5f, 12.0f, 1, 48, 48, 64, 6, 6, 2, true);
        A04 = enumC190538yA2;
        EnumC190538yA enumC190538yA3 = new EnumC190538yA("MEDIUM_SQUARE", 1.0f, 4.0f, 2, 124, 124, 160, 16, 6, 4, false);
        A02 = enumC190538yA3;
        EnumC190538yA enumC190538yA4 = new EnumC190538yA("SQUARE_V2", 0.6f, 4.0f, 3, 160, 160, 194, 18, 0, 4, false);
        A06 = enumC190538yA4;
        EnumC190538yA enumC190538yA5 = new EnumC190538yA("RECTANGLE", 1.0f, 4.0f, 4, 213, 160, 224, 16, 16, 4, false);
        A03 = enumC190538yA5;
        EnumC190538yA[] enumC190538yAArr = {enumC190538yA, enumC190538yA2, enumC190538yA3, enumC190538yA4, enumC190538yA5};
        A01 = enumC190538yAArr;
        A00 = AbstractC269016z.A00(enumC190538yAArr);
    }

    public EnumC190538yA(String str, float f, float f2, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.cardHeightDp = i2;
        this.cardWidthDp = i3;
        this.stackWidthDp = i4;
        this.cornerRadiusDp = i5;
        this.offsetPercentage = f;
        this.xmaBottomMarginDp = i6;
        this.cardRotationDeg = f2;
        this.maxCard = i7;
        this.hasDefaultBorder = z;
        this.cardWithShadowHeightDp = i2 + 16;
        this.cardWithShadowWidthDp = i3 + 16;
    }

    public static EnumC190538yA valueOf(String str) {
        return (EnumC190538yA) Enum.valueOf(EnumC190538yA.class, str);
    }

    public static EnumC190538yA[] values() {
        return (EnumC190538yA[]) A01.clone();
    }
}
