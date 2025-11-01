package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CKO extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKO[] A01;
    public static final CKO A02;
    public static final CKO A03;
    public static final CKO A04;
    public static final CKO A05;
    public static final CKO A06;
    public static final CKO A07;
    public static final CKO A08;
    public static final CKO A09;

    static {
        CKO cko = new CKO("NONE", 0);
        A06 = cko;
        CKO cko2 = new CKO("IDLE", 1);
        A04 = cko2;
        CKO cko3 = new CKO("ZOOM_IN", 2);
        A09 = cko3;
        CKO cko4 = new CKO("HIDE", 3);
        A02 = cko4;
        CKO cko5 = new CKO("HIDE_IMMEDIATE", 4);
        A03 = cko5;
        CKO cko6 = new CKO("PIP", 5);
        A07 = cko6;
        CKO cko7 = new CKO("PIP_OUT", 6);
        A08 = cko7;
        CKO cko8 = new CKO("MODE_RESET", 7);
        A05 = cko8;
        CKO[] ckoArr = {cko, cko2, cko3, cko4, cko5, cko6, cko7, cko8};
        A01 = ckoArr;
        A00 = AbstractC269016z.A00(ckoArr);
    }

    public CKO(String str, int i) {
        super(str, i);
    }

    public static CKO valueOf(String str) {
        return (CKO) Enum.valueOf(CKO.class, str);
    }

    public static CKO[] values() {
        return (CKO[]) A01.clone();
    }
}
