package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeS[] A01;
    public static final PeS A02;
    public static final PeS A03;
    public static final PeS A04;
    public static final PeS A05;

    static {
        PeS peS = new PeS("NOT_STARTED", 0);
        A04 = peS;
        PeS peS2 = new PeS("SUCCESS", 1);
        A05 = peS2;
        PeS peS3 = new PeS("FAILURE_NULL_URI", 2);
        A03 = peS3;
        PeS peS4 = new PeS("FAILURE_EMPTY_LIST", 3);
        A02 = peS4;
        PeS[] peSArr = {peS, peS2, peS3, peS4};
        A01 = peSArr;
        A00 = AbstractC269016z.A00(peSArr);
    }

    public PeS(String str, int i) {
    }

    public static PeS valueOf(String str) {
        return (PeS) Enum.valueOf(PeS.class, str);
    }

    public static PeS[] values() {
        return (PeS[]) A01.clone();
    }
}
