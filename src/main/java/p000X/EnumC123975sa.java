package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.5sa */
/* loaded from: classes4.dex */
public final class EnumC123975sa extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC123975sa[] A01;
    public static final EnumC123975sa A02;
    public static final EnumC123975sa A03;
    public static final EnumC123975sa A04;
    public static final EnumC123975sa A05;
    public static final EnumC123975sa A06;
    public static final EnumC123975sa A07;
    public static final EnumC123975sa A08;
    public static final EnumC123975sa A09;
    public static final EnumC123975sa A0A;
    public final int value;

    static {
        EnumC123975sa enumC123975sa = new EnumC123975sa("INT", 0, 0);
        A05 = enumC123975sa;
        EnumC123975sa enumC123975sa2 = new EnumC123975sa("DOUBLE", 1, 1);
        A04 = enumC123975sa2;
        EnumC123975sa enumC123975sa3 = new EnumC123975sa("STRING", 2, 2);
        A0A = enumC123975sa3;
        EnumC123975sa enumC123975sa4 = new EnumC123975sa("BOOLEAN", 3, 3);
        A02 = enumC123975sa4;
        EnumC123975sa enumC123975sa5 = new EnumC123975sa("LIST_INT", 4, 4);
        A08 = enumC123975sa5;
        EnumC123975sa enumC123975sa6 = new EnumC123975sa("LIST_DOUBLE", 5, 5);
        A07 = enumC123975sa6;
        EnumC123975sa enumC123975sa7 = new EnumC123975sa("LIST_STRING", 6, 6);
        A09 = enumC123975sa7;
        EnumC123975sa enumC123975sa8 = new EnumC123975sa("LIST_BOOLEAN", 7, 7);
        A06 = enumC123975sa8;
        EnumC123975sa enumC123975sa9 = new EnumC123975sa("BYTE_ARRAY", 8, 8);
        A03 = enumC123975sa9;
        EnumC123975sa[] enumC123975saArr = {enumC123975sa, enumC123975sa2, enumC123975sa3, enumC123975sa4, enumC123975sa5, enumC123975sa6, enumC123975sa7, enumC123975sa8, enumC123975sa9};
        A01 = enumC123975saArr;
        A00 = AbstractC269016z.A00(enumC123975saArr);
    }

    public EnumC123975sa(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static EnumC123975sa valueOf(String str) {
        return (EnumC123975sa) Enum.valueOf(EnumC123975sa.class, str);
    }

    public static EnumC123975sa[] values() {
        return (EnumC123975sa[]) A01.clone();
    }
}
