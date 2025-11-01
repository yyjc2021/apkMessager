package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLE[] A01;
    public static final FLE A02;
    public static final FLE A03;
    public static final FLE A04;
    public static final FLE A05;
    public static final FLE A06;
    public static final FLE A07;
    public static final FLE A08;
    public static final FLE A09;
    public static final FLE A0A;
    public static final FLE A0B;
    public static final FLE A0C;
    public static final FLE A0D;
    public static final FLE A0E;
    public static final FLE A0F;
    public static final FLE A0G;
    public static final FLE A0H;
    public static final FLE A0I;
    public static final FLE A0J;
    public static final FLE A0K;
    public static final FLE A0L;
    public static final FLE A0M;

    static {
        FLE fle = new FLE("FRIEND_LIST_ALL_TAB", 0);
        A08 = fle;
        FLE fle2 = new FLE("FRIEND_LIST_MUTUAL_TAB", 1);
        A09 = fle2;
        FLE fle3 = new FLE("FRIEND_LIST_RECENT_TAB", 2);
        A0A = fle3;
        FLE fle4 = new FLE("FRIEND_LIST_SUGGESTIONS_TAB", 3);
        A0B = fle4;
        FLE fle5 = new FLE("FRIENDS_TAB_SEE_ALL_FRIENDS", 4);
        A07 = fle5;
        FLE fle6 = new FLE("FRIENDS_TAB_FRIEND_OVERFLOW_MENU", 5);
        A06 = fle6;
        FLE fle7 = new FLE("TIMELINE_ABOUT_FRIENDS_APP", 6);
        A0G = fle7;
        FLE fle8 = new FLE("TIMELINE_ABOUT_FRIENDS_APP_MUTUAL_FRIENDS_LINK", 7);
        A0H = fle8;
        FLE fle9 = new FLE("TIMELINE_CONTEXT_ITEM", 8);
        A0I = fle9;
        FLE fle10 = new FLE("TIMELINE_FRIENDS_NAVTILE", 9);
        A0J = fle10;
        FLE fle11 = new FLE("TIMELINE_FRIENDS_PROTILE", 10);
        A0K = fle11;
        FLE fle12 = new FLE("TIMELINE_SUGGESTED_FRIENDS", 11);
        A0L = fle12;
        FLE fle13 = new FLE("TIMELINE_SURFING_RECOMMENDATIONS", 12);
        A0M = fle13;
        FLE fle14 = new FLE("PEOPLE_DISCOVERY", 13);
        A0C = fle14;
        FLE fle15 = new FLE("BOOKMARK", 14);
        A02 = fle15;
        FLE fle16 = new FLE("SEARCH", 15);
        A0E = fle16;
        FLE fle17 = new FLE("FEED_PYMK", 16);
        A04 = fle17;
        FLE fle18 = new FLE("FLYOUT_LIKER", 17);
        A05 = fle18;
        FLE fle19 = new FLE("REACTORS", 18);
        A0D = fle19;
        FLE fle20 = new FLE("FEED_MUTUAL_FRIENDS", 19);
        A03 = fle20;
        FLE fle21 = new FLE("SETS_FOLLOWERS", 20);
        A0F = fle21;
        FLE[] fleArr = {fle, fle2, fle3, fle4, fle5, fle6, fle7, fle8, fle9, fle10, fle11, fle12, fle13, fle14, fle15, fle16, fle17, fle18, fle19, fle20, fle21, new FLE("PROFILE_SCOPED_SEARCH_NULL_STATE", 21)};
        A01 = fleArr;
        A00 = AbstractC269016z.A00(fleArr);
    }

    public FLE(String str, int i) {
    }

    public static FLE valueOf(String str) {
        return (FLE) Enum.valueOf(FLE.class, str);
    }

    public static FLE[] values() {
        return (FLE[]) A01.clone();
    }
}
