package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.9YH */
/* loaded from: classes5.dex */
public final class C9YH extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YH[] A01;
    public static final C9YH A02;
    public static final C9YH A03;
    public static final C9YH A04;
    public static final C9YH A05;
    public static final C9YH A06;

    static {
        C9YH c9yh = new C9YH("NONE", 0);
        A03 = c9yh;
        C9YH c9yh2 = new C9YH("TRANSLATING", 1);
        A04 = c9yh2;
        C9YH c9yh3 = new C9YH("VIEW_ORIGINAL", 2);
        A05 = c9yh3;
        C9YH c9yh4 = new C9YH("VIEW_TRANSLATION", 3);
        A06 = c9yh4;
        C9YH c9yh5 = new C9YH("FAILED_TO_TRANSLATE", 4);
        A02 = c9yh5;
        C9YH[] c9yhArr = {c9yh, c9yh2, c9yh3, c9yh4, c9yh5};
        A01 = c9yhArr;
        A00 = AbstractC269016z.A00(c9yhArr);
    }

    public C9YH(String str, int i) {
        super(str, i);
    }

    public static C9YH valueOf(String str) {
        return (C9YH) Enum.valueOf(C9YH.class, str);
    }

    public static C9YH[] values() {
        return (C9YH[]) A01.clone();
    }
}
