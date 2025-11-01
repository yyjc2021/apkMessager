package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJE[] A01;
    public static final CJE A02;
    public static final CJE A03;

    static {
        CJE cje = new CJE("SIGNAL_ARGS", 0);
        A03 = cje;
        CJE cje2 = new CJE("DEPENDENCIES", 1);
        A02 = cje2;
        CJE[] cjeArr = {cje, cje2, new CJE("CURRENT_SIGNAL", 2)};
        A01 = cjeArr;
        A00 = AbstractC269016z.A00(cjeArr);
    }

    public CJE(String str, int i) {
    }

    public static CJE valueOf(String str) {
        return (CJE) Enum.valueOf(CJE.class, str);
    }

    public static CJE[] values() {
        return (CJE[]) A01.clone();
    }
}
