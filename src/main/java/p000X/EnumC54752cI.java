package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.2cI */
/* loaded from: classes2.dex */
public final class EnumC54752cI extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC54752cI[] A01;
    public static final EnumC54752cI A02;
    public static final EnumC54752cI A03;

    static {
        EnumC54752cI enumC54752cI = new EnumC54752cI("APPLICATION", 0);
        A02 = enumC54752cI;
        EnumC54752cI enumC54752cI2 = new EnumC54752cI("USER", 1);
        A03 = enumC54752cI2;
        EnumC54752cI[] enumC54752cIArr = {enumC54752cI, enumC54752cI2};
        A01 = enumC54752cIArr;
        A00 = AbstractC269016z.A00(enumC54752cIArr);
    }

    public EnumC54752cI(String str, int i) {
        super(str, i);
    }

    public static EnumC54752cI valueOf(String str) {
        return (EnumC54752cI) Enum.valueOf(EnumC54752cI.class, str);
    }

    public static EnumC54752cI[] values() {
        return (EnumC54752cI[]) A01.clone();
    }
}
