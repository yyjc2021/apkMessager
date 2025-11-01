package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iva, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39829Iva {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39829Iva[] A01;
    public static final EnumC39829Iva A02;
    public static final EnumC39829Iva A03;
    public static final EnumC39829Iva A04;
    public static final EnumC39829Iva A05;
    public static final EnumC39829Iva A06;
    public static final EnumC39829Iva A07;
    public static final EnumC39829Iva A08;

    static {
        EnumC39829Iva enumC39829Iva = new EnumC39829Iva("PRIMARY", 0);
        A02 = enumC39829Iva;
        EnumC39829Iva enumC39829Iva2 = new EnumC39829Iva("PRIMARY_DEEMPHASIZED", 1);
        A03 = enumC39829Iva2;
        EnumC39829Iva enumC39829Iva3 = new EnumC39829Iva("PRIMARY_ON_MEDIA", 2);
        A05 = enumC39829Iva3;
        EnumC39829Iva enumC39829Iva4 = new EnumC39829Iva("PRIMARY_ON_COLOR", 3);
        A04 = enumC39829Iva4;
        EnumC39829Iva enumC39829Iva5 = new EnumC39829Iva("SECONDARY", 4);
        A06 = enumC39829Iva5;
        EnumC39829Iva enumC39829Iva6 = new EnumC39829Iva("SECONDARY_ON_MEDIA", 5);
        A08 = enumC39829Iva6;
        EnumC39829Iva enumC39829Iva7 = new EnumC39829Iva("SECONDARY_ON_COLOR", 6);
        A07 = enumC39829Iva7;
        EnumC39829Iva[] enumC39829IvaArr = {enumC39829Iva, enumC39829Iva2, enumC39829Iva3, enumC39829Iva4, enumC39829Iva5, enumC39829Iva6, enumC39829Iva7};
        A01 = enumC39829IvaArr;
        A00 = AbstractC269016z.A00(enumC39829IvaArr);
    }

    public EnumC39829Iva(String str, int i) {
    }

    public static EnumC39829Iva valueOf(String str) {
        return (EnumC39829Iva) Enum.valueOf(EnumC39829Iva.class, str);
    }

    public static EnumC39829Iva[] values() {
        return (EnumC39829Iva[]) A01.clone();
    }
}
