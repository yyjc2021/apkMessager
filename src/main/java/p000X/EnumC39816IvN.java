package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39816IvN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39816IvN[] A01;
    public static final EnumC39816IvN A02;
    public static final EnumC39816IvN A03;
    public static final EnumC39816IvN A04;
    public static final EnumC39816IvN A05;
    public static final EnumC39816IvN A06;

    static {
        EnumC39816IvN enumC39816IvN = new EnumC39816IvN("NON_MEDIA", 0);
        A05 = enumC39816IvN;
        EnumC39816IvN enumC39816IvN2 = new EnumC39816IvN("MEDIA", 1);
        A04 = enumC39816IvN2;
        EnumC39816IvN enumC39816IvN3 = new EnumC39816IvN("NON_MEDIA_ON_MEDIA", 2);
        A06 = enumC39816IvN3;
        EnumC39816IvN enumC39816IvN4 = new EnumC39816IvN("HIGH_CONTRAST", 3);
        A03 = enumC39816IvN4;
        EnumC39816IvN enumC39816IvN5 = new EnumC39816IvN("AREA_PRESSED", 4);
        A02 = enumC39816IvN5;
        EnumC39816IvN[] enumC39816IvNArr = {enumC39816IvN, enumC39816IvN2, enumC39816IvN3, enumC39816IvN4, enumC39816IvN5, new EnumC39816IvN("COLOR", 5)};
        A01 = enumC39816IvNArr;
        A00 = AbstractC269016z.A00(enumC39816IvNArr);
    }

    public EnumC39816IvN(String str, int i) {
    }

    public static EnumC39816IvN valueOf(String str) {
        return (EnumC39816IvN) Enum.valueOf(EnumC39816IvN.class, str);
    }

    public static EnumC39816IvN[] values() {
        return (EnumC39816IvN[]) A01.clone();
    }
}
