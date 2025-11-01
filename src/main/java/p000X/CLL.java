package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLL[] A01;
    public static final CLL A02;
    public static final CLL A03;
    public static final CLL A04;
    public static final CLL A05;
    public static final CLL A06;
    public static final CLL A07;
    public static final CLL A08;

    /* renamed from: id */
    public final int f1142id;

    static {
        CLL cll = new CLL("ACTIVE_NOW", 0, 0);
        A02 = cll;
        CLL cll2 = new CLL("ALL_CONTACTS", 1, 1);
        A03 = cll2;
        CLL cll3 = new CLL("FRIEND_REQUESTS", 2, 2);
        A05 = cll3;
        CLL cll4 = new CLL("CURRENT_CITY", 3, 3);
        A04 = cll4;
        CLL cll5 = new CLL("SCHOOL", 4, 4);
        A07 = cll5;
        CLL cll6 = new CLL("HOMETOWN", 5, 5);
        A06 = cll6;
        CLL cll7 = new CLL("WORK", 6, 6);
        A08 = cll7;
        CLL[] cllArr = {cll, cll2, cll3, cll4, cll5, cll6, cll7};
        A01 = cllArr;
        A00 = AbstractC269016z.A00(cllArr);
    }

    public CLL(String str, int i, int i2) {
        this.f1142id = i2;
    }

    public static CLL valueOf(String str) {
        return (CLL) Enum.valueOf(CLL.class, str);
    }

    public static CLL[] values() {
        return (CLL[]) A01.clone();
    }
}
