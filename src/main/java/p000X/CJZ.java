package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJZ[] A01;
    public static final CJZ A02;
    public static final CJZ A03;
    public static final CJZ A04;

    static {
        CJZ cjz = new CJZ("SETTINGS", 0);
        A04 = cjz;
        CJZ cjz2 = new CJZ("QP", 1);
        A03 = cjz2;
        CJZ cjz3 = new CJZ("NOTIFICATION", 2);
        A02 = cjz3;
        CJZ[] cjzArr = {cjz, cjz2, cjz3, new CJZ("NA", 3)};
        A01 = cjzArr;
        A00 = AbstractC269016z.A00(cjzArr);
    }

    public CJZ(String str, int i) {
    }

    public static CJZ valueOf(String str) {
        return (CJZ) Enum.valueOf(CJZ.class, str);
    }

    public static CJZ[] values() {
        return (CJZ[]) A01.clone();
    }
}
