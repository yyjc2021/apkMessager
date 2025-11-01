package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJI[] A01;
    public static final CJI A02;
    public static final CJI A03;
    public static final CJI A04;

    static {
        CJI cji = new CJI("NONE", 0);
        A03 = cji;
        CJI cji2 = new CJI("POSE", 1);
        A04 = cji2;
        CJI cji3 = new CJI("ENVIRONMENT", 2);
        A02 = cji3;
        CJI[] cjiArr = {cji, cji2, cji3};
        A01 = cjiArr;
        A00 = AbstractC269016z.A00(cjiArr);
    }

    public CJI(String str, int i) {
    }

    public static CJI valueOf(String str) {
        return (CJI) Enum.valueOf(CJI.class, str);
    }

    public static CJI[] values() {
        return (CJI[]) A01.clone();
    }
}
