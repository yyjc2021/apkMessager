package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJS[] A01;
    public static final CJS A02;
    public static final CJS A03;
    public static final CJS A04;

    static {
        CJS cjs = new CJS("Educational", 0);
        A02 = cjs;
        CJS cjs2 = new CJS("NonEducational", 1);
        A03 = cjs2;
        CJS cjs3 = new CJS("NotEligible", 2);
        A04 = cjs3;
        CJS[] cjsArr = {cjs, cjs2, cjs3};
        A01 = cjsArr;
        A00 = AbstractC269016z.A00(cjsArr);
    }

    public CJS(String str, int i) {
    }

    public static CJS valueOf(String str) {
        return (CJS) Enum.valueOf(CJS.class, str);
    }

    public static CJS[] values() {
        return (CJS[]) A01.clone();
    }
}
