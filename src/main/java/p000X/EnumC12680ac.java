package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.0ac */
/* loaded from: classes.dex */
public final class EnumC12680ac extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC12680ac[] A01;
    public static final EnumC12680ac A02;
    public static final EnumC12680ac A03;
    public static final EnumC12680ac A04;

    static {
        EnumC12680ac enumC12680ac = new EnumC12680ac("WARNING", 0);
        A04 = enumC12680ac;
        EnumC12680ac enumC12680ac2 = new EnumC12680ac("ERROR", 1);
        A02 = enumC12680ac2;
        EnumC12680ac enumC12680ac3 = new EnumC12680ac("HIDDEN", 2);
        A03 = enumC12680ac3;
        EnumC12680ac[] enumC12680acArr = {enumC12680ac, enumC12680ac2, enumC12680ac3};
        A01 = enumC12680acArr;
        A00 = AbstractC269016z.A00(enumC12680acArr);
    }

    public static EnumC12680ac valueOf(String str) {
        return (EnumC12680ac) Enum.valueOf(EnumC12680ac.class, str);
    }

    public static EnumC12680ac[] values() {
        return (EnumC12680ac[]) A01.clone();
    }

    public EnumC12680ac(String str, int i) {
        super(str, i);
    }
}
