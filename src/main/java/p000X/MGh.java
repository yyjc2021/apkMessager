package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGh[] A01;
    public static final MGh A02;
    public static final MGh A03;
    public static final MGh A04;
    public static final MGh A05;
    public static final MGh A06;
    public static final MGh A07;
    public static final MGh A08;
    public static final MGh A09;

    static {
        MGh mGh = new MGh("BOTTOM", 0);
        A02 = mGh;
        MGh mGh2 = new MGh("TOP", 1);
        A07 = mGh2;
        MGh mGh3 = new MGh("LEFT", 2);
        A05 = mGh3;
        MGh mGh4 = new MGh("RIGHT", 3);
        A06 = mGh4;
        MGh mGh5 = new MGh("BOTTOMLEFT", 4);
        A03 = mGh5;
        MGh mGh6 = new MGh("BOTTOMRIGHT", 5);
        A04 = mGh6;
        MGh mGh7 = new MGh("TOPLEFT", 6);
        A08 = mGh7;
        MGh mGh8 = new MGh("TOPRIGHT", 7);
        A09 = mGh8;
        MGh[] mGhArr = {mGh, mGh2, mGh3, mGh4, mGh5, mGh6, mGh7, mGh8};
        A01 = mGhArr;
        A00 = AbstractC269016z.A00(mGhArr);
    }

    public MGh(String str, int i) {
    }

    public static MGh valueOf(String str) {
        return (MGh) Enum.valueOf(MGh.class, str);
    }

    public static MGh[] values() {
        return (MGh[]) A01.clone();
    }
}
