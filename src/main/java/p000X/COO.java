package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COO implements InterfaceC30057E6u {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COO[] A01;
    public static final COO A02;
    public static final COO A03;
    public static final COO A04;
    public static final COO A05;
    public static final COO A06;
    public static final COO A07;
    public final String actionName;

    static {
        COO coo = new COO("OPEN_EMOJI_KEYBOARD", 0, "open_emoji_keyboard");
        A07 = coo;
        COO coo2 = new COO("EXPAND_EMOJI_TAB", 1, "expand_emoji_tab");
        A04 = coo2;
        COO coo3 = new COO("LONG_PRESS_EMOJI", 2, "long_press_emoji");
        A06 = coo3;
        COO coo4 = new COO("FOOTER_TAP", 3, "footer_tap");
        A05 = coo4;
        COO coo5 = new COO("EMOJI_TAB_SCROLL", 4, "emoji_tab_scroll");
        A03 = coo5;
        COO coo6 = new COO("ADD_EMOJI_TO_TEXT", 5, "add_emoji_to_text");
        A02 = coo6;
        COO[] cooArr = {coo, coo2, coo3, coo4, coo5, coo6};
        A01 = cooArr;
        A00 = AbstractC269016z.A00(cooArr);
    }

    public COO(String str, int i, String str2) {
        this.actionName = str2;
    }

    public static COO valueOf(String str) {
        return (COO) Enum.valueOf(COO.class, str);
    }

    public static COO[] values() {
        return (COO[]) A01.clone();
    }
}
