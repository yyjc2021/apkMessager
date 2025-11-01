package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLC[] A01;
    public static final CLC A02;
    public static final CLC A03;
    public static final CLC A04;
    public static final CLC A05;
    public final int rank;

    static {
        CLC clc = new CLC("DRAWER_ORIGIN", 0, 0);
        A02 = clc;
        CLC clc2 = new CLC("GAME_LIST", 1, 1);
        A04 = clc2;
        CLC clc3 = new CLC("GAME_TOS", 2, 2);
        A05 = clc3;
        CLC clc4 = new CLC("GAME_INELIGIBLE_PLAYERS_LIST", 3, 3);
        A03 = clc4;
        CLC[] clcArr = {clc, clc2, clc3, clc4};
        A01 = clcArr;
        A00 = AbstractC269016z.A00(clcArr);
    }

    public CLC(String str, int i, int i2) {
        this.rank = i2;
    }

    public static CLC valueOf(String str) {
        return (CLC) Enum.valueOf(CLC.class, str);
    }

    public static CLC[] values() {
        return (CLC[]) A01.clone();
    }
}
