package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJA[] A01;
    public static final CJA A02;
    public static final CJA A03;

    static {
        CJA cja = new CJA("AddMusic", 0);
        A03 = cja;
        CJA cja2 = new CJA("AddEasterEgg", 1);
        A02 = cja2;
        CJA[] cjaArr = {cja, cja2};
        A01 = cjaArr;
        A00 = AbstractC269016z.A00(cjaArr);
    }

    public CJA(String str, int i) {
    }

    public static CJA valueOf(String str) {
        return (CJA) Enum.valueOf(CJA.class, str);
    }

    public static CJA[] values() {
        return (CJA[]) A01.clone();
    }
}
