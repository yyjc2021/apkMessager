package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJQ[] A01;
    public static final CJQ A02;
    public static final CJQ A03;
    public static final CJQ A04;

    static {
        CJQ cjq = new CJQ("OTC", 0);
        A03 = cjq;
        CJQ cjq2 = new CJQ("OTCAndRecoveryCode", 1);
        A04 = cjq2;
        CJQ cjq3 = new CJQ("Base", 2);
        A02 = cjq3;
        CJQ[] cjqArr = {cjq, cjq2, cjq3};
        A01 = cjqArr;
        A00 = AbstractC269016z.A00(cjqArr);
    }

    public CJQ(String str, int i) {
    }

    public static CJQ valueOf(String str) {
        return (CJQ) Enum.valueOf(CJQ.class, str);
    }

    public static CJQ[] values() {
        return (CJQ[]) A01.clone();
    }
}
