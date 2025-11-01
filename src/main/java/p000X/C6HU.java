package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6HU */
/* loaded from: classes4.dex */
public final class C6HU extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6HU[] A01;
    public static final C6HU A02;
    public static final C6HU A03;
    public static final C6HU A04;

    static {
        C6HU c6hu = new C6HU("FRONT_FACING", 0);
        A03 = c6hu;
        C6HU c6hu2 = new C6HU("BACK_FACING", 1);
        A02 = c6hu2;
        C6HU c6hu3 = new C6HU("UNSPECIFIED", 2);
        A04 = c6hu3;
        C6HU[] c6huArr = {c6hu, c6hu2, c6hu3};
        A01 = c6huArr;
        A00 = AbstractC269016z.A00(c6huArr);
    }

    public C6HU(String str, int i) {
        super(str, i);
    }

    public static C6HU valueOf(String str) {
        return (C6HU) Enum.valueOf(C6HU.class, str);
    }

    public static C6HU[] values() {
        return (C6HU[]) A01.clone();
    }
}
