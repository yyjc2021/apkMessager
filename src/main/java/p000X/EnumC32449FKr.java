package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32449FKr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32449FKr[] A01;
    public static final EnumC32449FKr A02;
    public static final EnumC32449FKr A03;
    public static final EnumC32449FKr A04;
    public static final EnumC32449FKr A05;

    static {
        EnumC32449FKr enumC32449FKr = new EnumC32449FKr("ADD_VIEWER", 0);
        A02 = enumC32449FKr;
        EnumC32449FKr enumC32449FKr2 = new EnumC32449FKr("REMOVE_VIEWER", 1);
        A04 = enumC32449FKr2;
        EnumC32449FKr enumC32449FKr3 = new EnumC32449FKr("BLOCK_VIEWER", 2);
        A03 = enumC32449FKr3;
        EnumC32449FKr enumC32449FKr4 = new EnumC32449FKr("UNBLOCK_VIEWER", 3);
        A05 = enumC32449FKr4;
        EnumC32449FKr[] enumC32449FKrArr = {enumC32449FKr, enumC32449FKr2, enumC32449FKr3, enumC32449FKr4};
        A01 = enumC32449FKrArr;
        A00 = AbstractC269016z.A00(enumC32449FKrArr);
    }

    public EnumC32449FKr(String str, int i) {
    }

    public static EnumC32449FKr valueOf(String str) {
        return (EnumC32449FKr) Enum.valueOf(EnumC32449FKr.class, str);
    }

    public static EnumC32449FKr[] values() {
        return (EnumC32449FKr[]) A01.clone();
    }
}
