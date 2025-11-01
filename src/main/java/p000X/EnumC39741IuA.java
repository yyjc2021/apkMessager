package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IuA */
/* loaded from: classes8.dex */
public final class EnumC39741IuA extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39741IuA[] A01;
    public static final EnumC39741IuA A02;
    public static final EnumC39741IuA A03;

    static {
        EnumC39741IuA enumC39741IuA = new EnumC39741IuA("HIDDEN", 0);
        A03 = enumC39741IuA;
        EnumC39741IuA enumC39741IuA2 = new EnumC39741IuA("EXPANDED", 1);
        A02 = enumC39741IuA2;
        EnumC39741IuA[] enumC39741IuAArr = {enumC39741IuA, enumC39741IuA2};
        A01 = enumC39741IuAArr;
        A00 = AbstractC269016z.A00(enumC39741IuAArr);
    }

    public EnumC39741IuA(String str, int i) {
        super(str, i);
    }

    public static EnumC39741IuA valueOf(String str) {
        return (EnumC39741IuA) Enum.valueOf(EnumC39741IuA.class, str);
    }

    public static EnumC39741IuA[] values() {
        return (EnumC39741IuA[]) A01.clone();
    }
}
