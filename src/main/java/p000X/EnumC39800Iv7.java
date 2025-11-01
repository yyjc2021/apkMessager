package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39800Iv7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39800Iv7[] A01;
    public static final EnumC39800Iv7 A02;
    public static final EnumC39800Iv7 A03;
    public static final EnumC39800Iv7 A04;
    public static final EnumC39800Iv7 A05;

    static {
        EnumC39800Iv7 enumC39800Iv7 = new EnumC39800Iv7("ECC_LOW", 0);
        A03 = enumC39800Iv7;
        EnumC39800Iv7 enumC39800Iv72 = new EnumC39800Iv7("ECC_MEDIUM", 1);
        A04 = enumC39800Iv72;
        EnumC39800Iv7 enumC39800Iv73 = new EnumC39800Iv7("ECC_QUARTILE", 2);
        A05 = enumC39800Iv73;
        EnumC39800Iv7 enumC39800Iv74 = new EnumC39800Iv7("ECC_HIGH", 3);
        A02 = enumC39800Iv74;
        EnumC39800Iv7[] enumC39800Iv7Arr = {enumC39800Iv7, enumC39800Iv72, enumC39800Iv73, enumC39800Iv74};
        A01 = enumC39800Iv7Arr;
        A00 = AbstractC269016z.A00(enumC39800Iv7Arr);
    }

    public EnumC39800Iv7(String str, int i) {
    }

    public static EnumC39800Iv7 valueOf(String str) {
        return (EnumC39800Iv7) Enum.valueOf(EnumC39800Iv7.class, str);
    }

    public static EnumC39800Iv7[] values() {
        return (EnumC39800Iv7[]) A01.clone();
    }
}
