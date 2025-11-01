package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.2MG */
/* loaded from: classes2.dex */
public final class C2MG extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C2MG[] A01;
    public static final C2MG A02;
    public static final C2MG A03;
    public static final C2MG A04;
    public static final C2MG A05;
    public final int dbValue;

    static {
        C2MG c2mg = new C2MG("NON_ADMIN", 0, -1);
        A04 = c2mg;
        C2MG c2mg2 = new C2MG("REGULAR_ADMIN", 1, 0);
        A05 = c2mg2;
        C2MG c2mg3 = new C2MG("GROUP_CREATOR", 2, 1);
        A03 = c2mg3;
        C2MG c2mg4 = new C2MG("CHAT_SUPER_ADMIN", 3, 2);
        A02 = c2mg4;
        C2MG[] c2mgArr = {c2mg, c2mg2, c2mg3, c2mg4};
        A01 = c2mgArr;
        A00 = AbstractC269016z.A00(c2mgArr);
    }

    public C2MG(String str, int i, int i2) {
        super(str, i);
        this.dbValue = i2;
    }

    public static C2MG valueOf(String str) {
        return (C2MG) Enum.valueOf(C2MG.class, str);
    }

    public static C2MG[] values() {
        return (C2MG[]) A01.clone();
    }
}
