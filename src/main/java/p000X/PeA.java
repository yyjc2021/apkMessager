package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeA[] A01;
    public static final PeA A02;
    public static final PeA A03;
    public static final PeA A04;

    static {
        PeA peA = new PeA("BLOCKED_AND_USER_NOT_NOTIFIED", 0);
        A03 = peA;
        PeA peA2 = new PeA("BLOCKED_AND_USER_NOTIFIED", 1);
        A02 = peA2;
        PeA peA3 = new PeA("ENABLED", 2);
        A04 = peA3;
        PeA[] peAArr = {peA, peA2, peA3};
        A01 = peAArr;
        A00 = AbstractC269016z.A00(peAArr);
    }

    public PeA(String str, int i) {
    }

    public static PeA valueOf(String str) {
        return (PeA) Enum.valueOf(PeA.class, str);
    }

    public static PeA[] values() {
        return (PeA[]) A01.clone();
    }
}
