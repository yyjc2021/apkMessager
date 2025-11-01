package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A05' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes9.dex */
public final class ML4 implements InterfaceC50449OTe {
    public static final /* synthetic */ ML4[] A00;
    public static final ML4 A01;
    public static final ML4 A02;
    public static final ML4 A03;
    public static final ML4 A04;
    public static final ML4 A05;
    public static final ML4 A06;
    public static final ML4 A07;
    public static final ML4 A08;
    public static final ML4 A09;
    public static final ML4 A0A;
    public static final ML4 A0B;
    public final ML8 mNewPaymentOptionType;
    public final String mValue;

    static {
        ML4 ml4 = new ML4(ML8.NEW_ALT_PAY, "ALT_PAY", "alt_pay", 0);
        A01 = ml4;
        ML4 ml42 = new ML4(ML8.NEW_BANK_ACCOUNT, "BANK_ACCOUNT", "bank_account", 1);
        A02 = ml42;
        ML4 ml43 = new ML4(ML8.NEW_CREDIT_CARD, "CREDIT_CARD", "cc", 2);
        A03 = ml43;
        ML4 ml44 = new ML4(ML8.NEW_NET_BANKING, "NET_BANKING", "net_banking", 3);
        A04 = ml44;
        ML8 ml8 = ML8.NEW_PAYPAL;
        ML4 ml45 = new ML4(ml8, "PAYPAL_BILLING_AGREEMENT", "paypal_ba", 4);
        A05 = ml45;
        ML4 ml46 = new ML4(ml8, "PAYPAL_JWT_TOKEN", "paypal_jwt_token", 5);
        A07 = ml46;
        ML4 ml47 = new ML4(ml8, "PAYPAL_FUNDING_OPTION", "p2p_paypal_funding_option", 6);
        A06 = ml47;
        ML4 ml48 = new ML4(ML8.STORED_VALUE_ACCOUNT, "STORED_VALUE_ACCOUNT", "stored_value", 7);
        A09 = ml48;
        ML4 ml49 = new ML4(ML8.NEW_WALLET, "WALLET", "wallet", 8);
        A0B = ml49;
        ML4 ml410 = new ML4(ML8.QR_CODE, "QR_CODE", "qr_code", 9);
        A08 = ml410;
        ML4 ml411 = new ML4(ML8.UNKNOWN, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 10);
        A0A = ml411;
        A00 = new ML4[]{ml4, ml42, ml43, ml44, ml45, ml46, ml47, ml48, ml49, ml410, ml411};
    }

    public ML4(ML8 ml8, String str, String str2, int i) {
        this.mValue = str2;
        this.mNewPaymentOptionType = ml8;
    }

    public static ML4 valueOf(String str) {
        return (ML4) Enum.valueOf(ML4.class, str);
    }

    public static ML4[] values() {
        return (ML4[]) A00.clone();
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
