package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLB[] A01;
    public static final CLB A02;
    public static final CLB A03;
    public static final CLB A04;
    public static final CLB A05;
    public final CLS type;

    static {
        CLB clb = new CLB(CLS.A06, "Gdrive", 0);
        A03 = clb;
        CLB clb2 = new CLB(CLS.A08, "Pin", 1);
        A05 = clb2;
        CLB clb3 = new CLB(CLS.A0E, "FortyDigitCode", 2);
        A02 = clb3;
        CLB clb4 = new CLB(null, "OTC", 3);
        A04 = clb4;
        CLB[] clbArr = {clb, clb2, clb3, clb4};
        A01 = clbArr;
        A00 = AbstractC269016z.A00(clbArr);
    }

    public CLB(CLS cls, String str, int i) {
        this.type = cls;
    }

    public static CLB valueOf(String str) {
        return (CLB) Enum.valueOf(CLB.class, str);
    }

    public static CLB[] values() {
        return (CLB[]) A01.clone();
    }
}
