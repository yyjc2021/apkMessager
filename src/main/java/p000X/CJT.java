package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJT[] A01;
    public static final CJT A02;
    public static final CJT A03;
    public static final CJT A04;

    static {
        CJT cjt = new CJT("Init", 0);
        A03 = cjt;
        CJT cjt2 = new CJT("Success", 1);
        A04 = cjt2;
        CJT cjt3 = new CJT("Failed", 2);
        A02 = cjt3;
        CJT[] cjtArr = {cjt, cjt2, cjt3, new CJT("RunningAsync", 3)};
        A01 = cjtArr;
        A00 = AbstractC269016z.A00(cjtArr);
    }

    public CJT(String str, int i) {
    }

    public static CJT valueOf(String str) {
        return (CJT) Enum.valueOf(CJT.class, str);
    }

    public static CJT[] values() {
        return (CJT[]) A01.clone();
    }
}
