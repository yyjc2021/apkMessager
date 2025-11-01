package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJG[] A01;
    public static final CJG A02;
    public static final CJG A03;
    public static final CJG A04;

    static {
        CJG cjg = new CJG("LOAD_FAILED", 0);
        A03 = cjg;
        CJG cjg2 = new CJG("BLUR_FAILED", 1);
        A02 = cjg2;
        CJG cjg3 = new CJG("SUCCESS", 2);
        A04 = cjg3;
        CJG[] cjgArr = {cjg, cjg2, cjg3};
        A01 = cjgArr;
        A00 = AbstractC269016z.A00(cjgArr);
    }

    public CJG(String str, int i) {
    }

    public static CJG valueOf(String str) {
        return (CJG) Enum.valueOf(CJG.class, str);
    }

    public static CJG[] values() {
        return (CJG[]) A01.clone();
    }
}
