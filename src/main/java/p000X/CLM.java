package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLM[] A01;
    public static final CLM A02;
    public static final CLM A03;
    public static final CLM A04;
    public static final CLM A05;
    public static final CLM A06;
    public static final CLM A07;
    public static final CLM A08;
    public static final CLM A09;
    public final int value;

    static {
        CLM clm = new CLM("PHOTO", 0, 0);
        A05 = clm;
        CLM clm2 = new CLM("VIDEO", 1, 1);
        A09 = clm2;
        CLM clm3 = new CLM("BLUE_POST", 2, 2);
        A02 = clm3;
        CLM clm4 = new CLM("BLUE_POST_MULTI_PHOTO", 3, 3);
        A03 = clm4;
        CLM clm5 = new CLM("CC_XMA", 4, 4);
        A04 = clm5;
        CLM clm6 = new CLM("STORY", 5, 5);
        A07 = clm6;
        CLM clm7 = new CLM("TEXT_ONLY", 6, 6);
        A08 = clm7;
        CLM clm8 = new CLM("POST_XMA", 7, 7);
        A06 = clm8;
        CLM[] clmArr = {clm, clm2, clm3, clm4, clm5, clm6, clm7, clm8};
        A01 = clmArr;
        A00 = AbstractC269016z.A00(clmArr);
    }

    public CLM(String str, int i, int i2) {
        this.value = i2;
    }

    public static CLM valueOf(String str) {
        return (CLM) Enum.valueOf(CLM.class, str);
    }

    public static CLM[] values() {
        return (CLM[]) A01.clone();
    }
}
