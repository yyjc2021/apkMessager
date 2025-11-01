package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJJ[] A01;
    public static final CJJ A02;
    public static final CJJ A03;
    public static final CJJ A04;

    static {
        CJJ cjj = new CJJ("SETTINGS", 0);
        A02 = cjj;
        CJJ cjj2 = new CJJ("THREAD_HEADER", 1);
        A04 = cjj2;
        CJJ cjj3 = new CJJ("THREAD_DETAILS", 2);
        A03 = cjj3;
        CJJ[] cjjArr = {cjj, cjj2, cjj3};
        A01 = cjjArr;
        A00 = AbstractC269016z.A00(cjjArr);
    }

    public CJJ(String str, int i) {
    }

    public static CJJ valueOf(String str) {
        return (CJJ) Enum.valueOf(CJJ.class, str);
    }

    public static CJJ[] values() {
        return (CJJ[]) A01.clone();
    }
}
