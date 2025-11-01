package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5qD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC122765qD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC122765qD[] A01;
    public static final EnumC122765qD A02;
    public static final EnumC122765qD A03;
    public static final EnumC122765qD A04;
    public static final EnumC122765qD A05;
    public final Integer intValue;

    static {
        EnumC122765qD enumC122765qD = new EnumC122765qD(0, "SINGLE_KEY_CHANGE", 0);
        A04 = enumC122765qD;
        EnumC122765qD enumC122765qD2 = new EnumC122765qD(1, "SINGLE_LOGIN", 1);
        A05 = enumC122765qD2;
        EnumC122765qD enumC122765qD3 = new EnumC122765qD(2, "AGGREGATED_KEY_CHANGE", 2);
        A02 = enumC122765qD3;
        EnumC122765qD enumC122765qD4 = new EnumC122765qD(3, "AGGREGATED_LOGIN", 3);
        A03 = enumC122765qD4;
        EnumC122765qD[] enumC122765qDArr = {enumC122765qD, enumC122765qD2, enumC122765qD3, enumC122765qD4, new EnumC122765qD(4, "AGGREGATED_KEY_CHANGE_AND_LOGIN", 4)};
        A01 = enumC122765qDArr;
        A00 = AbstractC269016z.A00(enumC122765qDArr);
    }

    public EnumC122765qD(Integer num, String str, int i) {
        this.intValue = num;
    }

    public static EnumC122765qD valueOf(String str) {
        return (EnumC122765qD) Enum.valueOf(EnumC122765qD.class, str);
    }

    public static EnumC122765qD[] values() {
        return (EnumC122765qD[]) A01.clone();
    }
}
