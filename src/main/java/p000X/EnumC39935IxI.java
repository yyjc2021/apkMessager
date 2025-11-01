package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IxI */
/* loaded from: classes8.dex */
public final class EnumC39935IxI extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39935IxI[] A01;
    public static final EnumC39935IxI A02;
    public static final EnumC39935IxI A03;
    public static final EnumC39935IxI A04;
    public final EnumC40026Iyq cornerRadiusAttribute;
    public final EnumC40027Iyr sizeAttribute;
    public final EnumC40022Iym textStyle;

    static {
        EnumC39935IxI enumC39935IxI = new EnumC39935IxI(EnumC40026Iyq.A0A, EnumC40027Iyr.A0T, EnumC40022Iym.A0C, "SMALL", 0);
        A04 = enumC39935IxI;
        EnumC39935IxI enumC39935IxI2 = new EnumC39935IxI(EnumC40026Iyq.A09, EnumC40027Iyr.A0Q, EnumC40022Iym.A0B, "MEDIUM", 1);
        A03 = enumC39935IxI2;
        EnumC39935IxI enumC39935IxI3 = new EnumC39935IxI(EnumC40026Iyq.A08, EnumC40027Iyr.A0O, EnumC40022Iym.A0A, "LARGE", 2);
        A02 = enumC39935IxI3;
        EnumC39935IxI[] enumC39935IxIArr = {enumC39935IxI, enumC39935IxI2, enumC39935IxI3};
        A01 = enumC39935IxIArr;
        A00 = AbstractC269016z.A00(enumC39935IxIArr);
    }

    public EnumC39935IxI(EnumC40026Iyq enumC40026Iyq, EnumC40027Iyr enumC40027Iyr, EnumC40022Iym enumC40022Iym, String str, int i) {
        super(str, i);
        this.sizeAttribute = enumC40027Iyr;
        this.textStyle = enumC40022Iym;
        this.cornerRadiusAttribute = enumC40026Iyq;
    }

    public static EnumC39935IxI valueOf(String str) {
        return (EnumC39935IxI) Enum.valueOf(EnumC39935IxI.class, str);
    }

    public static EnumC39935IxI[] values() {
        return (EnumC39935IxI[]) A01.clone();
    }
}
