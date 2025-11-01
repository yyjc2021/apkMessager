package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeF {
    public static final PeF A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PeF[] A02;
    public static final PeF A03;
    public static final PeF A04;

    static {
        PeF peF = new PeF("ONE_SIDE", 0);
        A03 = peF;
        PeF peF2 = new PeF("TWO_SIDES", 1);
        A04 = peF2;
        PeF[] peFArr = {peF, peF2};
        A02 = peFArr;
        A01 = AbstractC269016z.A00(peFArr);
        A00 = peF;
    }

    public PeF(String str, int i) {
    }

    public static PeF valueOf(String str) {
        return (PeF) Enum.valueOf(PeF.class, str);
    }

    public static PeF[] values() {
        return (PeF[]) A02.clone();
    }
}
