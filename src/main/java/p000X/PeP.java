package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeP[] A01;
    public static final PeP A02;
    public static final PeP A03;
    public static final PeP A04;
    public static final PeP A05;

    static {
        PeP peP = new PeP("ACTIVE_EMPTY", 0);
        A03 = peP;
        PeP peP2 = new PeP("ACTIVE_HAS_DRAWING", 1);
        A04 = peP2;
        PeP peP3 = new PeP("ACTIVE_DRAWING", 2);
        A02 = peP3;
        PeP peP4 = new PeP("RESET", 3);
        A05 = peP4;
        PeP[] pePArr = {peP, peP2, peP3, peP4};
        A01 = pePArr;
        A00 = AbstractC269016z.A00(pePArr);
    }

    public PeP(String str, int i) {
    }

    public static PeP valueOf(String str) {
        return (PeP) Enum.valueOf(PeP.class, str);
    }

    public static PeP[] values() {
        return (PeP[]) A01.clone();
    }
}
