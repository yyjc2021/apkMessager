package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGV[] A01;
    public static final MGV A02;
    public static final MGV A03;
    public static final MGV A04;
    public static final MGV A05;
    public static final MGV A06;

    static {
        MGV mgv = new MGV("SPECIFIC_FRIENDS", 0);
        A06 = mgv;
        MGV mgv2 = new MGV("FRIENDS_EXCEPT", 1);
        A04 = mgv2;
        MGV mgv3 = new MGV("FB_SHORTS_FRIENDS_EXCEPT", 2);
        A02 = mgv3;
        MGV mgv4 = new MGV("SOUNDBITES_FRIENDS_EXCEPT", 3);
        A05 = mgv4;
        MGV mgv5 = new MGV("FB_STORIES_FRIENDS_EXCEPT", 4);
        A03 = mgv5;
        MGV[] mgvArr = {mgv, mgv2, mgv3, mgv4, mgv5, new MGV("FB_STORIES_SPECIFIC_FRIENDS", 5)};
        A01 = mgvArr;
        A00 = AbstractC269016z.A00(mgvArr);
    }

    public MGV(String str, int i) {
    }

    public static MGV valueOf(String str) {
        return (MGV) Enum.valueOf(MGV.class, str);
    }

    public static MGV[] values() {
        return (MGV[]) A01.clone();
    }
}
