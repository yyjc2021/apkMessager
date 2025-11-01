package p000X;

/* loaded from: classes11.dex */
public final class SXT extends Enum {
    public static final /* synthetic */ SXT[] A00;
    public static final SXT A01;
    public final String serverValue;

    static {
        SXT sxtA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxtA00;
        SXT sxtA002 = A00("CHANGE_PIN_CONFIRM_NEW_PIN", 1);
        SXT sxtA003 = A00("CHANGE_PIN_CREATE_NEW_PIN", 2);
        SXT sxtA004 = A00("CHANGE_PIN_NEW_PIN_CREATED", 3);
        SXT sxtA005 = A00("CONFIRM_PIN", 4);
        SXT sxtA006 = A00("CONNECT_CVV_VERIFICATION", 5);
        SXT sxtA007 = A00("CONNECT_PAYPAL_VERIFICATION", 6);
        SXT sxtA008 = A00("CONNECT_PIN_VERIFICATION", 7);
        SXT sxtA009 = A00("CONNECT_WITH_PIN_AUTH_FAILURE_CVV_FALLBACK", 8);
        SXT sxtA0010 = A00("CONNECT_WITH_PIN_AUTH_FAILURE_PAYPAL_FALLBACK", 9);
        SXT sxtA0011 = A00("CONNECT_WITH_PIN_AUTH_FAILURE_SDC_FALLBACK", 10);
        SXT sxtA0012 = A00("CREATE_BIO", 11);
        SXT sxtA0013 = A00("CREATE_PIN", 12);
        SXT sxtA0014 = A00("DISABLE_BIO_CONFORMATION", 13);
        SXT sxtA0015 = A00("DISABLE_PIN_CONFIRMATION", 14);
        SXT sxtA0016 = A00("FORGOT_PIN_RESET_WITH_PASSWORD", 15);
        SXT sxtA0017 = A00("LEAVE_WITHOUT_ENTERING_CVV_TO_CONNECT_DIALOG", 16);
        SXT sxtA0018 = A00("LEAVE_WITHOUT_ENTERING_PIN_TO_CONNECT_DIALOG", 17);
        SXT sxtA0019 = A00("LEAVE_WITHOUT_LOG_IN_PAYPAL_TO_CONNECT_DIALOG", 18);
        SXT sxtA0020 = A00("LEAVE_WITHOUT_RESETTING_PIN_CONFIRMATION", 19);
        SXT sxtA0021 = A00("PIN_CREATED", 20);
        SXT sxtA0022 = A00("PIN_VERIFY_TO_CHECKOUT", 21);
        SXT sxtA0023 = A00("RESET_CONFIRM_NEW_PIN", 22);
        SXT sxtA0024 = A00("RESET_CREATE_NEW_PIN", 23);
        SXT sxtA0025 = A00("RESET_NEW_PIN_CREATED", 24);
        SXT sxtA0026 = A00("RESET_PIN_WITH_PASSWORD", 25);
        SXT sxtA0027 = A00("SETUP_PIN_TO_CREATE_BIO_CONFIRMATION", 26);
        SXT[] sxtArr = new SXT[35];
        System.arraycopy(new SXT[]{A00("UNABLE_TO_CONNECT_CHECKOUT", 27), A00("UNABLE_TO_CONNECT_HUB", 28), A00("VERIFY_BIO_TO_DISABLE_BIO", 29), A00("VERIFY_BIO_TO_ENABLE_BIO", 30), A00("VERIFY_BIO_TO_PAY", 31), A00("VERIFY_PIN_HUB", 32), A00("VERIFY_PIN_TO_CHANGE_PIN", 33), A00("VERIFY_PIN_TO_PAY", 34)}, C18O.A1X(new SXT[]{sxtA00, sxtA002, sxtA003, sxtA004, sxtA005, sxtA006, sxtA007, sxtA008, sxtA009, sxtA0010, sxtA0011, sxtA0012, sxtA0013, sxtA0014, sxtA0015, sxtA0016, sxtA0017, sxtA0018, sxtA0019, sxtA0020, sxtA0021, sxtA0022, sxtA0023, sxtA0024, sxtA0025, sxtA0026, sxtA0027}, sxtArr) ? 1 : 0, sxtArr, 27, 8);
        A00 = sxtArr;
    }

    public SXT(String str, int i, String str2) {
        super(str, i);
        this.serverValue = str2;
    }

    public static SXT A00(String str, int i) {
        return new SXT(str, i, str);
    }

    public static SXT valueOf(String str) {
        return (SXT) Enum.valueOf(SXT.class, str);
    }

    public static SXT[] values() {
        return (SXT[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
