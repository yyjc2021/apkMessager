package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Iui */
/* loaded from: classes8.dex */
public final class EnumC39775Iui extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39775Iui[] A01;
    public static final EnumC39775Iui A02;
    public static final EnumC39775Iui A03;
    public static final EnumC39775Iui A04;

    static {
        EnumC39775Iui enumC39775Iui = new EnumC39775Iui("LOCALE", 0);
        A03 = enumC39775Iui;
        EnumC39775Iui enumC39775Iui2 = new EnumC39775Iui("AUTO_GENERATED", 1);
        A02 = enumC39775Iui2;
        EnumC39775Iui enumC39775Iui3 = new EnumC39775Iui("OFF", 2);
        A04 = enumC39775Iui3;
        EnumC39775Iui[] enumC39775IuiArr = {enumC39775Iui, enumC39775Iui2, enumC39775Iui3};
        A01 = enumC39775IuiArr;
        A00 = AbstractC269016z.A00(enumC39775IuiArr);
    }

    public EnumC39775Iui(String str, int i) {
        super(str, i);
    }

    public static EnumC39775Iui valueOf(String str) {
        return (EnumC39775Iui) Enum.valueOf(EnumC39775Iui.class, str);
    }

    public static EnumC39775Iui[] values() {
        return (EnumC39775Iui[]) A01.clone();
    }
}
