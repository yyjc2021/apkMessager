package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PfX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfX[] A01;
    public static final PfX A02;
    public static final PfX A03;
    public static final PfX A04;
    public static final PfX A05;
    public static final PfX A06;
    public static final PfX A07;
    public final int code;

    static {
        PfX pfX = new PfX("OPEN", 0, 0);
        A05 = pfX;
        PfX pfX2 = new PfX("LOST", 1, 1);
        A03 = pfX2;
        PfX pfX3 = new PfX("REJECTED", 2, 2);
        A07 = pfX3;
        PfX pfX4 = new PfX("NO_ROUTE", 3, 3);
        A04 = pfX4;
        PfX pfX5 = new PfX("OPEN_TO_ADVERTISE", 4, 4);
        A06 = pfX5;
        PfX pfX6 = new PfX("CONNECT", 5, 5);
        A02 = pfX6;
        PfX[] pfXArr = {pfX, pfX2, pfX3, pfX4, pfX5, pfX6, new PfX("ADVERTISEMENT", 6, 128)};
        A01 = pfXArr;
        A00 = AbstractC269016z.A00(pfXArr);
    }

    public PfX(String str, int i, int i2) {
        this.code = i2;
    }

    public static PfX valueOf(String str) {
        return (PfX) Enum.valueOf(PfX.class, str);
    }

    public static PfX[] values() {
        return (PfX[]) A01.clone();
    }
}
