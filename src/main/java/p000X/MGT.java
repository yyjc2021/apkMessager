package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGT[] A01;
    public static final MGT A02;
    public static final MGT A03;
    public static final MGT A04;
    public static final MGT A05;
    public static final MGT A06;

    static {
        MGT mgt = new MGT("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A06 = mgt;
        MGT mgt2 = new MGT("EVERYONE", 1);
        A02 = mgt2;
        MGT mgt3 = new MGT("FRIENDS", 2);
        A03 = mgt3;
        MGT mgt4 = new MGT("FRIENDS_OF_FRIENDS", 3);
        A04 = mgt4;
        MGT mgt5 = new MGT("SELF", 4);
        A05 = mgt5;
        MGT[] mgtArr = {mgt, mgt2, mgt3, mgt4, mgt5};
        A01 = mgtArr;
        A00 = AbstractC269016z.A00(mgtArr);
    }

    public MGT(String str, int i) {
    }

    public static MGT valueOf(String str) {
        return (MGT) Enum.valueOf(MGT.class, str);
    }

    public static MGT[] values() {
        return (MGT[]) A01.clone();
    }
}
