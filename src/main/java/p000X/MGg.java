package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MGg extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGg[] A01;
    public static final MGg A02;
    public static final MGg A03;
    public static final MGg A04;
    public static final MGg A05;
    public static final MGg A06;
    public static final MGg A07;
    public static final MGg A08;
    public static final MGg A09;

    static {
        MGg mGg = new MGg("DEFAULT", 0);
        A02 = mGg;
        MGg mGg2 = new MGg("MESSENGER_PAY", 1);
        A06 = mGg2;
        MGg mGg3 = new MGg("FB4A_PAY", 2);
        A03 = mGg3;
        MGg mGg4 = new MGg("MFS_CASH_OUT", 3);
        A07 = mGg4;
        MGg mGg5 = new MGg("MFS_SEND_TO_CODE", 4);
        A08 = mGg5;
        MGg mGg6 = new MGg("RECEIPT", 5);
        A09 = mGg6;
        MGg mGg7 = new MGg("MARK_PAID", 6);
        A05 = mGg7;
        MGg mGg8 = new MGg("INVOICE_CREATION", 7);
        A04 = mGg8;
        MGg[] mGgArr = {mGg, mGg2, mGg3, mGg4, mGg5, mGg6, mGg7, mGg8, new MGg("C2CRESERVE_REQUEST_PAYMENT", 8)};
        A01 = mGgArr;
        A00 = AbstractC269016z.A00(mGgArr);
    }

    public MGg(String str, int i) {
        super(str, i);
    }

    public static MGg valueOf(String str) {
        return (MGg) Enum.valueOf(MGg.class, str);
    }

    public static MGg[] values() {
        return (MGg[]) A01.clone();
    }
}
