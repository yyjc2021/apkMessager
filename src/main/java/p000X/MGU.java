package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGU[] A01;
    public static final MGU A02;
    public static final MGU A03;
    public static final MGU A04;
    public static final MGU A05;
    public static final MGU A06;

    static {
        MGU mgu = new MGU("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A06 = mgu;
        MGU mgu2 = new MGU("FRIENDS_OF_TAGGEES", 1);
        A02 = mgu2;
        MGU mgu3 = new MGU("FRIENDS_TAGGED", 2);
        A03 = mgu3;
        MGU mgu4 = new MGU("NONE", 3);
        A04 = mgu4;
        MGU mgu5 = new MGU("TAGGEES", 4);
        A05 = mgu5;
        MGU[] mguArr = {mgu, mgu2, mgu3, mgu4, mgu5};
        A01 = mguArr;
        A00 = AbstractC269016z.A00(mguArr);
    }

    public MGU(String str, int i) {
    }

    public static MGU valueOf(String str) {
        return (MGU) Enum.valueOf(MGU.class, str);
    }

    public static MGU[] values() {
        return (MGU[]) A01.clone();
    }
}
