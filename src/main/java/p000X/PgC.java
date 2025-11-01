package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PgC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PgC[] A01;
    public static final PgC A02;
    public static final PgC A03;
    public static final PgC A04;
    public static final PgC A05;
    public static final PgC A06;
    public static final PgC A07;
    public static final PgC A08;
    public static final PgC A09;
    public static final PgC A0A;
    public static final PgC A0B;
    public static final PgC A0C;
    public static final PgC A0D;
    public static final PgC A0E;

    static {
        PgC pgC = new PgC("LINEAR", 0);
        A0B = pgC;
        PgC pgC2 = new PgC("EASE_IN", 1);
        A08 = pgC2;
        PgC pgC3 = new PgC("EASE_OUT", 2);
        A0A = pgC3;
        PgC pgC4 = new PgC("EASE_IN_OUT", 3);
        A09 = pgC4;
        PgC pgC5 = new PgC("CUBIC_EASE_IN", 4);
        A05 = pgC5;
        PgC pgC6 = new PgC("CUBIC_EASE_OUT", 5);
        A07 = pgC6;
        PgC pgC7 = new PgC("CUBIC_EASE_IN_OUT", 6);
        A06 = pgC7;
        PgC pgC8 = new PgC("QUAD_EASE_IN", 7);
        A0C = pgC8;
        PgC pgC9 = new PgC("QUAD_EASE_OUT", 8);
        A0E = pgC9;
        PgC pgC10 = new PgC("QUAD_EASE_IN_OUT", 9);
        A0D = pgC10;
        PgC pgC11 = new PgC("BOUNCE_1", 10);
        A02 = pgC11;
        PgC pgC12 = new PgC("BOUNCE_2", 11);
        A03 = pgC12;
        PgC pgC13 = new PgC("BOUNCE_3", 12);
        A04 = pgC13;
        PgC[] pgCArr = {pgC, pgC2, pgC3, pgC4, pgC5, pgC6, pgC7, pgC8, pgC9, pgC10, pgC11, pgC12, pgC13};
        A01 = pgCArr;
        A00 = AbstractC269016z.A00(pgCArr);
    }

    public PgC(String str, int i) {
    }

    public static PgC valueOf(String str) {
        return (PgC) Enum.valueOf(PgC.class, str);
    }

    public static PgC[] values() {
        return (PgC[]) A01.clone();
    }

    public final Integer A00() {
        switch (ordinal()) {
            case 0:
                return C0RG.A00;
            case 1:
                return C0RG.A01;
            case 2:
                return C0RG.A0C;
            case 3:
                return C0RG.A0N;
            case 4:
                return C0RG.A0Y;
            case 5:
                return C0RG.A0j;
            case 6:
                return C0RG.A0u;
            case 7:
                return C0RG.A15;
            case 8:
                return C0RG.A1G;
            case 9:
                return C0RG.A1O;
            case 10:
                return C0RG.A02;
            case 11:
                return C0RG.A03;
            case 12:
                return C0RG.A04;
            default:
                throw C18N.A16();
        }
    }
}
