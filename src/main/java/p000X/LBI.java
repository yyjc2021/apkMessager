package p000X;

/* loaded from: classes9.dex */
public enum LBI implements InterfaceC50449OTe {
    SEND_OR_REQUEST("send_or_request"),
    RECEIVE("receive"),
    PAYMENT_SETTING("payment_setting"),
    THREAD_DETAILS("thread_details"),
    REMINDER_BANNER("reminder_banner"),
    RECEIPT_VIEW("receipt_view"),
    UNDERLINE_TRIGGER("underline_trigger"),
    FBPAY_HUB("fbpay_hub"),
    SHARED_PAYMENT_REQUEST("shared_payment_request");

    public String mValue;

    LBI(String str) {
        this.mValue = str;
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
