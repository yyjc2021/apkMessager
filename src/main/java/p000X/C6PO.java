package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6PO */
/* loaded from: classes4.dex */
public final class C6PO extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6PO[] A01;
    public static final C6PO A02;
    public static final C6PO A03;

    static {
        C6PO c6po = new C6PO("PREALLOCATE", 0);
        A02 = c6po;
        C6PO c6po2 = new C6PO("RENDERER", 1);
        A03 = c6po2;
        C6PO[] c6poArr = {c6po, c6po2};
        A01 = c6poArr;
        A00 = AbstractC269016z.A00(c6poArr);
    }

    public C6PO(String str, int i) {
        super(str, i);
    }

    public static C6PO valueOf(String str) {
        return (C6PO) Enum.valueOf(C6PO.class, str);
    }

    public static C6PO[] values() {
        return (C6PO[]) A01.clone();
    }
}
