package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IwK */
/* loaded from: classes8.dex */
public final class EnumC39875IwK extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39875IwK[] A01;
    public static final EnumC39875IwK A02;
    public static final EnumC39875IwK A03;
    public static final EnumC39875IwK A04;
    public final float value;

    static {
        EnumC39875IwK enumC39875IwK = new EnumC39875IwK("SMALL", 0, 0.99f);
        A04 = enumC39875IwK;
        EnumC39875IwK enumC39875IwK2 = new EnumC39875IwK("MEDIUM", 1, 0.97f);
        A03 = enumC39875IwK2;
        EnumC39875IwK enumC39875IwK3 = new EnumC39875IwK("LARGE", 2, 0.95f);
        A02 = enumC39875IwK3;
        EnumC39875IwK[] enumC39875IwKArr = {enumC39875IwK, enumC39875IwK2, enumC39875IwK3};
        A01 = enumC39875IwKArr;
        A00 = AbstractC269016z.A00(enumC39875IwKArr);
    }

    public EnumC39875IwK(String str, int i, float f) {
        super(str, i);
        this.value = f;
    }

    public static EnumC39875IwK valueOf(String str) {
        return (EnumC39875IwK) Enum.valueOf(EnumC39875IwK.class, str);
    }

    public static EnumC39875IwK[] values() {
        return (EnumC39875IwK[]) A01.clone();
    }
}
