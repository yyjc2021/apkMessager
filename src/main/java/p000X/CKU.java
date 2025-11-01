package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKU[] A01;
    public static final CKU A02;
    public static final CKU A03;
    public static final CKU A04;
    public static final CKU A05;
    public static final CKU A06;
    public static final CKU A07;
    public static final CKU A08;
    public static final CKU A09;
    public static final CKU A0A;
    public static final CKU A0B;
    public static final CKU A0C;
    public static final CKU A0D;
    public static final CKU A0E;
    public static final CKU A0F;

    static {
        CKU cku = new CKU("WORK", 0);
        A0F = cku;
        CKU cku2 = new CKU("CURRENT_CITY", 1);
        A06 = cku2;
        CKU cku3 = new CKU("EDUCATION", 2);
        A08 = cku3;
        CKU cku4 = new CKU("AT_WORK_JOB_TITLE", 3);
        A05 = cku4;
        CKU cku5 = new CKU("AT_WORK_EMOJI_STATUS", 4);
        A04 = cku5;
        CKU cku6 = new CKU("MESSENGER_ONLY_COUNTRY", 5);
        A0B = cku6;
        CKU cku7 = new CKU("ACCOUNT_RECENCY", 6);
        A03 = cku7;
        CKU cku8 = new CKU("DIFFERENT_FROM_FB_FRIEND", 7);
        A07 = cku8;
        CKU cku9 = new CKU("ACCOUNT_AGE", 8);
        A02 = cku9;
        CKU cku10 = new CKU("FRIENDS", 9);
        A09 = cku10;
        CKU cku11 = new CKU("MUTUAL_FRIENDS", 10);
        A0C = cku11;
        CKU cku12 = new CKU("GROUP_ADMIN_OF_COMMON_GROUP", 11);
        A0A = cku12;
        CKU cku13 = new CKU("SUNSTONE_MATCHED_FOR_THREAD", 12);
        A0E = cku13;
        CKU cku14 = new CKU("OTHER", 13);
        A0D = cku14;
        CKU[] ckuArr = {cku, cku2, cku3, cku4, cku5, cku6, cku7, cku8, cku9, cku10, cku11, cku12, cku13, cku14};
        A01 = ckuArr;
        A00 = AbstractC269016z.A00(ckuArr);
    }

    public CKU(String str, int i) {
    }

    public static CKU valueOf(String str) {
        return (CKU) Enum.valueOf(CKU.class, str);
    }

    public static CKU[] values() {
        return (CKU[]) A01.clone();
    }
}
