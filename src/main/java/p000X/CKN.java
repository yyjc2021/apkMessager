package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKN[] A01;
    public static final CKN A02;
    public static final CKN A03;
    public static final CKN A04;
    public static final CKN A05;
    public static final CKN A06;
    public static final CKN A07;
    public static final CKN A08;
    public static final CKN A09;

    static {
        CKN ckn = new CKN("PLAYER_STATE_UNINITIALIZED", 0);
        A07 = ckn;
        CKN ckn2 = new CKN("PLAYER_STATE_UNSTARTED", 1);
        A09 = ckn2;
        CKN ckn3 = new CKN("PLAYER_STATE_ENDED", 2);
        A04 = ckn3;
        CKN ckn4 = new CKN("PLAYER_STATE_PLAYING", 3);
        A06 = ckn4;
        CKN ckn5 = new CKN("PLAYER_STATE_PAUSED", 4);
        A05 = ckn5;
        CKN ckn6 = new CKN("PLAYER_STATE_BUFFERING", 5);
        A02 = ckn6;
        CKN ckn7 = new CKN("PLAYER_STATE_CUED", 6);
        A03 = ckn7;
        CKN ckn8 = new CKN("PLAYER_STATE_UNKNOWN", 7);
        A08 = ckn8;
        CKN[] cknArr = {ckn, ckn2, ckn3, ckn4, ckn5, ckn6, ckn7, ckn8};
        A01 = cknArr;
        A00 = AbstractC269016z.A00(cknArr);
    }

    public CKN(String str, int i) {
    }

    public static CKN valueOf(String str) {
        return (CKN) Enum.valueOf(CKN.class, str);
    }

    public static CKN[] values() {
        return (CKN[]) A01.clone();
    }
}
