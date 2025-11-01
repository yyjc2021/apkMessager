package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKV[] A01;
    public static final CKV A02;
    public static final CKV A03;
    public static final CKV A04;
    public static final CKV A05;
    public static final CKV A06;
    public static final CKV A07;
    public static final CKV A08;
    public static final CKV A09;
    public static final CKV A0A;
    public static final CKV A0B;
    public static final CKV A0C;
    public static final CKV A0D;
    public static final CKV A0E;
    public static final CKV A0F;
    public static final CKV A0G;
    public static final CKV A0H;

    static {
        CKV ckv = new CKV("THREAD_VIEW_INLINE_NON_BLOCKING_NUX", 0);
        A0C = ckv;
        CKV ckv2 = new CKV("THREAD_VIEW_INLINE_BLOCKING_NUX", 1);
        A0B = ckv2;
        CKV ckv3 = new CKV("THREAD_VIEW_INVOCATION_BLOCKING_NUX", 2);
        A0D = ckv3;
        CKV ckv4 = new CKV("META_AI_TAB", 3);
        A07 = ckv4;
        CKV ckv5 = new CKV("INTERSTITIAL_NUX", 4);
        A06 = ckv5;
        CKV ckv6 = new CKV("SEARCH", 5);
        A09 = ckv6;
        CKV ckv7 = new CKV("WRITE_WITH_AI", 6);
        A0H = ckv7;
        CKV ckv8 = new CKV("AI_CHATS_FULLSCREEN_BLOCKING_NUX", 7);
        A03 = ckv8;
        CKV ckv9 = new CKV("AI_BOT_PICKER", 8);
        A02 = ckv9;
        CKV ckv10 = new CKV("UGC_AI_CHAT", 9);
        A0E = ckv10;
        CKV ckv11 = new CKV("UGC_CREATION", 10);
        A0F = ckv11;
        CKV ckv12 = new CKV("AI_STUDIO_TAB", 11);
        A04 = ckv12;
        CKV ckv13 = new CKV("THREAD_HEADER", 12);
        A0A = ckv13;
        CKV ckv14 = new CKV("RENUX_ADMIN_TEXT", 13);
        A08 = ckv14;
        CKV ckv15 = new CKV("AI_TRAINING_ADMIN_TEXT_NUX", 14);
        A05 = ckv15;
        CKV ckv16 = new CKV("UGC_IMMERSIVE_CHARACTER", 15);
        A0G = ckv16;
        CKV[] ckvArr = {ckv, ckv2, ckv3, ckv4, ckv5, ckv6, ckv7, ckv8, ckv9, ckv10, ckv11, ckv12, ckv13, ckv14, ckv15, ckv16};
        A01 = ckvArr;
        A00 = AbstractC269016z.A00(ckvArr);
    }

    public CKV(String str, int i) {
    }

    public static CKV valueOf(String str) {
        return (CKV) Enum.valueOf(CKV.class, str);
    }

    public static CKV[] values() {
        return (CKV[]) A01.clone();
    }
}
