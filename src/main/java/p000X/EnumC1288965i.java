package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.65i */
/* loaded from: classes4.dex */
public final class EnumC1288965i extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1288965i[] A01;
    public static final EnumC1288965i A02;
    public static final EnumC1288965i A03;

    static {
        EnumC1288965i enumC1288965i = new EnumC1288965i("ELIGIBLE", 0);
        A02 = enumC1288965i;
        EnumC1288965i enumC1288965i2 = new EnumC1288965i("INELIGIBLE", 1);
        A03 = enumC1288965i2;
        EnumC1288965i[] enumC1288965iArr = {enumC1288965i, enumC1288965i2};
        A01 = enumC1288965iArr;
        A00 = AbstractC269016z.A00(enumC1288965iArr);
    }

    public EnumC1288965i(String str, int i) {
        super(str, i);
    }

    public static EnumC1288965i valueOf(String str) {
        return (EnumC1288965i) Enum.valueOf(EnumC1288965i.class, str);
    }

    public static EnumC1288965i[] values() {
        return (EnumC1288965i[]) A01.clone();
    }
}
