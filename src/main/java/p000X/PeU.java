package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeU[] A01;
    public static final PeU A02;
    public static final PeU A03;
    public static final PeU A04;
    public static final PeU A05;

    static {
        PeU peU = new PeU("RAW", 0);
        A03 = peU;
        PeU peU2 = new PeU("SEGMENTED_TRANSCODE", 1);
        A05 = peU2;
        PeU peU3 = new PeU("NON_SEGMENTED_TRANSCODE", 2);
        A02 = peU3;
        PeU peU4 = new PeU("RESIZED_PTV", 3);
        A04 = peU4;
        PeU[] peUArr = {peU, peU2, peU3, peU4};
        A01 = peUArr;
        A00 = AbstractC269016z.A00(peUArr);
    }

    public PeU(String str, int i) {
    }

    public static PeU valueOf(String str) {
        return (PeU) Enum.valueOf(PeU.class, str);
    }

    public static PeU[] values() {
        return (PeU[]) A01.clone();
    }
}
