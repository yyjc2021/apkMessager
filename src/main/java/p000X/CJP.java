package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJP[] A01;
    public static final CJP A02;
    public static final CJP A03;
    public static final CJP A04;

    static {
        CJP cjp = new CJP("Nux", 0);
        A02 = cjp;
        CJP cjp2 = new CJP("SettingOnboarding", 1);
        A03 = cjp2;
        CJP cjp3 = new CJP("SettingToggle", 2);
        A04 = cjp3;
        CJP[] cjpArr = {cjp, cjp2, cjp3};
        A01 = cjpArr;
        A00 = AbstractC269016z.A00(cjpArr);
    }

    public CJP(String str, int i) {
    }

    public static CJP valueOf(String str) {
        return (CJP) Enum.valueOf(CJP.class, str);
    }

    public static CJP[] values() {
        return (CJP[]) A01.clone();
    }
}
