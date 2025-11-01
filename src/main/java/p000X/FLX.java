package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLX[] A01;
    public static final FLX A02;
    public static final FLX A03;
    public static final FLX A04;
    public static final FLX A05;
    public static final FLX A06;
    public static final FLX A07;
    public static final FLX A08;
    public final int value;

    static {
        FLX flx = new FLX("NOT_APPLICABLE", 0, 0);
        A08 = flx;
        FLX flx2 = new FLX("FRIENDS_AND_FAMILY", 1, 1);
        A07 = flx2;
        FLX flx3 = new FLX("COMMUNITY", 2, 2);
        A03 = flx3;
        FLX flx4 = new FLX("CHANNEL", 3, 3);
        A02 = flx4;
        FLX flx5 = new FLX("COMMUNITY_AND_CHANNEL", 4, 4);
        A04 = flx5;
        FLX flx6 = new FLX("DISCOVERABLE_PUBLIC_CHAT", 5, 5);
        A06 = flx6;
        FLX flx7 = new FLX("DISCOVERABLE_PUBLIC_BROADCAST_CHAT", 6, 6);
        A05 = flx7;
        FLX[] flxArr = {flx, flx2, flx3, flx4, flx5, flx6, flx7};
        A01 = flxArr;
        A00 = AbstractC269016z.A00(flxArr);
    }

    public FLX(String str, int i, int i2) {
        this.value = i2;
    }

    public static FLX valueOf(String str) {
        return (FLX) Enum.valueOf(FLX.class, str);
    }

    public static FLX[] values() {
        return (FLX[]) A01.clone();
    }
}
