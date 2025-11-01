package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ius, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39785Ius {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39785Ius[] A01;
    public static final EnumC39785Ius A02;
    public static final EnumC39785Ius A03;
    public static final EnumC39785Ius A04;

    static {
        EnumC39785Ius enumC39785Ius = new EnumC39785Ius("TEXT", 0);
        A03 = enumC39785Ius;
        EnumC39785Ius enumC39785Ius2 = new EnumC39785Ius("REASONING", 1);
        A02 = enumC39785Ius2;
        EnumC39785Ius enumC39785Ius3 = new EnumC39785Ius("VOICE", 2);
        A04 = enumC39785Ius3;
        EnumC39785Ius[] enumC39785IusArr = {enumC39785Ius, enumC39785Ius2, enumC39785Ius3};
        A01 = enumC39785IusArr;
        A00 = AbstractC269016z.A00(enumC39785IusArr);
    }

    public EnumC39785Ius(String str, int i) {
    }

    public static EnumC39785Ius valueOf(String str) {
        return (EnumC39785Ius) Enum.valueOf(EnumC39785Ius.class, str);
    }

    public static EnumC39785Ius[] values() {
        return (EnumC39785Ius[]) A01.clone();
    }
}
