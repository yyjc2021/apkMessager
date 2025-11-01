package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CJB extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJB[] A01;
    public static final CJB A02;
    public static final CJB A03;

    static {
        CJB cjb = new CJB("Creation", 0);
        A03 = cjb;
        CJB cjb2 = new CJB("Consumption", 1);
        A02 = cjb2;
        CJB[] cjbArr = {cjb, cjb2};
        A01 = cjbArr;
        A00 = AbstractC269016z.A00(cjbArr);
    }

    public CJB(String str, int i) {
        super(str, i);
    }

    public static CJB valueOf(String str) {
        return (CJB) Enum.valueOf(CJB.class, str);
    }

    public static CJB[] values() {
        return (CJB[]) A01.clone();
    }
}
