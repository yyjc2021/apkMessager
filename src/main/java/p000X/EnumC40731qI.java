package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.1qI */
/* loaded from: classes2.dex */
public final class EnumC40731qI extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40731qI[] A01;
    public static final EnumC40731qI A02;
    public static final EnumC40731qI A03;
    public static final EnumC40731qI A04;

    static {
        EnumC40731qI enumC40731qI = new EnumC40731qI("MAIN", 0);
        A04 = enumC40731qI;
        EnumC40731qI enumC40731qI2 = new EnumC40731qI("CHAT_HEADS", 1);
        A03 = enumC40731qI2;
        EnumC40731qI enumC40731qI3 = new EnumC40731qI("BUBBLES", 2);
        A02 = enumC40731qI3;
        EnumC40731qI[] enumC40731qIArr = {enumC40731qI, enumC40731qI2, enumC40731qI3};
        A01 = enumC40731qIArr;
        A00 = AbstractC269016z.A00(enumC40731qIArr);
    }

    public EnumC40731qI(String str, int i) {
        super(str, i);
    }

    public static EnumC40731qI valueOf(String str) {
        return (EnumC40731qI) Enum.valueOf(EnumC40731qI.class, str);
    }

    public static EnumC40731qI[] values() {
        return (EnumC40731qI[]) A01.clone();
    }
}
