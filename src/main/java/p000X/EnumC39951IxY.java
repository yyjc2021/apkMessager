package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39951IxY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39951IxY[] A01;
    public static final EnumC39951IxY A02;
    public static final EnumC39951IxY A03;
    public static final EnumC39951IxY A04;
    public static final EnumC39951IxY A05;
    public static final EnumC39951IxY A06;
    public static final EnumC39951IxY A07;
    public static final EnumC39951IxY A08;
    public final EnumC41571rt addOnIconColor;
    public final EnumC41571rt backgroundColor;
    public final EnumC39816IvN overlayType;
    public final EnumC41571rt strokeColor;
    public final EnumC41571rt textColor;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A0I;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A1u;
        EnumC41571rt enumC41571rt3 = EnumC41571rt.A0E;
        EnumC41571rt enumC41571rt4 = EnumC41571rt.A1q;
        EnumC39816IvN enumC39816IvN = EnumC39816IvN.A05;
        EnumC39951IxY enumC39951IxY = new EnumC39951IxY(enumC41571rt, enumC41571rt2, enumC41571rt3, enumC41571rt4, enumC39816IvN, "PRIMARY", 0);
        A02 = enumC39951IxY;
        EnumC39951IxY enumC39951IxY2 = new EnumC39951IxY(enumC41571rt, EnumC41571rt.A20, enumC41571rt3, EnumC41571rt.A1x, enumC39816IvN, "PRIMARY_DEEMPHASIZED", 1);
        A03 = enumC39951IxY2;
        EnumC41571rt enumC41571rt5 = EnumC41571rt.A1J;
        EnumC41571rt enumC41571rt6 = EnumC41571rt.A1Q;
        EnumC41571rt enumC41571rt7 = EnumC41571rt.A1M;
        EnumC39816IvN enumC39816IvN2 = EnumC39816IvN.A06;
        EnumC39951IxY enumC39951IxY3 = new EnumC39951IxY(enumC41571rt5, enumC41571rt6, null, enumC41571rt7, enumC39816IvN2, "PRIMARY_ON_MEDIA", 2);
        A05 = enumC39951IxY3;
        EnumC41571rt enumC41571rt8 = EnumC41571rt.A1I;
        EnumC41571rt enumC41571rt9 = EnumC41571rt.A1P;
        EnumC41571rt enumC41571rt10 = EnumC41571rt.A1L;
        EnumC39816IvN enumC39816IvN3 = EnumC39816IvN.A03;
        EnumC39951IxY enumC39951IxY4 = new EnumC39951IxY(enumC41571rt8, enumC41571rt9, null, enumC41571rt10, enumC39816IvN3, "PRIMARY_ON_COLOR", 3);
        A04 = enumC39951IxY4;
        EnumC39951IxY enumC39951IxY5 = new EnumC39951IxY(EnumC41571rt.A1m, enumC41571rt2, null, enumC41571rt4, enumC39816IvN, "SECONDARY", 4);
        A06 = enumC39951IxY5;
        EnumC39951IxY enumC39951IxY6 = new EnumC39951IxY(EnumC41571rt.A1p, EnumC41571rt.A1w, null, EnumC41571rt.A1s, enumC39816IvN2, "SECONDARY_ON_MEDIA", 5);
        A08 = enumC39951IxY6;
        EnumC39951IxY enumC39951IxY7 = new EnumC39951IxY(EnumC41571rt.A1n, EnumC41571rt.A1v, null, EnumC41571rt.A1r, enumC39816IvN3, "SECONDARY_ON_COLOR", 6);
        A07 = enumC39951IxY7;
        EnumC39951IxY[] enumC39951IxYArr = {enumC39951IxY, enumC39951IxY2, enumC39951IxY3, enumC39951IxY4, enumC39951IxY5, enumC39951IxY6, enumC39951IxY7};
        A01 = enumC39951IxYArr;
        A00 = AbstractC269016z.A00(enumC39951IxYArr);
    }

    public EnumC39951IxY(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3, EnumC41571rt enumC41571rt4, EnumC39816IvN enumC39816IvN, String str, int i) {
        this.backgroundColor = enumC41571rt;
        this.textColor = enumC41571rt2;
        this.strokeColor = enumC41571rt3;
        this.addOnIconColor = enumC41571rt4;
        this.overlayType = enumC39816IvN;
    }

    public static EnumC39951IxY valueOf(String str) {
        return (EnumC39951IxY) Enum.valueOf(EnumC39951IxY.class, str);
    }

    public static EnumC39951IxY[] values() {
        return (EnumC39951IxY[]) A01.clone();
    }
}
