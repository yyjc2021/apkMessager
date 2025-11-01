package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.8F7 */
/* loaded from: classes5.dex */
public final class C8F7 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8F7[] A01;
    public static final C8F7 A02;
    public static final C8F7 A03;
    public static final C8F7 A04;

    static {
        C8F7 c8f7 = new C8F7("NONE", 0);
        A03 = c8f7;
        C8F7 c8f72 = new C8F7("RGBA", 1);
        A04 = c8f72;
        C8F7 c8f73 = new C8F7("LUM", 2);
        A02 = c8f73;
        C8F7[] c8f7Arr = {c8f7, c8f72, c8f73};
        A01 = c8f7Arr;
        A00 = AbstractC269016z.A00(c8f7Arr);
    }

    public C8F7(String str, int i) {
        super(str, i);
    }

    public static C8F7 valueOf(String str) {
        return (C8F7) Enum.valueOf(C8F7.class, str);
    }

    public static C8F7[] values() {
        return (C8F7[]) A01.clone();
    }
}
