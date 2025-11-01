package p000X;

import com.facebook.acra.criticaldata.CriticalAppData;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CKM extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKM[] A01;
    public static final CKM A02;
    public static final CKM A03;
    public static final CKM A04;
    public static final CKM A05;
    public static final CKM A06;
    public static final CKM A07;
    public static final CKM A08;
    public static final CKM A09;

    static {
        CKM ckm = new CKM(CriticalAppData.DEVICE_ID, 0);
        A02 = ckm;
        CKM ckm2 = new CKM("MAC_ADDRESS", 1);
        A03 = ckm2;
        CKM ckm3 = new CKM(PaymentDetailChangeTypes$Companion.PHONE_NUMBER, 2);
        A04 = ckm3;
        CKM ckm4 = new CKM("SESSION_TOKEN", 3);
        A05 = ckm4;
        CKM ckm5 = new CKM(CriticalAppData.USER_ID, 4);
        A08 = ckm5;
        CKM ckm6 = new CKM("USERNAME", 5);
        A06 = ckm6;
        CKM ckm7 = new CKM("USER_EMAIL", 6);
        A07 = ckm7;
        CKM ckm8 = new CKM("USER_PHONE", 7);
        A09 = ckm8;
        CKM[] ckmArr = {ckm, ckm2, ckm3, ckm4, ckm5, ckm6, ckm7, ckm8};
        A01 = ckmArr;
        A00 = AbstractC269016z.A00(ckmArr);
    }

    public CKM(String str, int i) {
        super(str, i);
    }

    public static CKM valueOf(String str) {
        return (CKM) Enum.valueOf(CKM.class, str);
    }

    public static CKM[] values() {
        return (CKM[]) A01.clone();
    }
}
