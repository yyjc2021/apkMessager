package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2i1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC57592i1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC57592i1[] A01;
    public static final EnumC57592i1 A02;
    public static final EnumC57592i1 A03;
    public static final EnumC57592i1 A04;
    public static final EnumC57592i1 A05;

    static {
        EnumC57592i1 enumC57592i1 = new EnumC57592i1("PEOPLE", 0);
        A03 = enumC57592i1;
        EnumC57592i1 enumC57592i12 = new EnumC57592i1("STORIES", 1);
        A05 = enumC57592i12;
        EnumC57592i1 enumC57592i13 = new EnumC57592i1("PEOPLE_AND_STORIES", 2);
        A04 = enumC57592i13;
        EnumC57592i1 enumC57592i14 = new EnumC57592i1("NONE", 3);
        A02 = enumC57592i14;
        EnumC57592i1[] enumC57592i1Arr = {enumC57592i1, enumC57592i12, enumC57592i13, enumC57592i14};
        A01 = enumC57592i1Arr;
        A00 = AbstractC269016z.A00(enumC57592i1Arr);
    }

    public EnumC57592i1(String str, int i) {
    }

    public static EnumC57592i1 valueOf(String str) {
        return (EnumC57592i1) Enum.valueOf(EnumC57592i1.class, str);
    }

    public static EnumC57592i1[] values() {
        return (EnumC57592i1[]) A01.clone();
    }
}
