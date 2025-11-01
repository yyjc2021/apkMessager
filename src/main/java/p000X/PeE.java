package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeE[] A01;
    public static final PeE A02;
    public static final PeE A03;
    public static final PeE A04;

    static {
        PeE peE = new PeE("DISABLED", 0);
        A02 = peE;
        PeE peE2 = new PeE("PRIMARY", 1);
        A03 = peE2;
        PeE peE3 = new PeE("SECONDARY", 2);
        A04 = peE3;
        PeE[] peEArr = {peE, peE2, peE3};
        A01 = peEArr;
        A00 = AbstractC269016z.A00(peEArr);
    }

    public PeE(String str, int i) {
    }

    public static PeE valueOf(String str) {
        return (PeE) Enum.valueOf(PeE.class, str);
    }

    public static PeE[] values() {
        return (PeE[]) A01.clone();
    }
}
