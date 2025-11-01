package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKK[] A01;
    public static final CKK A02;
    public static final CKK A03;
    public static final CKK A04;
    public static final CKK A05;
    public static final CKK A06;
    public static final CKK A07;
    public static final CKK A08;
    public static final CKK A09;

    static {
        CKK ckk = new CKK("ENTER", 0);
        A02 = ckk;
        CKK ckk2 = new CKK("EXIT", 1);
        A05 = ckk2;
        CKK ckk3 = new CKK("UPDATE", 2);
        A09 = ckk3;
        CKK ckk4 = new CKK("ENTER_UPDATE", 3);
        A04 = ckk4;
        CKK ckk5 = new CKK("EXIT_UPDATE", 4);
        A07 = ckk5;
        CKK ckk6 = new CKK("ENTER_COVERAGE", 5);
        A03 = ckk6;
        CKK ckk7 = new CKK("EXIT_COVERAGE", 6);
        A06 = ckk7;
        CKK ckk8 = new CKK("FULL_IMPRESSION", 7);
        A08 = ckk8;
        CKK[] ckkArr = {ckk, ckk2, ckk3, ckk4, ckk5, ckk6, ckk7, ckk8};
        A01 = ckkArr;
        A00 = AbstractC269016z.A00(ckkArr);
    }

    public CKK(String str, int i) {
    }

    public static CKK valueOf(String str) {
        return (CKK) Enum.valueOf(CKK.class, str);
    }

    public static CKK[] values() {
        return (CKK[]) A01.clone();
    }
}
