package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJD[] A01;
    public static final CJD A02;
    public static final CJD A03;

    static {
        CJD cjd = new CJD("HIDDEN", 0);
        A03 = cjd;
        CJD cjd2 = new CJD("DISABLED", 1);
        A02 = cjd2;
        CJD[] cjdArr = {cjd, cjd2, new CJD("GENERATE_QUERY", 2)};
        A01 = cjdArr;
        A00 = AbstractC269016z.A00(cjdArr);
    }

    public CJD(String str, int i) {
    }

    public static CJD valueOf(String str) {
        return (CJD) Enum.valueOf(CJD.class, str);
    }

    public static CJD[] values() {
        return (CJD[]) A01.clone();
    }
}
