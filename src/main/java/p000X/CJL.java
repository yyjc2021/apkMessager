package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJL[] A01;
    public static final CJL A02;
    public static final CJL A03;
    public static final CJL A04;

    static {
        CJL cjl = new CJL("SELECTED_EMOJI_GRADIENT", 0);
        A03 = cjl;
        CJL cjl2 = new CJL("THREAD", 1);
        A04 = cjl2;
        CJL cjl3 = new CJL("DEFAULT", 2);
        A02 = cjl3;
        CJL[] cjlArr = {cjl, cjl2, cjl3};
        A01 = cjlArr;
        A00 = AbstractC269016z.A00(cjlArr);
    }

    public CJL(String str, int i) {
    }

    public static CJL valueOf(String str) {
        return (CJL) Enum.valueOf(CJL.class, str);
    }

    public static CJL[] values() {
        return (CJL[]) A01.clone();
    }
}
