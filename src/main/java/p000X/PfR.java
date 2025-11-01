package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PfR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfR[] A01;
    public static final PfR A02;
    public static final PfR A03;
    public static final PfR A04;
    public static final PfR A05;
    public final int value;

    static {
        PfR pfR = new PfR("AUDIO", 0, 1);
        A02 = pfR;
        PfR pfR2 = new PfR("VIDEO", 1, 2);
        A05 = pfR2;
        PfR pfR3 = new PfR("MIXED", 2, 3);
        A04 = pfR3;
        PfR pfR4 = new PfR("INVALID", 3, -1);
        A03 = pfR4;
        PfR[] pfRArr = {pfR, pfR2, pfR3, pfR4};
        A01 = pfRArr;
        A00 = AbstractC269016z.A00(pfRArr);
    }

    public PfR(String str, int i, int i2) {
        this.value = i2;
    }

    public static PfR valueOf(String str) {
        return (PfR) Enum.valueOf(PfR.class, str);
    }

    public static PfR[] values() {
        return (PfR[]) A01.clone();
    }
}
