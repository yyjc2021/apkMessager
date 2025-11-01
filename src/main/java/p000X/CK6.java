package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CK6 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK6[] A01;
    public static final CK6 A02;
    public static final CK6 A03;
    public static final CK6 A04;
    public static final CK6 A05;
    public static final CK6 A06;

    static {
        CK6 ck6 = new CK6("CSAT", 0);
        A04 = ck6;
        CK6 ck62 = new CK6("CES", 1);
        A03 = ck62;
        CK6 ck63 = new CK6("NPS", 2);
        A06 = ck63;
        CK6 ck64 = new CK6("BINARY", 3);
        A02 = ck64;
        CK6 ck65 = new CK6("FREE_FORM", 4);
        A05 = ck65;
        CK6[] ck6Arr = {ck6, ck62, ck63, ck64, ck65};
        A01 = ck6Arr;
        A00 = AbstractC269016z.A00(ck6Arr);
    }

    public CK6(String str, int i) {
        super(str, i);
    }

    public static CK6 valueOf(String str) {
        return (CK6) Enum.valueOf(CK6.class, str);
    }

    public static CK6[] values() {
        return (CK6[]) A01.clone();
    }
}
