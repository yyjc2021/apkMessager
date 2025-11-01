package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iur, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39784Iur {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39784Iur[] A01;
    public static final EnumC39784Iur A02;
    public static final EnumC39784Iur A03;
    public static final EnumC39784Iur A04;

    static {
        EnumC39784Iur enumC39784Iur = new EnumC39784Iur("ACCEPTED", 0);
        A02 = enumC39784Iur;
        EnumC39784Iur enumC39784Iur2 = new EnumC39784Iur("BACK", 1);
        A03 = enumC39784Iur2;
        EnumC39784Iur enumC39784Iur3 = new EnumC39784Iur("DISMISSED", 2);
        A04 = enumC39784Iur3;
        EnumC39784Iur[] enumC39784IurArr = {enumC39784Iur, enumC39784Iur2, enumC39784Iur3};
        A01 = enumC39784IurArr;
        A00 = AbstractC269016z.A00(enumC39784IurArr);
    }

    public EnumC39784Iur(String str, int i) {
    }

    public static EnumC39784Iur valueOf(String str) {
        return (EnumC39784Iur) Enum.valueOf(EnumC39784Iur.class, str);
    }

    public static EnumC39784Iur[] values() {
        return (EnumC39784Iur[]) A01.clone();
    }
}
