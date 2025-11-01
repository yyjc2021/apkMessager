package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKH[] A01;
    public static final CKH A02;
    public static final CKH A03;
    public static final CKH A04;
    public static final CKH A05;
    public static final CKH A06;
    public static final CKH A07;

    static {
        CKH ckh = new CKH("OptOutSuccess", 0);
        A04 = ckh;
        CKH ckh2 = new CKH("DeleteSuccess", 1);
        A02 = ckh2;
        CKH ckh3 = new CKH("GDriveDeleteSuccess", 2);
        A03 = ckh3;
        CKH ckh4 = new CKH("TrustedContactDeleteSuccess", 3);
        A07 = ckh4;
        CKH ckh5 = new CKH("PasskeyDeleted", 4);
        A05 = ckh5;
        CKH ckh6 = new CKH("ResetChatDeleteSuccess", 5);
        A06 = ckh6;
        CKH[] ckhArr = {ckh, ckh2, ckh3, ckh4, ckh5, ckh6};
        A01 = ckhArr;
        A00 = AbstractC269016z.A00(ckhArr);
    }

    public CKH(String str, int i) {
    }

    public static CKH valueOf(String str) {
        return (CKH) Enum.valueOf(CKH.class, str);
    }

    public static CKH[] values() {
        return (CKH[]) A01.clone();
    }
}
