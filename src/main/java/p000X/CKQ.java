package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKQ[] A01;
    public static final CKQ A02;
    public static final CKQ A03;
    public static final CKQ A04;
    public static final CKQ A05;
    public static final CKQ A06;
    public static final CKQ A07;
    public static final CKQ A08;
    public static final CKQ A09;
    public static final CKQ A0A;

    static {
        CKQ ckq = new CKQ("NOT_ELIGIBLE", 0);
        A08 = ckq;
        CKQ ckq2 = new CKQ("SKIP_ONBOARDED", 1);
        A0A = ckq2;
        CKQ ckq3 = new CKQ("FAIL_NO_BACKUPS", 2);
        A06 = ckq3;
        CKQ ckq4 = new CKQ("FAIL_NOT_META_OWNED_EB", 3);
        A05 = ckq4;
        CKQ ckq5 = new CKQ("FAIL_MAILBOX_ERROR", 4);
        A04 = ckq5;
        CKQ ckq6 = new CKQ("FAIL_FETCH_STATUS", 5);
        A03 = ckq6;
        CKQ ckq7 = new CKQ("FAIL_NO_RECOVERY_CODE", 6);
        A07 = ckq7;
        CKQ ckq8 = new CKQ("FAIL_ADD_DEVICE", 7);
        A02 = ckq8;
        CKQ ckq9 = new CKQ("ONBOARDED", 8);
        A09 = ckq9;
        CKQ[] ckqArr = {ckq, ckq2, ckq3, ckq4, ckq5, ckq6, ckq7, ckq8, ckq9};
        A01 = ckqArr;
        A00 = AbstractC269016z.A00(ckqArr);
    }

    public CKQ(String str, int i) {
    }

    public static CKQ valueOf(String str) {
        return (CKQ) Enum.valueOf(CKQ.class, str);
    }

    public static CKQ[] values() {
        return (CKQ[]) A01.clone();
    }
}
