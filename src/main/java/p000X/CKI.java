package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKI[] A01;
    public static final CKI A02;
    public static final CKI A03;
    public static final CKI A04;
    public static final CKI A05;
    public static final CKI A06;
    public static final CKI A07;

    static {
        CKI cki = new CKI("INBOX_BANNER", 0);
        A04 = cki;
        CKI cki2 = new CKI("INBOX_TOOLBAR", 1);
        A05 = cki2;
        CKI cki3 = new CKI("BOTTOM_SHEET", 2);
        A02 = cki3;
        CKI cki4 = new CKI("FULL_SCREEN", 3);
        A03 = cki4;
        CKI cki5 = new CKI("MENU_TAB", 4);
        A06 = cki5;
        CKI cki6 = new CKI("MESSAGE_TOOLTIP", 5);
        A07 = cki6;
        CKI[] ckiArr = {cki, cki2, cki3, cki4, cki5, cki6};
        A01 = ckiArr;
        A00 = AbstractC269016z.A00(ckiArr);
    }

    public CKI(String str, int i) {
    }

    public static CKI valueOf(String str) {
        return (CKI) Enum.valueOf(CKI.class, str);
    }

    public static CKI[] values() {
        return (CKI[]) A01.clone();
    }
}
