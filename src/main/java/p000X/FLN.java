package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLN[] A01;
    public static final FLN A02;
    public static final FLN A03;
    public static final FLN A04;
    public final int value;

    static {
        FLN fln = new FLN("NONE", 0, 0);
        A04 = fln;
        FLN fln2 = new FLN("CONCEPT", 1, 1);
        A02 = fln2;
        FLN fln3 = new FLN("INTENT", 2, 2);
        A03 = fln3;
        FLN[] flnArr = {fln, fln2, fln3};
        A01 = flnArr;
        A00 = AbstractC269016z.A00(flnArr);
    }

    public FLN(String str, int i, int i2) {
        this.value = i2;
    }

    public static FLN valueOf(String str) {
        return (FLN) Enum.valueOf(FLN.class, str);
    }

    public static FLN[] values() {
        return (FLN[]) A01.clone();
    }
}
