package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MGb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46574MGb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46574MGb[] A01;
    public static final EnumC46574MGb A02;
    public static final EnumC46574MGb A03;
    public static final EnumC46574MGb A04;
    public static final EnumC46574MGb A05;
    public static final EnumC46574MGb A06;
    public static final EnumC46574MGb A07;
    public static final EnumC46574MGb A08;

    static {
        EnumC46574MGb enumC46574MGb = new EnumC46574MGb("ON_DOM_LOADED", 0);
        A03 = enumC46574MGb;
        EnumC46574MGb enumC46574MGb2 = new EnumC46574MGb("ON_PAGE_INTERACTIVE", 1);
        A07 = enumC46574MGb2;
        EnumC46574MGb enumC46574MGb3 = new EnumC46574MGb("ON_PAGE_FINISHED", 2);
        A06 = enumC46574MGb3;
        EnumC46574MGb enumC46574MGb4 = new EnumC46574MGb("ON_PAUSE", 3);
        A08 = enumC46574MGb4;
        EnumC46574MGb enumC46574MGb5 = new EnumC46574MGb("ON_FIRST_CONTENTFUL_PAINT", 4);
        A04 = enumC46574MGb5;
        EnumC46574MGb enumC46574MGb6 = new EnumC46574MGb("ON_LARGEST_CONTENTFUL_PAINT", 5);
        A05 = enumC46574MGb6;
        EnumC46574MGb enumC46574MGb7 = new EnumC46574MGb("ON_BROWSER_CLOSE", 6);
        A02 = enumC46574MGb7;
        EnumC46574MGb[] enumC46574MGbArr = {enumC46574MGb, enumC46574MGb2, enumC46574MGb3, enumC46574MGb4, enumC46574MGb5, enumC46574MGb6, enumC46574MGb7};
        A01 = enumC46574MGbArr;
        A00 = AbstractC269016z.A00(enumC46574MGbArr);
    }

    public EnumC46574MGb(String str, int i) {
    }

    public static EnumC46574MGb valueOf(String str) {
        return (EnumC46574MGb) Enum.valueOf(EnumC46574MGb.class, str);
    }

    public static EnumC46574MGb[] values() {
        return (EnumC46574MGb[]) A01.clone();
    }
}
