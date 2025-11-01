package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public abstract class PfA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfA[] A01;
    public static final PfA A02;
    public static final PfA A03;
    public static final PfA A04;
    public final long value;

    static {
        PfA pfA = new PfA() { // from class: X.P0V
        };
        A04 = pfA;
        PfA pfA2 = new PfA() { // from class: X.P0T
        };
        A02 = pfA2;
        PfA pfA3 = new PfA() { // from class: X.P0U
        };
        A03 = pfA3;
        PfA[] pfAArr = {pfA, pfA2, pfA3};
        A01 = pfAArr;
        A00 = AbstractC269016z.A00(pfAArr);
    }

    public PfA(String str, int i, long j) {
        this.value = j;
    }

    public static PfA valueOf(String str) {
        return (PfA) Enum.valueOf(PfA.class, str);
    }

    public static PfA[] values() {
        return (PfA[]) A01.clone();
    }
}
