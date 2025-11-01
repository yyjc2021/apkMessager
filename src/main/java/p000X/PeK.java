package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeK[] A01;
    public static final PeK A02;
    public static final PeK A03;
    public static final PeK A04;

    static {
        PeK peK = new PeK("HE", 0);
        A02 = peK;
        PeK peK2 = new PeK("LC", 1);
        A03 = peK2;
        PeK peK3 = new PeK("Main", 2);
        A04 = peK3;
        PeK[] peKArr = {peK, peK2, peK3, new PeK("SSR", 3)};
        A01 = peKArr;
        A00 = AbstractC269016z.A00(peKArr);
    }

    public PeK(String str, int i) {
    }

    public static PeK valueOf(String str) {
        return (PeK) Enum.valueOf(PeK.class, str);
    }

    public static PeK[] values() {
        return (PeK[]) A01.clone();
    }
}
