package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.4bQ */
/* loaded from: classes4.dex */
public final class EnumC94414bQ extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC94414bQ[] A01;
    public static final EnumC94414bQ A02;
    public static final EnumC94414bQ A03;
    public static final EnumC94414bQ A04;
    public static final EnumC94414bQ A05;
    public static final EnumC94414bQ A06;
    public static final EnumC94414bQ A07;

    static {
        EnumC94414bQ enumC94414bQ = new EnumC94414bQ("FROM_SERVER", 0);
        A06 = enumC94414bQ;
        EnumC94414bQ enumC94414bQ2 = new EnumC94414bQ("FROM_CACHE_UP_TO_DATE", 1);
        A05 = enumC94414bQ2;
        EnumC94414bQ enumC94414bQ3 = new EnumC94414bQ("FROM_CACHE_STALE", 2);
        A04 = enumC94414bQ3;
        EnumC94414bQ enumC94414bQ4 = new EnumC94414bQ("NO_DATA", 3);
        A07 = enumC94414bQ4;
        EnumC94414bQ enumC94414bQ5 = new EnumC94414bQ("FROM_CACHE_INCOMPLETE", 4);
        A03 = enumC94414bQ5;
        EnumC94414bQ enumC94414bQ6 = new EnumC94414bQ("FROM_CACHE_HAD_SERVER_ERROR", 5);
        A02 = enumC94414bQ6;
        EnumC94414bQ[] enumC94414bQArr = {enumC94414bQ, enumC94414bQ2, enumC94414bQ3, enumC94414bQ4, enumC94414bQ5, enumC94414bQ6, new EnumC94414bQ("FROM_DB_NEED_INITIAL_FETCH", 6)};
        A01 = enumC94414bQArr;
        A00 = AbstractC269016z.A00(enumC94414bQArr);
    }

    public EnumC94414bQ(String str, int i) {
        super(str, i);
    }

    public static EnumC94414bQ valueOf(String str) {
        return (EnumC94414bQ) Enum.valueOf(EnumC94414bQ.class, str);
    }

    public static EnumC94414bQ[] values() {
        return (EnumC94414bQ[]) A01.clone();
    }
}
