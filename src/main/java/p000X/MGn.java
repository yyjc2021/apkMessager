package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MGn extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGn[] A01;
    public static final MGn A02;
    public static final MGn A03;
    public static final MGn A04;
    public static final MGn A05;
    public static final MGn A06;
    public static final MGn A07;
    public static final MGn A08;
    public static final MGn A09;
    public static final MGn A0A;
    public static final MGn A0B;
    public static final MGn A0C;
    public static final MGn A0D;
    public static final MGn A0E;

    static {
        MGn mGn = new MGn("BILLING_UNAVAILABLE", 0);
        A02 = mGn;
        MGn mGn2 = new MGn("DEVELOPER_ERROR", 1);
        A03 = mGn2;
        MGn mGn3 = new MGn("ERROR", 2);
        A04 = mGn3;
        MGn mGn4 = new MGn("FEATURE_NOT_SUPPORTED", 3);
        A05 = mGn4;
        MGn mGn5 = new MGn("ITEM_ALREADY_OWNED", 4);
        A06 = mGn5;
        MGn mGn6 = new MGn("ITEM_NOT_OWNED", 5);
        A07 = mGn6;
        MGn mGn7 = new MGn("ITEM_UNAVAILABLE", 6);
        A08 = mGn7;
        MGn mGn8 = new MGn("NETWORK_ERROR", 7);
        A09 = mGn8;
        MGn mGn9 = new MGn("OK", 8);
        A0A = mGn9;
        MGn mGn10 = new MGn("SERVICE_DISCONNECTED", 9);
        A0B = mGn10;
        MGn mGn11 = new MGn("SERVICE_TIMEOUT", 10);
        A0C = mGn11;
        MGn mGn12 = new MGn("SERVICE_UNAVAILABLE", 11);
        A0D = mGn12;
        MGn mGn13 = new MGn("USER_CANCELED", 12);
        A0E = mGn13;
        MGn[] mGnArr = {mGn, mGn2, mGn3, mGn4, mGn5, mGn6, mGn7, mGn8, mGn9, mGn10, mGn11, mGn12, mGn13};
        A01 = mGnArr;
        A00 = AbstractC269016z.A00(mGnArr);
    }

    public MGn(String str, int i) {
        super(str, i);
    }

    public static MGn valueOf(String str) {
        return (MGn) Enum.valueOf(MGn.class, str);
    }

    public static MGn[] values() {
        return (MGn[]) A01.clone();
    }
}
