package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pf7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pf7[] A01;
    public static final Pf7 A02;
    public static final Pf7 A03;
    public final int level;

    static {
        Pf7 pf7 = new Pf7("LOW_END", 0, 1);
        A02 = pf7;
        Pf7 pf72 = new Pf7("MID_END", 1, 2);
        A03 = pf72;
        Pf7[] pf7Arr = {pf7, pf72, new Pf7("HIGH_END", 2, 3)};
        A01 = pf7Arr;
        A00 = AbstractC269016z.A00(pf7Arr);
    }

    public Pf7(String str, int i, int i2) {
        this.level = i2;
    }

    public static Pf7 valueOf(String str) {
        return (Pf7) Enum.valueOf(Pf7.class, str);
    }

    public static Pf7[] values() {
        return (Pf7[]) A01.clone();
    }
}
