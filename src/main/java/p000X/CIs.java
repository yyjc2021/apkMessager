package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIs[] A01;
    public static final CIs A02;
    public static final CIs A03;

    static {
        CIs cIs = new CIs("FinishNux", 0);
        A02 = cIs;
        CIs cIs2 = new CIs("ShowDeleteDialog", 1);
        A03 = cIs2;
        CIs[] cIsArr = {cIs, cIs2};
        A01 = cIsArr;
        A00 = AbstractC269016z.A00(cIsArr);
    }

    public CIs(String str, int i) {
    }

    public static CIs valueOf(String str) {
        return (CIs) Enum.valueOf(CIs.class, str);
    }

    public static CIs[] values() {
        return (CIs[]) A01.clone();
    }
}
