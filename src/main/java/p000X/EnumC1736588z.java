package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.88z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC1736588z {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1736588z[] A01;
    public static final EnumC1736588z A02;
    public static final EnumC1736588z A03;
    public static final EnumC1736588z A04;

    static {
        EnumC1736588z enumC1736588z = new EnumC1736588z("NOT_IN_REUSE", 0);
        A03 = enumC1736588z;
        EnumC1736588z enumC1736588z2 = new EnumC1736588z("IN_REUSE", 1);
        A02 = enumC1736588z2;
        EnumC1736588z enumC1736588z3 = new EnumC1736588z("RETURNED_FROM_REUSE", 2);
        A04 = enumC1736588z3;
        EnumC1736588z[] enumC1736588zArr = {enumC1736588z, enumC1736588z2, enumC1736588z3};
        A01 = enumC1736588zArr;
        A00 = AbstractC269016z.A00(enumC1736588zArr);
    }

    public EnumC1736588z(String str, int i) {
    }

    public static EnumC1736588z valueOf(String str) {
        return (EnumC1736588z) Enum.valueOf(EnumC1736588z.class, str);
    }

    public static EnumC1736588z[] values() {
        return (EnumC1736588z[]) A01.clone();
    }
}
