package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLC[] A01;
    public static final FLC A02;
    public static final FLC A03;
    public static final FLC A04;
    public static final FLC A05;
    public static final FLC A06;
    public static final FLC A07;
    public static final FLC A08;
    public static final FLC A09;
    public static final FLC A0A;
    public static final FLC A0B;
    public static final FLC A0C;
    public static final FLC A0D;
    public static final FLC A0E;
    public static final FLC A0F;

    static {
        FLC flc = new FLC("AI_PAPER_PLANE_SEND", 0);
        A03 = flc;
        FLC flc2 = new FLC("AI_KEYBOARD_SEND", 1);
        A02 = flc2;
        FLC flc3 = new FLC("META_AI_RING", 2);
        A08 = flc3;
        FLC flc4 = new FLC("META_AI_VOICE", 3);
        A09 = flc4;
        FLC flc5 = new FLC("CLEAR_SEARCH", 4);
        A04 = flc5;
        FLC flc6 = new FLC("COPY", 5);
        A05 = flc6;
        FLC flc7 = new FLC("THUMB_UP", 6);
        A0F = flc7;
        FLC flc8 = new FLC("THUMB_DOWN", 7);
        A0E = flc8;
        FLC flc9 = new FLC("FORWARD", 8);
        A07 = flc9;
        FLC flc10 = new FLC("THREE_DOT_MENU", 9);
        A0D = flc10;
        FLC flc11 = new FLC("SEE_MORE_WITH_SNIPPET", 10);
        A0B = flc11;
        FLC flc12 = new FLC("SEARCH", 11);
        A0A = flc12;
        FLC flc13 = new FLC("ERROR_STATE_TRY_AGAIN", 12);
        A06 = flc13;
        FLC flc14 = new FLC("SUMMARY_PILL", 13);
        A0C = flc14;
        FLC[] flcArr = {flc, flc2, flc3, flc4, flc5, flc6, flc7, flc8, flc9, flc10, flc11, flc12, flc13, flc14};
        A01 = flcArr;
        A00 = AbstractC269016z.A00(flcArr);
    }

    public FLC(String str, int i) {
    }

    public static FLC valueOf(String str) {
        return (FLC) Enum.valueOf(FLC.class, str);
    }

    public static FLC[] values() {
        return (FLC[]) A01.clone();
    }
}
