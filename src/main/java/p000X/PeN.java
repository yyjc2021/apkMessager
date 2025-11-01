package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeN[] A01;
    public static final PeN A02;
    public static final PeN A03;
    public static final PeN A04;
    public static final PeN A05;

    static {
        PeN peN = new PeN("COMPLETE", 0);
        A02 = peN;
        PeN peN2 = new PeN("ERROR", 1);
        A03 = peN2;
        PeN peN3 = new PeN("IN_PROGRESS", 2);
        A04 = peN3;
        PeN peN4 = new PeN("NONE", 3);
        A05 = peN4;
        PeN[] peNArr = {peN, peN2, peN3, peN4};
        A01 = peNArr;
        A00 = AbstractC269016z.A00(peNArr);
    }

    public PeN(String str, int i) {
    }

    public static PeN valueOf(String str) {
        return (PeN) Enum.valueOf(PeN.class, str);
    }

    public static PeN[] values() {
        return (PeN[]) A01.clone();
    }
}
