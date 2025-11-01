package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MGa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46573MGa {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46573MGa[] A01;
    public static final EnumC46573MGa A02;
    public static final EnumC46573MGa A03;
    public static final EnumC46573MGa A04;
    public static final EnumC46573MGa A05;
    public static final EnumC46573MGa A06;
    public static final EnumC46573MGa A07;
    public static final EnumC46573MGa A08;

    static {
        EnumC46573MGa enumC46573MGa = new EnumC46573MGa("ON_DOM_LOADED", 0);
        A03 = enumC46573MGa;
        EnumC46573MGa enumC46573MGa2 = new EnumC46573MGa("ON_PAGE_INTERACTIVE", 1);
        A07 = enumC46573MGa2;
        EnumC46573MGa enumC46573MGa3 = new EnumC46573MGa("ON_PAGE_FINISHED", 2);
        A06 = enumC46573MGa3;
        EnumC46573MGa enumC46573MGa4 = new EnumC46573MGa("ON_PAUSE", 3);
        A08 = enumC46573MGa4;
        EnumC46573MGa enumC46573MGa5 = new EnumC46573MGa("ON_FIRST_CONTENTFUL_PAINT", 4);
        A04 = enumC46573MGa5;
        EnumC46573MGa enumC46573MGa6 = new EnumC46573MGa("ON_LARGEST_CONTENTFUL_PAINT", 5);
        A05 = enumC46573MGa6;
        EnumC46573MGa enumC46573MGa7 = new EnumC46573MGa("ON_BROWSER_CLOSE", 6);
        A02 = enumC46573MGa7;
        EnumC46573MGa[] enumC46573MGaArr = {enumC46573MGa, enumC46573MGa2, enumC46573MGa3, enumC46573MGa4, enumC46573MGa5, enumC46573MGa6, enumC46573MGa7};
        A01 = enumC46573MGaArr;
        A00 = AbstractC269016z.A00(enumC46573MGaArr);
    }

    public EnumC46573MGa(String str, int i) {
    }

    public static EnumC46573MGa valueOf(String str) {
        return (EnumC46573MGa) Enum.valueOf(EnumC46573MGa.class, str);
    }

    public static EnumC46573MGa[] values() {
        return (EnumC46573MGa[]) A01.clone();
    }
}
