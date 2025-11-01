package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKB[] A01;
    public static final CKB A02;
    public static final CKB A03;
    public static final CKB A04;
    public static final CKB A05;
    public static final CKB A06;

    static {
        CKB ckb = new CKB("MEDIA_VIEWER", 0);
        A04 = ckb;
        CKB ckb2 = new CKB("RICH_RESPONSE_MEDIA_VIEWER", 1);
        A05 = ckb2;
        CKB ckb3 = new CKB("THREAD_SETTINGS", 2);
        A06 = ckb3;
        CKB ckb4 = new CKB("HIGHLIGHTS_TAB", 3);
        A03 = ckb4;
        CKB ckb5 = new CKB("BLOKS_XMA_INLINE_VIDEO_ATTACHMENT", 4);
        A02 = ckb5;
        CKB[] ckbArr = {ckb, ckb2, ckb3, ckb4, ckb5};
        A01 = ckbArr;
        A00 = AbstractC269016z.A00(ckbArr);
    }

    public CKB(String str, int i) {
    }

    public static CKB valueOf(String str) {
        return (CKB) Enum.valueOf(CKB.class, str);
    }

    public static CKB[] values() {
        return (CKB[]) A01.clone();
    }
}
