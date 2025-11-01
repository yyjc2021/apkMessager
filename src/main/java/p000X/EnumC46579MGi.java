package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MGi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46579MGi {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46579MGi[] A01;
    public static final EnumC46579MGi A02;
    public static final EnumC46579MGi A03;
    public static final EnumC46579MGi A04;
    public static final EnumC46579MGi A05;
    public static final EnumC46579MGi A06;
    public static final EnumC46579MGi A07;
    public static final EnumC46579MGi A08;
    public static final EnumC46579MGi A09;
    public static final EnumC46579MGi A0A;

    static {
        EnumC46579MGi enumC46579MGi = new EnumC46579MGi("ON_ACTIVITY_CREATED", 0);
        A02 = enumC46579MGi;
        EnumC46579MGi enumC46579MGi2 = new EnumC46579MGi("ON_LOAD_EXTERNAL_URL", 1);
        A07 = enumC46579MGi2;
        EnumC46579MGi enumC46579MGi3 = new EnumC46579MGi("ON_PAUSE", 2);
        A0A = enumC46579MGi3;
        EnumC46579MGi enumC46579MGi4 = new EnumC46579MGi("ON_DOM_LOADED", 3);
        A04 = enumC46579MGi4;
        EnumC46579MGi enumC46579MGi5 = new EnumC46579MGi("ON_PAGE_INTERACTIVE", 4);
        A09 = enumC46579MGi5;
        EnumC46579MGi enumC46579MGi6 = new EnumC46579MGi("ON_PAGE_FINISHED", 5);
        A08 = enumC46579MGi6;
        EnumC46579MGi enumC46579MGi7 = new EnumC46579MGi("ON_FIRST_CONTENTFUL_PAINT", 6);
        A05 = enumC46579MGi7;
        EnumC46579MGi enumC46579MGi8 = new EnumC46579MGi("ON_LARGEST_CONTENTFUL_PAINT", 7);
        A06 = enumC46579MGi8;
        EnumC46579MGi enumC46579MGi9 = new EnumC46579MGi("ON_BROWSER_CLOSE", 8);
        A03 = enumC46579MGi9;
        EnumC46579MGi[] enumC46579MGiArr = {enumC46579MGi, enumC46579MGi2, enumC46579MGi3, enumC46579MGi4, enumC46579MGi5, enumC46579MGi6, enumC46579MGi7, enumC46579MGi8, enumC46579MGi9};
        A01 = enumC46579MGiArr;
        A00 = AbstractC269016z.A00(enumC46579MGiArr);
    }

    public EnumC46579MGi(String str, int i) {
    }

    public static EnumC46579MGi valueOf(String str) {
        return (EnumC46579MGi) Enum.valueOf(EnumC46579MGi.class, str);
    }

    public static EnumC46579MGi[] values() {
        return (EnumC46579MGi[]) A01.clone();
    }
}
