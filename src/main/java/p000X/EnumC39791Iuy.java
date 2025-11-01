package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39791Iuy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39791Iuy[] A01;
    public static final EnumC39791Iuy A02;
    public static final EnumC39791Iuy A03;
    public static final EnumC39791Iuy A04;
    public static final EnumC39791Iuy A05;

    static {
        EnumC39791Iuy enumC39791Iuy = new EnumC39791Iuy("LEVEL_1", 0);
        A02 = enumC39791Iuy;
        EnumC39791Iuy enumC39791Iuy2 = new EnumC39791Iuy("LEVEL_2", 1);
        A03 = enumC39791Iuy2;
        EnumC39791Iuy enumC39791Iuy3 = new EnumC39791Iuy("LEVEL_3", 2);
        A04 = enumC39791Iuy3;
        EnumC39791Iuy enumC39791Iuy4 = new EnumC39791Iuy("LEVEL_4", 3);
        A05 = enumC39791Iuy4;
        EnumC39791Iuy[] enumC39791IuyArr = {enumC39791Iuy, enumC39791Iuy2, enumC39791Iuy3, enumC39791Iuy4};
        A01 = enumC39791IuyArr;
        A00 = AbstractC269016z.A00(enumC39791IuyArr);
    }

    public EnumC39791Iuy(String str, int i) {
    }

    public static EnumC39791Iuy valueOf(String str) {
        return (EnumC39791Iuy) Enum.valueOf(EnumC39791Iuy.class, str);
    }

    public static EnumC39791Iuy[] values() {
        return (EnumC39791Iuy[]) A01.clone();
    }
}
