package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJM[] A01;
    public static final CJM A02;
    public static final CJM A03;
    public static final CJM A04;

    static {
        CJM cjm = new CJM("PUBLIC_BROADCAST", 0);
        A04 = cjm;
        CJM cjm2 = new CJM("PUBLIC", 1);
        A03 = cjm2;
        CJM cjm3 = new CJM("OTHER", 2);
        A02 = cjm3;
        CJM[] cjmArr = {cjm, cjm2, cjm3};
        A01 = cjmArr;
        A00 = AbstractC269016z.A00(cjmArr);
    }

    public CJM(String str, int i) {
    }

    public static CJM valueOf(String str) {
        return (CJM) Enum.valueOf(CJM.class, str);
    }

    public static CJM[] values() {
        return (CJM[]) A01.clone();
    }
}
