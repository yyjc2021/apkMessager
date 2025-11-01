package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeB[] A01;
    public static final PeB A02;
    public static final PeB A03;
    public static final PeB A04;

    static {
        PeB peB = new PeB("Photo", 0);
        A03 = peB;
        PeB peB2 = new PeB("Video", 1);
        A04 = peB2;
        PeB peB3 = new PeB("File", 2);
        A02 = peB3;
        PeB[] peBArr = {peB, peB2, peB3};
        A01 = peBArr;
        A00 = AbstractC269016z.A00(peBArr);
    }

    public PeB(String str, int i) {
    }

    public static PeB valueOf(String str) {
        return (PeB) Enum.valueOf(PeB.class, str);
    }

    public static PeB[] values() {
        return (PeB[]) A01.clone();
    }
}
