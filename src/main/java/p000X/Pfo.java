package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pfo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pfo[] A01;
    public static final Pfo A02;
    public static final Pfo A03;
    public static final Pfo A04;
    public static final Pfo A05;
    public static final Pfo A06;
    public static final Pfo A07;
    public static final Pfo A08;
    public static final Pfo A09;
    public static final Pfo A0A;
    public static final Pfo A0B;
    public static final Pfo A0C;
    public static final Pfo A0D;
    public static final Pfo A0E;
    public final int value;

    static {
        Pfo pfo = new Pfo("NONE", 0, -1);
        A07 = pfo;
        Pfo pfo2 = new Pfo("CLEAR_ALL", 1, 0);
        A02 = pfo2;
        Pfo pfo3 = new Pfo("CLEAR_HERO_POOL", 2, 1);
        A04 = pfo3;
        Pfo pfo4 = new Pfo("CLEAR_WARMUP_POOL", 3, 2);
        A05 = pfo4;
        Pfo pfo5 = new Pfo("CLEAR_CODEC_POOL", 4, 3);
        A03 = pfo5;
        Pfo pfo6 = new Pfo("TRIM_HERO_POOL_2", 5, 4);
        A0B = pfo6;
        Pfo pfo7 = new Pfo("TRIM_HERO_POOL_1", 6, 5);
        A08 = pfo7;
        Pfo pfo8 = new Pfo("TRIM_HERO_POOL_2_CLEAR_WARM_UP", 7, 6);
        A0D = pfo8;
        Pfo pfo9 = new Pfo("TRIM_HERO_POOL_1_CLEAR_WARM_UP", 8, 7);
        A09 = pfo9;
        Pfo pfo10 = new Pfo("CLEAR_WARM_UP_AND_CODEC_POOL", 9, 8);
        A06 = pfo10;
        Pfo pfo11 = new Pfo("TRIM_HERO_POOL_2_CLEAR_WARM_UP_AND_CODEC_POOL", 10, 9);
        A0E = pfo11;
        Pfo pfo12 = new Pfo("TRIM_HERO_POOL_1_CLEAR_WARM_UP_AND_CODEC_POOL", 11, 10);
        A0A = pfo12;
        Pfo pfo13 = new Pfo("TRIM_HERO_POOL_2_CLEAR_CODEC_POOL", 12, 11);
        A0C = pfo13;
        Pfo[] pfoArr = {pfo, pfo2, pfo3, pfo4, pfo5, pfo6, pfo7, pfo8, pfo9, pfo10, pfo11, pfo12, pfo13, new Pfo("TRIM_HERO_POOL_1_CLEAR_CODEC_POOL", 13, 12)};
        A01 = pfoArr;
        A00 = AbstractC269016z.A00(pfoArr);
    }

    public Pfo(String str, int i, int i2) {
        this.value = i2;
    }

    public static Pfo valueOf(String str) {
        return (Pfo) Enum.valueOf(Pfo.class, str);
    }

    public static Pfo[] values() {
        return (Pfo[]) A01.clone();
    }
}
