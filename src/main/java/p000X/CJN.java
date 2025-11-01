package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJN[] A01;
    public static final CJN A02;
    public static final CJN A03;
    public static final CJN A04;

    static {
        CJN cjn = new CJN("CHAT_FOLDER_TYPE_INIT", 0);
        A03 = cjn;
        CJN cjn2 = new CJN("CHAT_FOLDER_TYPE_COMBINED", 1);
        A02 = cjn2;
        CJN cjn3 = new CJN("CHAT_FOLDER_TYPE_SEPARATED", 2);
        A04 = cjn3;
        CJN[] cjnArr = {cjn, cjn2, cjn3};
        A01 = cjnArr;
        A00 = AbstractC269016z.A00(cjnArr);
    }

    public CJN(String str, int i) {
    }

    public static CJN valueOf(String str) {
        return (CJN) Enum.valueOf(CJN.class, str);
    }

    public static CJN[] values() {
        return (CJN[]) A01.clone();
    }
}
