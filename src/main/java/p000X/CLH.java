package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLH[] A01;
    public static final CLH A02;
    public static final CLH A03;
    public static final CLH A04;
    public static final CLH A05;
    public static final CLH A06;
    public static final CLH A07;
    public final int value;

    static {
        CLH clh = new CLH("NO_RESPONSE", 0, -1);
        A07 = clh;
        CLH clh2 = new CLH("GOING", 1, 0);
        A03 = clh2;
        CLH clh3 = new CLH("INTERESTED", 2, 1);
        A04 = clh3;
        CLH clh4 = new CLH("NOT_INTERESTED", 3, 2);
        A06 = clh4;
        CLH clh5 = new CLH("MAYBE", 4, 3);
        A05 = clh5;
        CLH clh6 = new CLH("CANT_GO", 5, 4);
        A02 = clh6;
        CLH[] clhArr = {clh, clh2, clh3, clh4, clh5, clh6};
        A01 = clhArr;
        A00 = AbstractC269016z.A00(clhArr);
    }

    public CLH(String str, int i, int i2) {
        this.value = i2;
    }

    public static CLH valueOf(String str) {
        return (CLH) Enum.valueOf(CLH.class, str);
    }

    public static CLH[] values() {
        return (CLH[]) A01.clone();
    }
}
