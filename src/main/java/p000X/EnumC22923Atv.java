package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Atv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC22923Atv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC22923Atv[] A01;
    public static final EnumC22923Atv A02;
    public static final EnumC22923Atv A03;
    public static final EnumC22923Atv A04;

    static {
        EnumC22923Atv enumC22923Atv = new EnumC22923Atv("DEFAULT", 0);
        A02 = enumC22923Atv;
        EnumC22923Atv enumC22923Atv2 = new EnumC22923Atv("DISABLED", 1);
        A03 = enumC22923Atv2;
        EnumC22923Atv enumC22923Atv3 = new EnumC22923Atv("ENABLED", 2);
        A04 = enumC22923Atv3;
        EnumC22923Atv[] enumC22923AtvArr = {enumC22923Atv, enumC22923Atv2, enumC22923Atv3};
        A01 = enumC22923AtvArr;
        A00 = AbstractC269016z.A00(enumC22923AtvArr);
    }

    public EnumC22923Atv(String str, int i) {
    }

    public static EnumC22923Atv valueOf(String str) {
        return (EnumC22923Atv) Enum.valueOf(EnumC22923Atv.class, str);
    }

    public static EnumC22923Atv[] values() {
        return (EnumC22923Atv[]) A01.clone();
    }
}
