package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeC[] A01;
    public static final PeC A02;
    public static final PeC A03;
    public static final PeC A04;

    static {
        PeC peC = new PeC("NONE", 0);
        A04 = peC;
        PeC peC2 = new PeC("DEFAULT", 1);
        A02 = peC2;
        PeC peC3 = new PeC("EXTENDED", 2);
        A03 = peC3;
        PeC[] peCArr = {peC, peC2, peC3};
        A01 = peCArr;
        A00 = AbstractC269016z.A00(peCArr);
    }

    public PeC(String str, int i) {
    }

    public static PeC valueOf(String str) {
        return (PeC) Enum.valueOf(PeC.class, str);
    }

    public static PeC[] values() {
        return (PeC[]) A01.clone();
    }
}
