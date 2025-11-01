package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJR[] A01;
    public static final CJR A02;
    public static final CJR A03;
    public static final CJR A04;

    static {
        CJR cjr = new CJR("Setup", 0);
        A04 = cjr;
        CJR cjr2 = new CJR("Restore", 1);
        A03 = cjr2;
        CJR cjr3 = new CJR("GenerateNewRecoveryCode", 2);
        A02 = cjr3;
        CJR[] cjrArr = {cjr, cjr2, cjr3};
        A01 = cjrArr;
        A00 = AbstractC269016z.A00(cjrArr);
    }

    public CJR(String str, int i) {
    }

    public static CJR valueOf(String str) {
        return (CJR) Enum.valueOf(CJR.class, str);
    }

    public static CJR[] values() {
        return (CJR[]) A01.clone();
    }
}
