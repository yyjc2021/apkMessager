package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39742IuB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39742IuB[] A01;
    public static final EnumC39742IuB A02;
    public static final EnumC39742IuB A03;

    static {
        EnumC39742IuB enumC39742IuB = new EnumC39742IuB("EXPANDED", 0);
        A03 = enumC39742IuB;
        EnumC39742IuB enumC39742IuB2 = new EnumC39742IuB("COLLAPSED", 1);
        A02 = enumC39742IuB2;
        EnumC39742IuB[] enumC39742IuBArr = {enumC39742IuB, enumC39742IuB2};
        A01 = enumC39742IuBArr;
        A00 = AbstractC269016z.A00(enumC39742IuBArr);
    }

    public EnumC39742IuB(String str, int i) {
    }

    public static EnumC39742IuB valueOf(String str) {
        return (EnumC39742IuB) Enum.valueOf(EnumC39742IuB.class, str);
    }

    public static EnumC39742IuB[] values() {
        return (EnumC39742IuB[]) A01.clone();
    }
}
