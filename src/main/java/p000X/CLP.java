package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLP[] A01;
    public static final CLP A02;
    public static final CLP A03;
    public static final CLP A04;
    public static final CLP A05;
    public static final CLP A06;
    public static final CLP A07;
    public static final CLP A08;
    public static final CLP A09;
    public static final CLP A0A;
    public static final CLP A0B;
    public static final CLP A0C;
    public static final CLP A0D;
    public final int requiredCapability;

    static {
        CLP clp = new CLP("RECENT_EMOJIS", 0, -1);
        A0B = clp;
        CLP clp2 = new CLP("GEN_AI_STICKERS_SEARCH", 1, 149);
        A06 = clp2;
        CLP clp3 = new CLP("GEN_AI_TRENDING_STICKERS", 2, 149);
        A07 = clp3;
        CLP clp4 = new CLP("STICKER_SUGGESTIONS", 3, 3);
        A0D = clp4;
        CLP clp5 = new CLP("AVATAR_POWER_UPS", 4, 59);
        A02 = clp5;
        CLP clp6 = new CLP("POWER_UPS_HEADER", 5, 59);
        A0A = clp6;
        CLP clp7 = new CLP("POWER_UPS_CONTENT", 6, 59);
        A09 = clp7;
        CLP clp8 = new CLP("AVATAR_SEARCH", 7, 286);
        A04 = clp8;
        CLP clp9 = new CLP("BIRTHDAY", 8, -1);
        A05 = clp9;
        CLP clp10 = new CLP("STICKER_SEARCH", 9, 3);
        A0C = clp10;
        CLP clp11 = new CLP("GIF_SEARCH", 10, 4);
        A08 = clp11;
        CLP clp12 = new CLP("AVATAR_QUESTS", 11, 286);
        A03 = clp12;
        CLP[] clpArr = {clp, clp2, clp3, clp4, clp5, clp6, clp7, clp8, clp9, clp10, clp11, clp12};
        A01 = clpArr;
        A00 = AbstractC269016z.A00(clpArr);
    }

    public CLP(String str, int i, int i2) {
        this.requiredCapability = i2;
    }

    public static CLP valueOf(String str) {
        return (CLP) Enum.valueOf(CLP.class, str);
    }

    public static CLP[] values() {
        return (CLP[]) A01.clone();
    }
}
