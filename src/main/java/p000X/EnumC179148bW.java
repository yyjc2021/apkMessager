package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8bW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC179148bW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC179148bW[] A01;
    public static final EnumC179148bW A02;
    public static final EnumC179148bW A03;
    public static final EnumC179148bW A04;
    public static final EnumC179148bW A05;
    public static final EnumC179148bW A06;
    public static final EnumC179148bW A07;
    public static final EnumC179148bW A08;
    public static final EnumC179148bW A09;
    public static final EnumC179148bW A0A;
    public static final EnumC179148bW A0B;
    public static final EnumC179148bW A0C;
    public static final EnumC179148bW A0D;
    public static final EnumC179148bW A0E;
    public final EnumC179158bX category;

    static {
        EnumC179148bW enumC179148bW = new EnumC179148bW(EnumC179158bX.A07, "MISLEADING_NEWS", 0);
        A09 = enumC179148bW;
        EnumC179148bW enumC179148bW2 = new EnumC179148bW(EnumC179158bX.A06, "MISSING_CONTEXT", 1);
        A0A = enumC179148bW2;
        EnumC179148bW enumC179148bW3 = new EnumC179148bW(EnumC179158bX.A03, "ALTERED_MEDIA", 2);
        A03 = enumC179148bW3;
        EnumC179148bW enumC179148bW4 = new EnumC179148bW(EnumC179158bX.A02, "AI_GENERATED_CONTENT", 3);
        A02 = enumC179148bW4;
        EnumC179158bX enumC179158bX = EnumC179158bX.A08;
        EnumC179148bW enumC179148bW5 = new EnumC179148bW(enumC179158bX, "CHILD_ABUSE", 4);
        A04 = enumC179148bW5;
        EnumC179148bW enumC179148bW6 = new EnumC179148bW(enumC179158bX, "CRUEL", 5);
        A05 = enumC179148bW6;
        EnumC179148bW enumC179148bW7 = new EnumC179148bW(enumC179158bX, "SENSITIVE", 6);
        A0B = enumC179148bW7;
        EnumC179148bW enumC179148bW8 = new EnumC179148bW(enumC179158bX, "VIOLENCE", 7);
        A0C = enumC179148bW8;
        EnumC179158bX enumC179158bX2 = EnumC179158bX.A05;
        EnumC179148bW enumC179148bW9 = new EnumC179148bW(enumC179158bX2, "FALSE_NEWS", 8);
        A07 = enumC179148bW9;
        EnumC179148bW enumC179148bW10 = new EnumC179148bW(enumC179158bX2, "GRAPHIC_MISINFO", 9);
        A08 = enumC179148bW10;
        EnumC179148bW enumC179148bW11 = new EnumC179148bW(enumC179158bX2, "WIDELY_DEBUNKED_HOAX_COVID", 10);
        A0D = enumC179148bW11;
        EnumC179148bW enumC179148bW12 = new EnumC179148bW(enumC179158bX2, "WIDELY_DEBUNKED_HOAX_VACCINE", 11);
        A0E = enumC179148bW12;
        EnumC179148bW enumC179148bW13 = new EnumC179148bW(EnumC179158bX.A04, "DEFAULT", 12);
        A06 = enumC179148bW13;
        EnumC179148bW[] enumC179148bWArr = {enumC179148bW, enumC179148bW2, enumC179148bW3, enumC179148bW4, enumC179148bW5, enumC179148bW6, enumC179148bW7, enumC179148bW8, enumC179148bW9, enumC179148bW10, enumC179148bW11, enumC179148bW12, enumC179148bW13};
        A01 = enumC179148bWArr;
        A00 = AbstractC269016z.A00(enumC179148bWArr);
    }

    public EnumC179148bW(EnumC179158bX enumC179158bX, String str, int i) {
        this.category = enumC179158bX;
    }

    public static EnumC179148bW valueOf(String str) {
        return (EnumC179148bW) Enum.valueOf(EnumC179148bW.class, str);
    }

    public static EnumC179148bW[] values() {
        return (EnumC179148bW[]) A01.clone();
    }
}
