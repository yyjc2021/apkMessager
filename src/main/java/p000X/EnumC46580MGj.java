package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MGj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46580MGj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46580MGj[] A01;
    public static final EnumC46580MGj A02;
    public static final EnumC46580MGj A03;
    public static final EnumC46580MGj A04;
    public static final EnumC46580MGj A05;
    public static final EnumC46580MGj A06;
    public static final EnumC46580MGj A07;
    public static final EnumC46580MGj A08;
    public static final EnumC46580MGj A09;
    public static final EnumC46580MGj A0A;

    static {
        EnumC46580MGj enumC46580MGj = new EnumC46580MGj("USER", 0);
        A0A = enumC46580MGj;
        EnumC46580MGj enumC46580MGj2 = new EnumC46580MGj("PAGE", 1);
        A06 = enumC46580MGj2;
        EnumC46580MGj enumC46580MGj3 = new EnumC46580MGj("APP", 2);
        A02 = enumC46580MGj3;
        EnumC46580MGj enumC46580MGj4 = new EnumC46580MGj("GROUP", 3);
        A04 = enumC46580MGj4;
        EnumC46580MGj enumC46580MGj5 = new EnumC46580MGj("EVENT", 4);
        A03 = enumC46580MGj5;
        EnumC46580MGj enumC46580MGj6 = new EnumC46580MGj("SHORTCUT", 5);
        A09 = enumC46580MGj6;
        EnumC46580MGj enumC46580MGj7 = new EnumC46580MGj("PAGE_FAN", 6);
        A08 = enumC46580MGj7;
        EnumC46580MGj enumC46580MGj8 = new EnumC46580MGj("PAGE_ADMIN", 7);
        A07 = enumC46580MGj8;
        EnumC46580MGj enumC46580MGj9 = new EnumC46580MGj("HASHTAG_EXACT", 8);
        A05 = enumC46580MGj9;
        EnumC46580MGj[] enumC46580MGjArr = {enumC46580MGj, enumC46580MGj2, enumC46580MGj3, enumC46580MGj4, enumC46580MGj5, enumC46580MGj6, enumC46580MGj7, enumC46580MGj8, enumC46580MGj9, new EnumC46580MGj("KEYWORD_SUGGESTION", 9)};
        A01 = enumC46580MGjArr;
        A00 = AbstractC269016z.A00(enumC46580MGjArr);
    }

    public EnumC46580MGj(String str, int i) {
    }

    public static EnumC46580MGj valueOf(String str) {
        return (EnumC46580MGj) Enum.valueOf(EnumC46580MGj.class, str);
    }

    public static EnumC46580MGj[] values() {
        return (EnumC46580MGj[]) A01.clone();
    }
}
