package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pej {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pej[] A01;
    public static final Pej A02;
    public static final Pej A03;
    public static final Pej A04;
    public static final Pej A05;
    public static final Pej A06;
    public static final Pej A07;
    public static final Pej A08;

    static {
        Pej pej = new Pej("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A08 = pej;
        Pej pej2 = new Pej("BASIC", 1);
        A02 = pej2;
        Pej pej3 = new Pej("COMMUNITY", 2);
        A03 = pej3;
        Pej pej4 = new Pej("EXPANDABLE", 3);
        A04 = pej4;
        Pej pej5 = new Pej("FRIEND_LIST", 4);
        A05 = pej5;
        Pej pej6 = new Pej("MOST_RECENT", 5);
        A06 = pej6;
        Pej pej7 = new Pej("QUERY_SNAPSHOT", 6);
        A07 = pej7;
        Pej[] pejArr = {pej, pej2, pej3, pej4, pej5, pej6, pej7, new Pej("SELECTED", 7)};
        A01 = pejArr;
        A00 = AbstractC269016z.A00(pejArr);
    }

    public Pej(String str, int i) {
    }

    public static Pej valueOf(String str) {
        return (Pej) Enum.valueOf(Pej.class, str);
    }

    public static Pej[] values() {
        return (Pej[]) A01.clone();
    }
}
