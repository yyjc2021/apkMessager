package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6PN */
/* loaded from: classes4.dex */
public final class C6PN extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6PN[] A01;
    public static final C6PN A02;
    public static final C6PN A03;
    public static final C6PN A04;
    public static final C6PN A05;
    public static final C6PN A06;
    public static final C6PN A07;

    static {
        C6PN c6pn = new C6PN("CREATING", 0);
        A04 = c6pn;
        C6PN c6pn2 = new C6PN("CREATED", 1);
        A03 = c6pn2;
        C6PN c6pn3 = new C6PN("ACQUIRED_FROM_POOL", 2);
        A02 = c6pn3;
        C6PN c6pn4 = new C6PN("RETURNED_TO_POOL", 3);
        A07 = c6pn4;
        C6PN c6pn5 = new C6PN("RELEASING", 4);
        A06 = c6pn5;
        C6PN c6pn6 = new C6PN("RELEASED", 5);
        A05 = c6pn6;
        C6PN[] c6pnArr = {c6pn, c6pn2, c6pn3, c6pn4, c6pn5, c6pn6};
        A01 = c6pnArr;
        A00 = AbstractC269016z.A00(c6pnArr);
    }

    public C6PN(String str, int i) {
        super(str, i);
    }

    public static C6PN valueOf(String str) {
        return (C6PN) Enum.valueOf(C6PN.class, str);
    }

    public static C6PN[] values() {
        return (C6PN[]) A01.clone();
    }
}
