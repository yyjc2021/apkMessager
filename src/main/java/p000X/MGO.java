package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGO[] A01;
    public static final MGO A02;
    public static final MGO A03;
    public static final MGO A04;
    public static final MGO A05;
    public static final MGO A06;

    static {
        MGO mgo = new MGO("NORMAL", 0);
        A03 = mgo;
        MGO mgo2 = new MGO("SILENT_LOGIN", 1);
        A05 = mgo2;
        MGO mgo3 = new MGO("LOG_OUT", 2);
        A02 = mgo3;
        MGO mgo4 = new MGO("SESSION_EXPIRED", 3);
        A04 = mgo4;
        MGO mgo5 = new MGO("SWITCH_ADD_ACCOUNT", 4);
        A06 = mgo5;
        MGO[] mgoArr = {mgo, mgo2, mgo3, mgo4, mgo5};
        A01 = mgoArr;
        A00 = AbstractC269016z.A00(mgoArr);
    }

    public MGO(String str, int i) {
    }

    public static MGO valueOf(String str) {
        return (MGO) Enum.valueOf(MGO.class, str);
    }

    public static MGO[] values() {
        return (MGO[]) A01.clone();
    }
}
