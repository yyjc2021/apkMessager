package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKP[] A01;
    public static final CKP A02;
    public static final CKP A03;
    public static final CKP A04;
    public static final CKP A05;
    public static final CKP A06;
    public static final CKP A07;
    public static final CKP A08;
    public static final CKP A09;
    public static final CKP A0A;

    static {
        CKP ckp = new CKP("SKIPPED_PLAY_SERVICE_NOT_AVAILABLE", 0);
        A0A = ckp;
        CKP ckp2 = new CKP("SKIPPED_AUTO_BACKUP_BUILD_NOT_SUPPORTED", 1);
        A05 = ckp2;
        CKP ckp3 = new CKP("SKIPPED_AUTO_BACKUP_OPT_OUT_STATUS_UNAVAILABLE", 2);
        A09 = ckp3;
        CKP ckp4 = new CKP("SKIPPED_AUTO_BACKUP_OPTED_OUT", 3);
        A08 = ckp4;
        CKP ckp5 = new CKP("SKIPPED_AUTO_BACKUP_FETCH_TPID_FAILURE", 4);
        A06 = ckp5;
        CKP ckp6 = new CKP("SKIPPED_AUTO_BACKUP_NO_RC_IN_DEVICE", 5);
        A07 = ckp6;
        CKP ckp7 = new CKP("AUTO_BACKUP_RESTORE_SUCCESS", 6);
        A02 = ckp7;
        CKP ckp8 = new CKP("FAILED_AUTO_BACKUP_ADD_DEVICE_FAILURE", 7);
        A03 = ckp8;
        CKP ckp9 = new CKP("FAILED_AUTO_BACKUP_WRONG_CODE", 8);
        A04 = ckp9;
        CKP[] ckpArr = {ckp, ckp2, ckp3, ckp4, ckp5, ckp6, ckp7, ckp8, ckp9};
        A01 = ckpArr;
        A00 = AbstractC269016z.A00(ckpArr);
    }

    public CKP(String str, int i) {
    }

    public static CKP valueOf(String str) {
        return (CKP) Enum.valueOf(CKP.class, str);
    }

    public static CKP[] values() {
        return (CKP[]) A01.clone();
    }
}
