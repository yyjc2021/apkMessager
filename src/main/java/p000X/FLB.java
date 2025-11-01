package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLB[] A01;
    public static final FLB A02;
    public static final FLB A03;
    public static final FLB A04;
    public static final FLB A05;
    public static final FLB A06;
    public static final FLB A07;
    public static final FLB A08;
    public static final FLB A09;
    public static final FLB A0A;
    public static final FLB A0B;
    public static final FLB A0C;
    public static final FLB A0D;
    public static final FLB A0E;

    static {
        FLB flb = new FLB("PHOTO_ONLY", 0);
        A08 = flb;
        FLB flb2 = new FLB("VIDEO_ONLY", 1);
        A0C = flb2;
        FLB flb3 = new FLB("VIDEO_ONLY_VIRTUAL", 2);
        A0E = flb3;
        FLB flb4 = new FLB("VIDEO_ONLY_EXCLUDING_WEBM", 3);
        A0D = flb4;
        FLB flb5 = new FLB("ALL", 4);
        A02 = flb5;
        FLB flb6 = new FLB("PHOTO_ONLY_EXCLUDING_GIFS", 5);
        A09 = flb6;
        FLB flb7 = new FLB("PHOTO_ONLY_EXCLUDING_GIFS_VIRTUAL", 6);
        A0A = flb7;
        FLB flb8 = new FLB("PHOTO_FAVORITES_EXCLUDING_GIFS_ONLY_VIRTUAL", 7);
        A07 = flb8;
        FLB flb9 = new FLB("PHOTO_AND_VIDEO_EXCLUDING_GIFS", 8);
        A04 = flb9;
        FLB flb10 = new FLB("PHOTO_VIDEO_FAVORITES_EXCLUDING_GIFS_ONLY_VIRTUAL", 9);
        A0B = flb10;
        FLB flb11 = new FLB("PHOTO_AND_VIDEO_EXCLUDING_GIFS_ONLY", 10);
        A06 = flb11;
        FLB flb12 = new FLB("PHOTO_AND_VIDEO_EXCLUDING_DNG", 11);
        A03 = flb12;
        FLB flb13 = new FLB("PHOTO_AND_VIDEO_EXCLUDING_GIFS_AND_DNG", 12);
        A05 = flb13;
        FLB[] flbArr = {flb, flb2, flb3, flb4, flb5, flb6, flb7, flb8, flb9, flb10, flb11, flb12, flb13};
        A01 = flbArr;
        A00 = AbstractC269016z.A00(flbArr);
    }

    public FLB(String str, int i) {
    }

    public static FLB valueOf(String str) {
        return (FLB) Enum.valueOf(FLB.class, str);
    }

    public static FLB[] values() {
        return (FLB[]) A01.clone();
    }
}
