package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLN[] A01;
    public static final CLN A02;
    public static final CLN A03;
    public static final CLN A04;
    public static final CLN A05;
    public static final CLN A06;
    public static final CLN A07;
    public static final CLN A08;
    public static final CLN A09;
    public final int rank;

    static {
        CLN cln = new CLN("DETAILS", 0, 1);
        A03 = cln;
        CLN cln2 = new CLN("SETTINGS", 1, 2);
        A09 = cln2;
        CLN cln3 = new CLN("FEEDBACK", 2, 3);
        A05 = cln3;
        CLN cln4 = new CLN("E2EE", 3, 4);
        A04 = cln4;
        CLN cln5 = new CLN("ROSTER", 4, 5);
        A07 = cln5;
        CLN cln6 = new CLN("ADD_PEOPLE", 5, 6);
        A02 = cln6;
        CLN cln7 = new CLN("SCREEN_SHARING", 6, 7);
        A08 = cln7;
        CLN cln8 = new CLN("OVERREACT", 7, 8);
        A06 = cln8;
        CLN[] clnArr = {cln, cln2, cln3, cln4, cln5, cln6, cln7, cln8};
        A01 = clnArr;
        A00 = AbstractC269016z.A00(clnArr);
    }

    public CLN(String str, int i, int i2) {
        this.rank = i2;
    }

    public static CLN valueOf(String str) {
        return (CLN) Enum.valueOf(CLN.class, str);
    }

    public static CLN[] values() {
        return (CLN[]) A01.clone();
    }
}
