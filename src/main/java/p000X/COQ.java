package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COQ implements InterfaceC30057E6u {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COQ[] A01;
    public static final COQ A02;
    public static final COQ A03;
    public static final COQ A04;
    public static final COQ A05;
    public static final COQ A06;
    public static final COQ A07;
    public static final COQ A08;
    public static final COQ A09;
    public static final COQ A0A;
    public static final COQ A0B;
    public static final COQ A0C;
    public static final COQ A0D;
    public static final COQ A0E;
    public static final COQ A0F;
    public static final COQ A0G;
    public final String text;

    static {
        COQ coq = new COQ("CLICK_STICKER_TAG", 0, "click_sticker_tag");
        A03 = coq;
        COQ coq2 = new COQ("VIEW_STICKER_TAGS", 1, "view_sticker_tags");
        A0F = coq2;
        COQ coq3 = new COQ("SEND_TRENDING_STICKER", 2, "send_trending_sticker");
        A0D = coq3;
        COQ coq4 = new COQ("VIEW_TRENDING_STICKERS", 3, "view_trending_stickers");
        A0G = coq4;
        COQ coq5 = new COQ("FAILED_LOADING_TRENDING_STICKERS", 4, "failed_loading_trending_stickers");
        A06 = coq5;
        COQ coq6 = new COQ("REQUEST_PREVIEW", 5, "request_preview");
        A0C = coq6;
        COQ coq7 = new COQ("OPEN_STICKER_KEYBOARD", 6, "open_sticker_keyboard");
        A08 = coq7;
        COQ coq8 = new COQ("CLICK_STICKER_MESSAGE_TO_OPEN_STICKER_KEYBOARD", 7, "click_sticker_message_to_open_sticker_keyboard");
        A02 = coq8;
        COQ coq9 = new COQ("CLOSE_STICKER_KEYBOARD", 8, "close_sticker_keyboard");
        A04 = coq9;
        COQ coq10 = new COQ("OPEN_STICKER_SEARCH", 9, "open_sticker_search");
        A09 = coq10;
        COQ coq11 = new COQ("OPEN_STICKER_STORE", 10, "open_sticker_store");
        A0A = coq11;
        COQ coq12 = new COQ("STICKER_SEARCH_STARTED", 11, "sticker_search_started");
        A0E = coq12;
        COQ coq13 = new COQ("OPEN_SUGGESTED_KEYBOARD", 12, "open_suggested_keyboard");
        A0B = coq13;
        COQ coq14 = new COQ("CLOSE_SUGGESTED_KEYBOARD", 13, "close_suggested_keyboard");
        A05 = coq14;
        COQ coq15 = new COQ("OPEN_AVATAR_STICKER_KEYBOARD", 14, "open_avatar_sticker_keyboard");
        A07 = coq15;
        COQ[] coqArr = {coq, coq2, coq3, coq4, coq5, coq6, coq7, coq8, coq9, coq10, coq11, coq12, coq13, coq14, coq15};
        A01 = coqArr;
        A00 = AbstractC269016z.A00(coqArr);
    }

    public COQ(String str, int i, String str2) {
        this.text = str2;
    }

    public static COQ valueOf(String str) {
        return (COQ) Enum.valueOf(COQ.class, str);
    }

    public static COQ[] values() {
        return (COQ[]) A01.clone();
    }
}
