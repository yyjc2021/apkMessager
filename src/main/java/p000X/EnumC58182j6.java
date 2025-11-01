package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC58182j6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC58182j6[] A01;
    public static final EnumC58182j6 A02;
    public static final EnumC58182j6 A03;
    public final int value;

    static {
        EnumC58182j6 enumC58182j6 = new EnumC58182j6("AT_MOST_ONCE", 0, 0);
        A03 = enumC58182j6;
        EnumC58182j6 enumC58182j62 = new EnumC58182j6("AT_LEAST_ONCE", 1, 1);
        A02 = enumC58182j62;
        EnumC58182j6[] enumC58182j6Arr = {enumC58182j6, enumC58182j62};
        A01 = enumC58182j6Arr;
        A00 = AbstractC269016z.A00(enumC58182j6Arr);
    }

    public EnumC58182j6(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC58182j6 valueOf(String str) {
        return (EnumC58182j6) Enum.valueOf(EnumC58182j6.class, str);
    }

    public static EnumC58182j6[] values() {
        return (EnumC58182j6[]) A01.clone();
    }
}
