package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CLU extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLU[] A01;
    public static final CLU A02;
    public static final CLU A03;
    public static final CLU A04;
    public static final CLU A05;
    public static final CLU A06;
    public static final CLU A07;
    public static final CLU A08;
    public static final CLU A09;
    public static final CLU A0A;
    public static final CLU A0B;
    public static final CLU A0C;
    public static final CLU A0D;
    public static final CLU A0E;
    public static final CLU A0F;
    public static final CLU A0G;
    public static final CLU A0H;
    public static final CLU A0I;
    public static final CLU A0J;
    public static final CLU A0K;
    public static final CLU A0L;
    public static final CLU A0M;
    public static final CLU A0N;
    public static final CLU A0O;
    public static final CLU A0P;
    public final int value;

    static {
        CLU clu = new CLU("LOCAL_EVENT", 0, 2);
        A0C = clu;
        CLU clu2 = new CLU("CLASSIC_FRIENDS_UPDATE", 1, 3);
        A05 = clu2;
        CLU clu3 = new CLU("BIRTHDAY", 2, 4);
        A03 = clu3;
        CLU clu4 = new CLU("REELS", 3, 10);
        A0K = clu4;
        CLU clu5 = new CLU("NOTES", 4, 11);
        A0F = clu5;
        CLU clu6 = new CLU("MEMORIES", 5, 12);
        A0D = clu6;
        CLU clu7 = new CLU("UNJOINED_BROADCAST_CHANNEL", 6, 13);
        A0N = clu7;
        CLU clu8 = new CLU("JOINED_BROADCAST_CHANNEL_SNIPPET", 7, 14);
        A0A = clu8;
        CLU clu9 = new CLU("STORY", 8, 15);
        A0M = clu9;
        CLU clu10 = new CLU("LIFE_EVENT", 9, 16);
        A0B = clu10;
        CLU clu11 = new CLU("FRIEND_POST", 10, 17);
        A09 = clu11;
        CLU clu12 = new CLU("UNJOINED_BROADCAST_CHANNEL_SNIPPET", 11, 19);
        A0P = clu12;
        CLU clu13 = new CLU("UNJOINED_BROADCAST_CHANNEL_HSCROLL", 12, 20);
        A0O = clu13;
        CLU clu14 = new CLU("PEOPLE_YOU_MAY_KNOW", 13, 21);
        A0J = clu14;
        CLU clu15 = new CLU("MOMENT_CARD", 14, 22);
        A0E = clu15;
        CLU clu16 = new CLU("NUX", 15, 900);
        A0H = clu16;
        CLU clu17 = new CLU("STORIES_TRAY", 16, 901);
        A0L = clu17;
        CLU clu18 = new CLU("NULL_STATE", 17, 902);
        A0G = clu18;
        CLU clu19 = new CLU("END_OF_FEED", 18, 903);
        A07 = clu19;
        CLU clu20 = new CLU("PAGINATION_LOADER", 19, 904);
        A0I = clu20;
        CLU clu21 = new CLU("CHAT_WITH_FRIENDS", 20, 23);
        A04 = clu21;
        CLU clu22 = new CLU("FB_POST_MEMORIES", 21, 24);
        A08 = clu22;
        CLU clu23 = new CLU("AGGREGATED_BIRTHDAYS", 22, 25);
        A02 = clu23;
        CLU clu24 = new CLU("DEBUG_BANNER", 23, 905);
        A06 = clu24;
        CLU[] cluArr = {clu, clu2, clu3, clu4, clu5, clu6, clu7, clu8, clu9, clu10, clu11, clu12, clu13, clu14, clu15, clu16, clu17, clu18, clu19, clu20, clu21, clu22, clu23, clu24, new CLU("GENERIC_ITEM", 24, 906)};
        A01 = cluArr;
        A00 = AbstractC269016z.A00(cluArr);
    }

    public CLU(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static CLU valueOf(String str) {
        return (CLU) Enum.valueOf(CLU.class, str);
    }

    public static CLU[] values() {
        return (CLU[]) A01.clone();
    }
}
