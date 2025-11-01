package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25919CJr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25919CJr[] A01;
    public static final EnumC25919CJr A02;
    public static final EnumC25919CJr A03;
    public static final EnumC25919CJr A04;
    public static final EnumC25919CJr A05;

    static {
        EnumC25919CJr enumC25919CJr = new EnumC25919CJr("TRANSPARENT", 0);
        A04 = enumC25919CJr;
        EnumC25919CJr enumC25919CJr2 = new EnumC25919CJr("FULL", 1);
        A02 = enumC25919CJr2;
        EnumC25919CJr enumC25919CJr3 = new EnumC25919CJr("TRANSPARENT_OUTLINED", 2);
        A05 = enumC25919CJr3;
        EnumC25919CJr enumC25919CJr4 = new EnumC25919CJr("FULL_OUTLINED", 3);
        A03 = enumC25919CJr4;
        EnumC25919CJr[] enumC25919CJrArr = {enumC25919CJr, enumC25919CJr2, enumC25919CJr3, enumC25919CJr4};
        A01 = enumC25919CJrArr;
        A00 = AbstractC269016z.A00(enumC25919CJrArr);
    }

    public EnumC25919CJr(String str, int i) {
    }

    public static EnumC25919CJr valueOf(String str) {
        return (EnumC25919CJr) Enum.valueOf(EnumC25919CJr.class, str);
    }

    public static EnumC25919CJr[] values() {
        return (EnumC25919CJr[]) A01.clone();
    }
}
