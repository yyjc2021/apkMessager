package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLO[] A01;
    public static final CLO A02;
    public static final CLO A03;
    public static final CLO A04;
    public static final CLO A05;
    public static final CLO A06;
    public static final CLO A07;
    public static final CLO A08;
    public static final CLO A09;
    public static final CLO A0A;
    public final String value;

    static {
        CLO clo = new CLO("MENTIONS", 0, "notes_nux_mentions");
        A06 = clo;
        CLO clo2 = new CLO("MOOD", 1, "notes_nux_moods");
        A07 = clo2;
        CLO clo3 = new CLO("LIGHTWEIGHT_REACTIONS", 2, "notes_nux_lightweight_reactions");
        A04 = clo3;
        CLO clo4 = new CLO("GIF_NOTES", 3, "notes_nux_gifs");
        A03 = clo4;
        CLO clo5 = new CLO("LYRICS", 4, "notes_nux_lyrics");
        A05 = clo5;
        CLO clo6 = new CLO("NOTE_EXPIRATION", 5, "notes_nux_custom_expiration");
        A08 = clo6;
        CLO clo7 = new CLO("COPY_PASTE", 6, "notes_nux_copy_paste");
        A02 = clo7;
        CLO clo8 = new CLO("PROMPTS", 7, "notes_nux_prompts");
        A09 = clo8;
        CLO clo9 = new CLO("PUBLIC_AUDIENCE", 8, "notes_nux_public_audience");
        A0A = clo9;
        CLO[] cloArr = {clo, clo2, clo3, clo4, clo5, clo6, clo7, clo8, clo9};
        A01 = cloArr;
        A00 = AbstractC269016z.A00(cloArr);
    }

    public CLO(String str, int i, String str2) {
        this.value = str2;
    }

    public static CLO valueOf(String str) {
        return (CLO) Enum.valueOf(CLO.class, str);
    }

    public static CLO[] values() {
        return (CLO[]) A01.clone();
    }
}
