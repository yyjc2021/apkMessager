package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39804IvB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39804IvB[] A01;
    public static final EnumC39804IvB A02;
    public static final EnumC39804IvB A03;
    public static final EnumC39804IvB A04;
    public static final EnumC39804IvB A05;

    static {
        EnumC39804IvB enumC39804IvB = new EnumC39804IvB("HD", 0);
        A03 = enumC39804IvB;
        EnumC39804IvB enumC39804IvB2 = new EnumC39804IvB("SD", 1);
        A04 = enumC39804IvB2;
        EnumC39804IvB enumC39804IvB3 = new EnumC39804IvB("AUTO", 2);
        A02 = enumC39804IvB3;
        EnumC39804IvB enumC39804IvB4 = new EnumC39804IvB("data_saver", 3);
        A05 = enumC39804IvB4;
        EnumC39804IvB[] enumC39804IvBArr = {enumC39804IvB, enumC39804IvB2, enumC39804IvB3, enumC39804IvB4};
        A01 = enumC39804IvBArr;
        A00 = AbstractC269016z.A00(enumC39804IvBArr);
    }

    public EnumC39804IvB(String str, int i) {
    }

    public static EnumC39804IvB valueOf(String str) {
        return (EnumC39804IvB) Enum.valueOf(EnumC39804IvB.class, str);
    }

    public static EnumC39804IvB[] values() {
        return (EnumC39804IvB[]) A01.clone();
    }
}
