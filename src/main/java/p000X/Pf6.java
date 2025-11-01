package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pf6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pf6[] A01;
    public static final Pf6 A02;
    public static final Pf6 A03;
    public final int color;

    static {
        Pf6 pf6 = new Pf6("LIGHT", 0, -1);
        A03 = pf6;
        Pf6 pf62 = new Pf6("DARK", 1, -16777216);
        A02 = pf62;
        Pf6[] pf6Arr = {pf6, pf62};
        A01 = pf6Arr;
        A00 = AbstractC269016z.A00(pf6Arr);
    }

    public Pf6(String str, int i, int i2) {
        this.color = i2;
    }

    public static Pf6 valueOf(String str) {
        return (Pf6) Enum.valueOf(Pf6.class, str);
    }

    public static Pf6[] values() {
        return (Pf6[]) A01.clone();
    }
}
