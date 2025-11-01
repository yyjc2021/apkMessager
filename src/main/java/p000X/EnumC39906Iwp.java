package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39906Iwp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39906Iwp[] A01;
    public static final EnumC39906Iwp A02;
    public static final EnumC39906Iwp A03;
    public static final EnumC39906Iwp A04;
    public static final EnumC39906Iwp A05;
    public static final EnumC39906Iwp A06;
    public static final EnumC39906Iwp A07;
    public static final EnumC39906Iwp A08;
    public static final EnumC39906Iwp A09;
    public static final EnumC39906Iwp A0A;
    public static final EnumC39906Iwp A0B;
    public static final EnumC39906Iwp A0C;
    public final int value;

    static {
        EnumC39906Iwp enumC39906Iwp = new EnumC39906Iwp("Email", 0, 255);
        A07 = enumC39906Iwp;
        EnumC39906Iwp enumC39906Iwp2 = new EnumC39906Iwp("GivenName", 1, 50);
        A09 = enumC39906Iwp2;
        EnumC39906Iwp enumC39906Iwp3 = new EnumC39906Iwp("FamilyName", 2, 50);
        A08 = enumC39906Iwp3;
        EnumC39906Iwp enumC39906Iwp4 = new EnumC39906Iwp("Name", 3, enumC39906Iwp2.value + enumC39906Iwp3.value + 1);
        A0A = enumC39906Iwp4;
        EnumC39906Iwp enumC39906Iwp5 = new EnumC39906Iwp("AddressLine1", 4, 255);
        A04 = enumC39906Iwp5;
        EnumC39906Iwp enumC39906Iwp6 = new EnumC39906Iwp("AddressLine2", 5, 255);
        A05 = enumC39906Iwp6;
        EnumC39906Iwp enumC39906Iwp7 = new EnumC39906Iwp("AddressLevel1", 6, 50);
        A02 = enumC39906Iwp7;
        EnumC39906Iwp enumC39906Iwp8 = new EnumC39906Iwp("AddressLevel2", 7, 50);
        A03 = enumC39906Iwp8;
        EnumC39906Iwp enumC39906Iwp9 = new EnumC39906Iwp("PostalCode", 8, 15);
        A0B = enumC39906Iwp9;
        EnumC39906Iwp enumC39906Iwp10 = new EnumC39906Iwp("Tel", 9, 14);
        A0C = enumC39906Iwp10;
        EnumC39906Iwp enumC39906Iwp11 = new EnumC39906Iwp("Country", 10, 50);
        A06 = enumC39906Iwp11;
        EnumC39906Iwp[] enumC39906IwpArr = {enumC39906Iwp, enumC39906Iwp2, enumC39906Iwp3, enumC39906Iwp4, enumC39906Iwp5, enumC39906Iwp6, enumC39906Iwp7, enumC39906Iwp8, enumC39906Iwp9, enumC39906Iwp10, enumC39906Iwp11};
        A01 = enumC39906IwpArr;
        A00 = AbstractC269016z.A00(enumC39906IwpArr);
    }

    public EnumC39906Iwp(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC39906Iwp valueOf(String str) {
        return (EnumC39906Iwp) Enum.valueOf(EnumC39906Iwp.class, str);
    }

    public static EnumC39906Iwp[] values() {
        return (EnumC39906Iwp[]) A01.clone();
    }
}
