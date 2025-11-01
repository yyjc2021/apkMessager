package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJC[] A01;
    public static final CJC A02;
    public static final CJC A03;

    static {
        CJC cjc = new CJC("Primary", 0);
        A03 = cjc;
        CJC cjc2 = new CJC("Dismiss", 1);
        A02 = cjc2;
        CJC[] cjcArr = {cjc, cjc2};
        A01 = cjcArr;
        A00 = AbstractC269016z.A00(cjcArr);
    }

    public CJC(String str, int i) {
    }

    public static CJC valueOf(String str) {
        return (CJC) Enum.valueOf(CJC.class, str);
    }

    public static CJC[] values() {
        return (CJC[]) A01.clone();
    }
}
