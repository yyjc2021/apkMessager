package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJY[] A01;
    public static final CJY A02;
    public static final CJY A03;
    public static final CJY A04;

    static {
        CJY cjy = new CJY("ERROR", 0);
        A02 = cjy;
        CJY cjy2 = new CJY("LOADING", 1);
        A04 = cjy2;
        CJY cjy3 = new CJY("LOADED", 2);
        A03 = cjy3;
        CJY[] cjyArr = {cjy, cjy2, cjy3};
        A01 = cjyArr;
        A00 = AbstractC269016z.A00(cjyArr);
    }

    public CJY(String str, int i) {
    }

    public static CJY valueOf(String str) {
        return (CJY) Enum.valueOf(CJY.class, str);
    }

    public static CJY[] values() {
        return (CJY[]) A01.clone();
    }
}
