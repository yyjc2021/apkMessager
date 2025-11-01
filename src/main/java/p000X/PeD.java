package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeD[] A01;
    public static final PeD A02;
    public static final PeD A03;
    public static final PeD A04;

    static {
        PeD peD = new PeD("PEOPLE_SEARCH", 0);
        A04 = peD;
        PeD peD2 = new PeD("MESSAGE_SEARCH", 1);
        A03 = peD2;
        PeD peD3 = new PeD("LABEL_SEARCH", 2);
        A02 = peD3;
        PeD[] peDArr = {peD, peD2, peD3, new PeD("ALL_SEARCHES", 3)};
        A01 = peDArr;
        A00 = AbstractC269016z.A00(peDArr);
    }

    public PeD(String str, int i) {
    }

    public static PeD valueOf(String str) {
        return (PeD) Enum.valueOf(PeD.class, str);
    }

    public static PeD[] values() {
        return (PeD[]) A01.clone();
    }
}
