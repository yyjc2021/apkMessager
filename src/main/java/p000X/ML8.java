package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes9.dex */
public enum ML8 implements InterfaceC50449OTe {
    ALTPAY_ADYEN("adyen"),
    NEW_ALT_PAY("new_alt_pay"),
    NEW_BANK_ACCOUNT("new_bank_account"),
    NEW_CREDIT_CARD("new_cc"),
    NEW_NET_BANKING("net_banking"),
    NEW_PAY_OVER_COUNTER("pay_over_counter"),
    NEW_PAYPAL("paypal"),
    NEW_WALLET("new_wallet"),
    STORED_VALUE_ACCOUNT("stored_value_account"),
    NEW_TOP_LEVEL_NET_BANKING("top_level_net_banking"),
    QR_CODE("qr_code"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN);

    public final String mValue;

    ML8(String str) {
        this.mValue = str;
    }

    public static ML8 A00(String str) {
        InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(str, values());
        ML8 ml8 = UNKNOWN;
        if (interfaceC50449OTeA00 == null) {
            interfaceC50449OTeA00 = ml8;
        }
        return (ML8) interfaceC50449OTeA00;
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
