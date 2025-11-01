package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeI[] A01;
    public static final PeI A02;
    public static final PeI A03;
    public static final PeI A04;

    static {
        PeI peI = new PeI("DEFAULT", 0);
        A02 = peI;
        PeI peI2 = new PeI("PREFETCH", 1);
        A03 = peI2;
        PeI peI3 = new PeI("TIME_TO_LIVE", 2);
        A04 = peI3;
        PeI[] peIArr = {peI, peI2, peI3};
        A01 = peIArr;
        A00 = AbstractC269016z.A00(peIArr);
    }

    public PeI(String str, int i) {
    }

    public static PeI valueOf(String str) {
        return (PeI) Enum.valueOf(PeI.class, str);
    }

    public static PeI[] values() {
        return (PeI[]) A01.clone();
    }
}
