package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39842Ivn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39842Ivn[] A01;
    public static final EnumC39842Ivn A02;
    public static final EnumC39842Ivn A03;
    public static final EnumC39842Ivn A04;
    public static final EnumC39842Ivn A05;
    public static final EnumC39842Ivn A06;
    public static final EnumC39842Ivn A07;
    public static final EnumC39842Ivn A08;
    public static final EnumC39842Ivn A09;
    public static final EnumC39842Ivn A0A;

    static {
        EnumC39842Ivn enumC39842Ivn = new EnumC39842Ivn("ERROR", 0);
        A02 = enumC39842Ivn;
        EnumC39842Ivn enumC39842Ivn2 = new EnumC39842Ivn("HEADING", 1);
        A03 = enumC39842Ivn2;
        EnumC39842Ivn enumC39842Ivn3 = new EnumC39842Ivn("HEADING_DESCRIPTION", 2);
        A04 = enumC39842Ivn3;
        EnumC39842Ivn enumC39842Ivn4 = new EnumC39842Ivn("INFO", 3);
        A05 = enumC39842Ivn4;
        EnumC39842Ivn enumC39842Ivn5 = new EnumC39842Ivn("LINK", 4);
        A06 = enumC39842Ivn5;
        EnumC39842Ivn enumC39842Ivn6 = new EnumC39842Ivn("PLACEHOLDER", 5);
        A07 = enumC39842Ivn6;
        EnumC39842Ivn enumC39842Ivn7 = new EnumC39842Ivn("SUCCESS", 6);
        A08 = enumC39842Ivn7;
        EnumC39842Ivn enumC39842Ivn8 = new EnumC39842Ivn("VALUE", 7);
        A09 = enumC39842Ivn8;
        EnumC39842Ivn enumC39842Ivn9 = new EnumC39842Ivn("VALUE_DESCRIPTION", 8);
        A0A = enumC39842Ivn9;
        EnumC39842Ivn[] enumC39842IvnArr = {enumC39842Ivn, enumC39842Ivn2, enumC39842Ivn3, enumC39842Ivn4, enumC39842Ivn5, enumC39842Ivn6, enumC39842Ivn7, enumC39842Ivn8, enumC39842Ivn9, new EnumC39842Ivn("WARNING", 9)};
        A01 = enumC39842IvnArr;
        A00 = AbstractC269016z.A00(enumC39842IvnArr);
    }

    public EnumC39842Ivn(String str, int i) {
    }

    public static EnumC39842Ivn valueOf(String str) {
        return (EnumC39842Ivn) Enum.valueOf(EnumC39842Ivn.class, str);
    }

    public static EnumC39842Ivn[] values() {
        return (EnumC39842Ivn[]) A01.clone();
    }
}
