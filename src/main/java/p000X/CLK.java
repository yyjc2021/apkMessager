package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLK[] A01;
    public static final CLK A02;
    public static final CLK A03;
    public static final CLK A04;
    public static final CLK A05;
    public static final CLK A06;
    public static final CLK A07;
    public final int valueResId;

    static {
        CLK clk = new CLK("APP", 0, 2132033552);
        A02 = clk;
        CLK clk2 = new CLK("NON_APP", 1, 2132033556);
        A05 = clk2;
        CLK clk3 = new CLK("AVAILABLE_ON_DEVICE", 2, 2132033553);
        A03 = clk3;
        CLK clk4 = new CLK("PHOTOS", 3, 2132033557);
        A06 = clk4;
        CLK clk5 = new CLK("VIDEOS", 4, 2132033558);
        A07 = clk5;
        CLK clk6 = new CLK("FILES", 5, 2132033554);
        A04 = clk6;
        CLK[] clkArr = {clk, clk2, clk3, clk4, clk5, clk6, new CLK("MESSAGES", 6, 2132033555)};
        A01 = clkArr;
        A00 = AbstractC269016z.A00(clkArr);
    }

    public CLK(String str, int i, int i2) {
        this.valueResId = i2;
    }

    public static CLK valueOf(String str) {
        return (CLK) Enum.valueOf(CLK.class, str);
    }

    public static CLK[] values() {
        return (CLK[]) A01.clone();
    }
}
