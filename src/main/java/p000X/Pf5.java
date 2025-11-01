package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pf5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pf5[] A01;
    public static final Pf5 A02;
    public static final Pf5 A03;
    public final String value;

    static {
        Pf5 pf5 = new Pf5("GENERAL", 0, "general");
        A03 = pf5;
        Pf5 pf52 = new Pf5("ADDITIONAL", 1, "additional");
        A02 = pf52;
        Pf5[] pf5Arr = {pf5, pf52, new Pf5("DISABLED", 2, "disabled")};
        A01 = pf5Arr;
        A00 = AbstractC269016z.A00(pf5Arr);
    }

    public Pf5(String str, int i, String str2) {
        this.value = str2;
    }

    public static Pf5 valueOf(String str) {
        return (Pf5) Enum.valueOf(Pf5.class, str);
    }

    public static Pf5[] values() {
        return (Pf5[]) A01.clone();
    }
}
