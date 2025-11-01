package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJK[] A01;
    public static final CJK A02;
    public static final CJK A03;
    public static final CJK A04;

    static {
        CJK cjk = new CJK("DEFAULT", 0);
        A02 = cjk;
        CJK cjk2 = new CJK("EXPIRED", 1);
        A03 = cjk2;
        CJK cjk3 = new CJK("SUBMITTED", 2);
        A04 = cjk3;
        CJK[] cjkArr = {cjk, cjk2, cjk3};
        A01 = cjkArr;
        A00 = AbstractC269016z.A00(cjkArr);
    }

    public CJK(String str, int i) {
    }

    public static CJK valueOf(String str) {
        return (CJK) Enum.valueOf(CJK.class, str);
    }

    public static CJK[] values() {
        return (CJK[]) A01.clone();
    }
}
