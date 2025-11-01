package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC179518cB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC179518cB[] A01;
    public static final EnumC179518cB A02;
    public static final EnumC179518cB A03;
    public static final EnumC179518cB A04;
    public static final EnumC179518cB A05;
    public final boolean groupWithBottom;
    public final boolean groupWithTop;

    static {
        EnumC179518cB enumC179518cB = new EnumC179518cB("WITH_NONE", 0, false, false);
        A04 = enumC179518cB;
        EnumC179518cB enumC179518cB2 = new EnumC179518cB("WITH_TOP", 1, true, false);
        A05 = enumC179518cB2;
        EnumC179518cB enumC179518cB3 = new EnumC179518cB("WITH_BOTTOM", 2, false, true);
        A03 = enumC179518cB3;
        EnumC179518cB enumC179518cB4 = new EnumC179518cB("WITH_BOTH", 3, true, true);
        A02 = enumC179518cB4;
        EnumC179518cB[] enumC179518cBArr = {enumC179518cB, enumC179518cB2, enumC179518cB3, enumC179518cB4};
        A01 = enumC179518cBArr;
        A00 = AbstractC269016z.A00(enumC179518cBArr);
    }

    public EnumC179518cB(String str, int i, boolean z, boolean z2) {
        this.groupWithTop = z;
        this.groupWithBottom = z2;
    }

    public static EnumC179518cB valueOf(String str) {
        return (EnumC179518cB) Enum.valueOf(EnumC179518cB.class, str);
    }

    public static EnumC179518cB[] values() {
        return (EnumC179518cB[]) A01.clone();
    }
}
