package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.2pR */
/* loaded from: classes2.dex */
public final class EnumC60882pR extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC60882pR[] A01;
    public static final EnumC60882pR A02;
    public static final EnumC60882pR A03;
    public static final EnumC60882pR A04;
    public static final EnumC60882pR A05;
    public static final EnumC60882pR A06;
    public static final EnumC60882pR A07;
    public static final EnumC60882pR A08;
    public static final EnumC60882pR A09;
    public static final EnumC60882pR A0A;

    static {
        EnumC60882pR enumC60882pR = new EnumC60882pR("FOREGROUND", 0);
        A04 = enumC60882pR;
        EnumC60882pR enumC60882pR2 = new EnumC60882pR("PREFETCH", 1);
        A08 = enumC60882pR2;
        EnumC60882pR enumC60882pR3 = new EnumC60882pR("LOAD_ONLY", 2);
        A05 = enumC60882pR3;
        EnumC60882pR enumC60882pR4 = new EnumC60882pR("SYSTEM_PREFETCH", 3);
        A09 = enumC60882pR4;
        EnumC60882pR enumC60882pR5 = new EnumC60882pR("FALLBACK_DOWNLOAD", 4);
        A03 = enumC60882pR5;
        EnumC60882pR enumC60882pR6 = new EnumC60882pR("MERGED", 5);
        A06 = enumC60882pR6;
        EnumC60882pR enumC60882pR7 = new EnumC60882pR("BACKGROUND", 6);
        A02 = enumC60882pR7;
        EnumC60882pR enumC60882pR8 = new EnumC60882pR("OPTIMISTIC_LOAD", 7);
        A07 = enumC60882pR8;
        EnumC60882pR enumC60882pR9 = new EnumC60882pR("UNINSTALL", 8);
        A0A = enumC60882pR9;
        EnumC60882pR[] enumC60882pRArr = {enumC60882pR, enumC60882pR2, enumC60882pR3, enumC60882pR4, enumC60882pR5, enumC60882pR6, enumC60882pR7, enumC60882pR8, enumC60882pR9};
        A01 = enumC60882pRArr;
        A00 = AbstractC269016z.A00(enumC60882pRArr);
    }

    public EnumC60882pR(String str, int i) {
        super(str, i);
    }

    public static EnumC60882pR valueOf(String str) {
        return (EnumC60882pR) Enum.valueOf(EnumC60882pR.class, str);
    }

    public static EnumC60882pR[] values() {
        return (EnumC60882pR[]) A01.clone();
    }
}
