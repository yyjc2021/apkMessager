package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.2Fc */
/* loaded from: classes2.dex */
public final class EnumC49262Fc extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC49262Fc[] A01;
    public static final EnumC49262Fc A02;
    public static final EnumC49262Fc A03;
    public static final EnumC49262Fc A04;

    static {
        EnumC49262Fc enumC49262Fc = new EnumC49262Fc("LOW", 0);
        A03 = enumC49262Fc;
        EnumC49262Fc enumC49262Fc2 = new EnumC49262Fc("MEDIUM", 1);
        A04 = enumC49262Fc2;
        EnumC49262Fc enumC49262Fc3 = new EnumC49262Fc("HIGH", 2);
        A02 = enumC49262Fc3;
        EnumC49262Fc[] enumC49262FcArr = {enumC49262Fc, enumC49262Fc2, enumC49262Fc3};
        A01 = enumC49262FcArr;
        A00 = AbstractC269016z.A00(enumC49262FcArr);
    }

    public EnumC49262Fc(String str, int i) {
        super(str, i);
    }

    public static EnumC49262Fc valueOf(String str) {
        return (EnumC49262Fc) Enum.valueOf(EnumC49262Fc.class, str);
    }

    public static EnumC49262Fc[] values() {
        return (EnumC49262Fc[]) A01.clone();
    }
}
