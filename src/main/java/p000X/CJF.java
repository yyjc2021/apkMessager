package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJF[] A01;
    public static final CJF A02;
    public static final CJF A03;

    static {
        CJF cjf = new CJF("ALL", 0);
        A02 = cjf;
        CJF cjf2 = new CJF("TEXT_ONLY", 1);
        A03 = cjf2;
        CJF[] cjfArr = {cjf, cjf2};
        A01 = cjfArr;
        A00 = AbstractC269016z.A00(cjfArr);
    }

    public CJF(String str, int i) {
    }

    public static CJF valueOf(String str) {
        return (CJF) Enum.valueOf(CJF.class, str);
    }

    public static CJF[] values() {
        return (CJF[]) A01.clone();
    }
}
