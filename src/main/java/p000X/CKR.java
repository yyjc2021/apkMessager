package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKR[] A01;
    public static final CKR A02;
    public static final CKR A03;
    public static final CKR A04;
    public static final CKR A05;
    public static final CKR A06;
    public static final CKR A07;
    public static final CKR A08;
    public static final CKR A09;
    public static final CKR A0A;

    static {
        CKR ckr = new CKR("ENTITY_DETECTION", 0);
        A03 = ckr;
        CKR ckr2 = new CKR("LONG_PRESS_MENU", 1);
        A05 = ckr2;
        CKR ckr3 = new CKR("THREAD_INFO", 2);
        A09 = ckr3;
        CKR ckr4 = new CKR("MUSTACHE", 3);
        A06 = ckr4;
        CKR ckr5 = new CKR("XMA", 4);
        A0A = ckr5;
        CKR ckr6 = new CKR("NOTIFICATION", 5);
        A07 = ckr6;
        CKR ckr7 = new CKR("FDD", 6);
        A04 = ckr7;
        CKR ckr8 = new CKR("ADMIN_TEXT_CTA", 7);
        A02 = ckr8;
        CKR ckr9 = new CKR("THREAD_DETERMINISTIC", 8);
        A08 = ckr9;
        CKR[] ckrArr = {ckr, ckr2, ckr3, ckr4, ckr5, ckr6, ckr7, ckr8, ckr9};
        A01 = ckrArr;
        A00 = AbstractC269016z.A00(ckrArr);
    }

    public CKR(String str, int i) {
    }

    public static CKR valueOf(String str) {
        return (CKR) Enum.valueOf(CKR.class, str);
    }

    public static CKR[] values() {
        return (CKR[]) A01.clone();
    }
}
