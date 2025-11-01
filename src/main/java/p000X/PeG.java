package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeG[] A01;
    public static final PeG A02;
    public static final PeG A03;
    public static final PeG A04;

    static {
        PeG peG = new PeG("DETECTOR", 0);
        A03 = peG;
        PeG peG2 = new PeG("RECOGNIZER", 1);
        A04 = peG2;
        PeG peG3 = new PeG("CONFIGURATION", 2);
        A02 = peG3;
        PeG[] peGArr = {peG, peG2, peG3};
        A01 = peGArr;
        A00 = AbstractC269016z.A00(peGArr);
    }

    public PeG(String str, int i) {
    }

    public static PeG valueOf(String str) {
        return (PeG) Enum.valueOf(PeG.class, str);
    }

    public static PeG[] values() {
        return (PeG[]) A01.clone();
    }
}
