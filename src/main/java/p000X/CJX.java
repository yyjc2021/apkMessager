package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJX[] A01;
    public static final CJX A02;
    public static final CJX A03;
    public static final CJX A04;

    static {
        CJX cjx = new CJX("DECLINE_PENDING_JOINER", 0);
        A03 = cjx;
        CJX cjx2 = new CJX("APPROVE_PENDING_JOINER", 1);
        A02 = cjx2;
        CJX cjx3 = new CJX("VIEW_PROFILE", 2);
        A04 = cjx3;
        CJX[] cjxArr = {cjx, cjx2, cjx3};
        A01 = cjxArr;
        A00 = AbstractC269016z.A00(cjxArr);
    }

    public CJX(String str, int i) {
    }

    public static CJX valueOf(String str) {
        return (CJX) Enum.valueOf(CJX.class, str);
    }

    public static CJX[] values() {
        return (CJX[]) A01.clone();
    }
}
