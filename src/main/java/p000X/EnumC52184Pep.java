package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pep, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52184Pep {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52184Pep[] A01;
    public static final EnumC52184Pep A02;
    public static final EnumC52184Pep A03;
    public static final EnumC52184Pep A04;
    public static final EnumC52184Pep A05;
    public static final EnumC52184Pep A06;
    public static final EnumC52184Pep A07;
    public static final EnumC52184Pep A08;
    public static final EnumC52184Pep A09;

    static {
        EnumC52184Pep enumC52184Pep = new EnumC52184Pep("EN_US", 0);
        A03 = enumC52184Pep;
        EnumC52184Pep enumC52184Pep2 = new EnumC52184Pep("ES_ES", 1);
        A04 = enumC52184Pep2;
        EnumC52184Pep enumC52184Pep3 = new EnumC52184Pep("FR_FR", 2);
        A05 = enumC52184Pep3;
        EnumC52184Pep enumC52184Pep4 = new EnumC52184Pep("DE_DE", 3);
        A02 = enumC52184Pep4;
        EnumC52184Pep enumC52184Pep5 = new EnumC52184Pep("HI_IN", 4);
        A06 = enumC52184Pep5;
        EnumC52184Pep enumC52184Pep6 = new EnumC52184Pep("IT_IT", 5);
        A07 = enumC52184Pep6;
        EnumC52184Pep enumC52184Pep7 = new EnumC52184Pep("PT_BR", 6);
        A08 = enumC52184Pep7;
        EnumC52184Pep enumC52184Pep8 = new EnumC52184Pep("VI_VN", 7);
        A09 = enumC52184Pep8;
        EnumC52184Pep[] enumC52184PepArr = {enumC52184Pep, enumC52184Pep2, enumC52184Pep3, enumC52184Pep4, enumC52184Pep5, enumC52184Pep6, enumC52184Pep7, enumC52184Pep8};
        A01 = enumC52184PepArr;
        A00 = AbstractC269016z.A00(enumC52184PepArr);
    }

    public EnumC52184Pep(String str, int i) {
    }

    public static EnumC52184Pep valueOf(String str) {
        return (EnumC52184Pep) Enum.valueOf(EnumC52184Pep.class, str);
    }

    public static EnumC52184Pep[] values() {
        return (EnumC52184Pep[]) A01.clone();
    }
}
