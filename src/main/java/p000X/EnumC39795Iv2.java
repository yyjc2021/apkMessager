package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39795Iv2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39795Iv2[] A01;
    public static final EnumC39795Iv2 A02;
    public static final EnumC39795Iv2 A03;
    public static final EnumC39795Iv2 A04;
    public static final EnumC39795Iv2 A05;

    static {
        EnumC39795Iv2 enumC39795Iv2 = new EnumC39795Iv2("VALID", 0);
        A05 = enumC39795Iv2;
        EnumC39795Iv2 enumC39795Iv22 = new EnumC39795Iv2("NONEXISTENT", 1);
        A04 = enumC39795Iv22;
        EnumC39795Iv2 enumC39795Iv23 = new EnumC39795Iv2("INACCESSIBLE", 2);
        A03 = enumC39795Iv23;
        EnumC39795Iv2 enumC39795Iv24 = new EnumC39795Iv2("CORRUPTED", 3);
        A02 = enumC39795Iv24;
        EnumC39795Iv2[] enumC39795Iv2Arr = {enumC39795Iv2, enumC39795Iv22, enumC39795Iv23, enumC39795Iv24};
        A01 = enumC39795Iv2Arr;
        A00 = AbstractC269016z.A00(enumC39795Iv2Arr);
    }

    public EnumC39795Iv2(String str, int i) {
    }

    public static EnumC39795Iv2 valueOf(String str) {
        return (EnumC39795Iv2) Enum.valueOf(EnumC39795Iv2.class, str);
    }

    public static EnumC39795Iv2[] values() {
        return (EnumC39795Iv2[]) A01.clone();
    }
}
