package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6ER */
/* loaded from: classes4.dex */
public final class C6ER extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6ER[] A01;
    public static final C6ER A02;
    public static final C6ER A03;
    public static final C6ER A04;
    public static final C6ER A05;

    static {
        C6ER c6er = new C6ER("SINGLE", 0);
        A05 = c6er;
        C6ER c6er2 = new C6ER("FIRST", 1);
        A02 = c6er2;
        C6ER c6er3 = new C6ER("MIDDLE", 2);
        A04 = c6er3;
        C6ER c6er4 = new C6ER("LAST", 3);
        A03 = c6er4;
        C6ER[] c6erArr = {c6er, c6er2, c6er3, c6er4};
        A01 = c6erArr;
        A00 = AbstractC269016z.A00(c6erArr);
    }

    public C6ER(String str, int i) {
        super(str, i);
    }

    public static C6ER valueOf(String str) {
        return (C6ER) Enum.valueOf(C6ER.class, str);
    }

    public static C6ER[] values() {
        return (C6ER[]) A01.clone();
    }
}
