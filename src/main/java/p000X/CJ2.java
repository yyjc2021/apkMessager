package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ2[] A01;
    public static final CJ2 A02;
    public static final CJ2 A03;

    static {
        CJ2 cj2 = new CJ2("LEFT", 0);
        A02 = cj2;
        CJ2 cj22 = new CJ2("RIGHT", 1);
        A03 = cj22;
        CJ2[] cj2Arr = {cj2, cj22};
        A01 = cj2Arr;
        A00 = AbstractC269016z.A00(cj2Arr);
    }

    public CJ2(String str, int i) {
    }

    public static CJ2 valueOf(String str) {
        return (CJ2) Enum.valueOf(CJ2.class, str);
    }

    public static CJ2[] values() {
        return (CJ2[]) A01.clone();
    }
}
