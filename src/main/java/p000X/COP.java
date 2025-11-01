package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COP implements InterfaceC30057E6u {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COP[] A01;
    public static final COP A02;
    public static final COP A03;
    public static final COP A04;
    public static final COP A05;
    public static final COP A06;
    public static final COP A07;
    public static final COP A08;
    public static final COP A09;
    public static final COP A0A;
    public static final COP A0B;
    public final String text;

    static {
        COP cop = new COP("OPEN_GIF_KEYBOARD", 0, "open_gif_keyboard");
        A08 = cop;
        COP cop2 = new COP("REQUEST_PREVIEW", 1, "request_preview");
        A09 = cop2;
        COP cop3 = new COP("CLOSE_GIF_KEYBOARD", 2, "close_gif_keyboard");
        A02 = cop3;
        COP cop4 = new COP("GIF_SELECTED", 3, "gif_selected");
        A06 = cop4;
        COP cop5 = new COP("GIF_SEARCH_STARTED", 4, "gif_search_started");
        A05 = cop5;
        COP cop6 = new COP("SEARCH_CONTENT_FAILED", 5, "search_content_failed");
        A0A = cop6;
        COP cop7 = new COP("SEARCH_CONTENT_SUCCESS", 6, "search_content_success");
        A0B = cop7;
        COP cop8 = new COP("GIF_TAB_TAP", 7, "gif_tab_tap");
        A07 = cop8;
        COP cop9 = new COP("GIF_LONG_PRESS", 8, "gif_long_press");
        A04 = cop9;
        COP cop10 = new COP("GIF_IMPRESSION", 9, "gif_impression");
        A03 = cop10;
        COP[] copArr = {cop, cop2, cop3, cop4, cop5, cop6, cop7, cop8, cop9, cop10};
        A01 = copArr;
        A00 = AbstractC269016z.A00(copArr);
    }

    public COP(String str, int i, String str2) {
        this.text = str2;
    }

    public static COP valueOf(String str) {
        return (COP) Enum.valueOf(COP.class, str);
    }

    public static COP[] values() {
        return (COP[]) A01.clone();
    }
}
