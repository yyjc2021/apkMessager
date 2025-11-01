package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJH[] A01;
    public static final CJH A02;
    public static final CJH A03;
    public static final CJH A04;

    static {
        CJH cjh = new CJH("SHOW_INITIAL_AI", 0);
        A04 = cjh;
        CJH cjh2 = new CJH("REMIX_IN_PROGRESS", 1);
        A03 = cjh2;
        CJH cjh3 = new CJH("REMIX_COMPLETE", 2);
        A02 = cjh3;
        CJH[] cjhArr = {cjh, cjh2, cjh3};
        A01 = cjhArr;
        A00 = AbstractC269016z.A00(cjhArr);
    }

    public CJH(String str, int i) {
    }

    public static CJH valueOf(String str) {
        return (CJH) Enum.valueOf(CJH.class, str);
    }

    public static CJH[] values() {
        return (CJH[]) A01.clone();
    }
}
