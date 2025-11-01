package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes11.dex */
public final class SUB extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUB[] A01;
    public static final SUB A02;
    public static final SUB A03;
    public static final SUB A04;

    static {
        SUB sub = new SUB("Initial", 0);
        A03 = sub;
        SUB sub2 = new SUB("Main", 1);
        A04 = sub2;
        SUB sub3 = new SUB("Final", 2);
        A02 = sub3;
        SUB[] subArr = {sub, sub2, sub3};
        A01 = subArr;
        A00 = AbstractC269016z.A00(subArr);
    }

    public SUB(String str, int i) {
        super(str, i);
    }

    public static SUB valueOf(String str) {
        return (SUB) Enum.valueOf(SUB.class, str);
    }

    public static SUB[] values() {
        return (SUB[]) A01.clone();
    }
}
