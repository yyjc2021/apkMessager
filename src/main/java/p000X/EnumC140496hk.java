package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6hk */
/* loaded from: classes4.dex */
public final class EnumC140496hk extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC140496hk[] A01;
    public static final EnumC140496hk A02;
    public static final EnumC140496hk A03;
    public static final EnumC140496hk A04;

    static {
        EnumC140496hk enumC140496hk = new EnumC140496hk("INTERCEPT_TOUCH_EVENT", 0);
        A04 = enumC140496hk;
        EnumC140496hk enumC140496hk2 = new EnumC140496hk("IGNORE_TOUCH_EVENT", 1);
        A03 = enumC140496hk2;
        EnumC140496hk enumC140496hk3 = new EnumC140496hk("CALL_SUPER", 2);
        A02 = enumC140496hk3;
        EnumC140496hk[] enumC140496hkArr = {enumC140496hk, enumC140496hk2, enumC140496hk3};
        A01 = enumC140496hkArr;
        A00 = AbstractC269016z.A00(enumC140496hkArr);
    }

    public EnumC140496hk(String str, int i) {
        super(str, i);
    }

    public static EnumC140496hk valueOf(String str) {
        return (EnumC140496hk) Enum.valueOf(EnumC140496hk.class, str);
    }

    public static EnumC140496hk[] values() {
        return (EnumC140496hk[]) A01.clone();
    }
}
