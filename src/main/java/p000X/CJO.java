package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJO[] A01;
    public static final CJO A02;
    public static final CJO A03;
    public static final CJO A04;

    static {
        CJO cjo = new CJO("LOADING", 0);
        A04 = cjo;
        CJO cjo2 = new CJO("COMPLETED", 1);
        A02 = cjo2;
        CJO cjo3 = new CJO("ERROR", 2);
        A03 = cjo3;
        CJO[] cjoArr = {cjo, cjo2, cjo3};
        A01 = cjoArr;
        A00 = AbstractC269016z.A00(cjoArr);
    }

    public CJO(String str, int i) {
    }

    public static CJO valueOf(String str) {
        return (CJO) Enum.valueOf(CJO.class, str);
    }

    public static CJO[] values() {
        return (CJO[]) A01.clone();
    }
}
