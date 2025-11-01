package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeM[] A01;
    public static final PeM A02;
    public static final PeM A03;
    public static final PeM A04;

    static {
        PeM peM = new PeM("INVOKED", 0);
        A04 = peM;
        PeM peM2 = new PeM("INITIALIZED", 1);
        A03 = peM2;
        PeM peM3 = new PeM("DISPLAYED", 2);
        A02 = peM3;
        PeM[] peMArr = {peM, peM2, peM3};
        A01 = peMArr;
        A00 = AbstractC269016z.A00(peMArr);
    }

    public PeM(String str, int i) {
    }

    public static PeM valueOf(String str) {
        return (PeM) Enum.valueOf(PeM.class, str);
    }

    public static PeM[] values() {
        return (PeM[]) A01.clone();
    }
}
