package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.4fX */
/* loaded from: classes4.dex */
public final class EnumC96494fX extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC96494fX[] A01;
    public static final EnumC96494fX A02;
    public static final EnumC96494fX A03;
    public static final EnumC96494fX A04;
    public final int value;

    static {
        EnumC96494fX enumC96494fX = new EnumC96494fX("Foreground", 0, 0);
        A03 = enumC96494fX;
        EnumC96494fX enumC96494fX2 = new EnumC96494fX("Background", 1, 1);
        A02 = enumC96494fX2;
        EnumC96494fX enumC96494fX3 = new EnumC96494fX("Suspended", 2, 2);
        A04 = enumC96494fX3;
        EnumC96494fX[] enumC96494fXArr = {enumC96494fX, enumC96494fX2, enumC96494fX3};
        A01 = enumC96494fXArr;
        A00 = AbstractC269016z.A00(enumC96494fXArr);
    }

    public EnumC96494fX(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static EnumC96494fX valueOf(String str) {
        return (EnumC96494fX) Enum.valueOf(EnumC96494fX.class, str);
    }

    public static EnumC96494fX[] values() {
        return (EnumC96494fX[]) A01.clone();
    }
}
