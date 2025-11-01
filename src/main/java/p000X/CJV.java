package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJV[] A01;
    public static final CJV A02;
    public static final CJV A03;
    public static final CJV A04;

    static {
        CJV cjv = new CJV("NONE", 0);
        A02 = cjv;
        CJV cjv2 = new CJV("SUBMIT", 1);
        A04 = cjv2;
        CJV cjv3 = new CJV("REFRESH", 2);
        A03 = cjv3;
        CJV[] cjvArr = {cjv, cjv2, cjv3};
        A01 = cjvArr;
        A00 = AbstractC269016z.A00(cjvArr);
    }

    public CJV(String str, int i) {
    }

    public static CJV valueOf(String str) {
        return (CJV) Enum.valueOf(CJV.class, str);
    }

    public static CJV[] values() {
        return (CJV[]) A01.clone();
    }
}
