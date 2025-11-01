package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MKp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46663MKp implements AnonymousClass088 {
    public static final /* synthetic */ EnumC46663MKp[] A00;
    public static final EnumC46663MKp A01;
    public static final EnumC46663MKp A02;
    public static final EnumC46663MKp A03;
    public static final EnumC46663MKp A04;
    public static final EnumC46663MKp A05;
    public static final EnumC46663MKp A06;
    public static final EnumC46663MKp A07;
    public static final EnumC46663MKp A08;
    public static final EnumC46663MKp A09;
    public static final EnumC46663MKp A0A;
    public static final EnumC46663MKp A0B;
    public final String mValue;

    static {
        EnumC46663MKp enumC46663MKpA00 = A00("CDS_OTP_CONFIRM_PHONE_NUMBER_SCREEN", "cds_otp_confirm_phone_number_screen", 0);
        EnumC46663MKp enumC46663MKpA002 = A00("CDS_OTP_ENTER_CODE", "cds_otp_enter_code", 1);
        EnumC46663MKp enumC46663MKpA003 = A00("CHECKOUT", "checkout", 2);
        EnumC46663MKp enumC46663MKpA004 = A00("COMET_DOC_UPLOAD", "comet_doc_upload", 3);
        EnumC46663MKp enumC46663MKpA005 = A00("COULD_NOT_VERIFY", "could_not_verify", 4);
        EnumC46663MKp enumC46663MKpA006 = A00("DOC_UPLOAD_DECLINE", "doc_upload_decline", 5);
        EnumC46663MKp enumC46663MKpA007 = A00("DOC_UPLOAD_DECLINE_REAPPEAL", "doc_upload_decline_reappeal", 6);
        EnumC46663MKp enumC46663MKpA008 = A00("DOC_UPLOAD_GENERIC_UPLOADER", "doc_upload_generic_uploader", 7);
        EnumC46663MKp enumC46663MKpA009 = A00("DOC_UPLOAD_IN_PROGRESS", "doc_upload_in_progress", 8);
        EnumC46663MKp enumC46663MKpA0010 = A00("DOC_UPLOAD_INIT", "doc_upload_init", 9);
        EnumC46663MKp enumC46663MKpA0011 = A00("DOC_UPLOAD_NO_DATA", "doc_upload_no_data", 10);
        EnumC46663MKp enumC46663MKpA0012 = A00("DOC_UPLOAD_REDIRECT", "doc_upload_redirect", 11);
        EnumC46663MKp enumC46663MKpA0013 = A00("DOC_UPLOAD_SUCCESS", "doc_upload_success", 12);
        EnumC46663MKp enumC46663MKpA0014 = A00("DYNAMIC_AUTH", "dynamic_authentication", 13);
        A01 = enumC46663MKpA0014;
        EnumC46663MKp enumC46663MKpA0015 = A00("FBPAY_CONFIRM_PIN", "fbpay_confirm_pin", 14);
        A02 = enumC46663MKpA0015;
        EnumC46663MKp enumC46663MKpA0016 = A00("FBPAY_CREATE_PIN", "fbpay_create_pin", 15);
        A03 = enumC46663MKpA0016;
        EnumC46663MKp enumC46663MKpA0017 = A00("FBPAY_FORGET_PIN", "fbpay_forget_pin", 16);
        A04 = enumC46663MKpA0017;
        EnumC46663MKp enumC46663MKpA0018 = A00("FBPAY_RESET_PIN", "reset_pin", 17);
        A05 = enumC46663MKpA0018;
        EnumC46663MKp enumC46663MKpA0019 = A00("FBPAY_VERIFY_BIO", "fbpay_verify_bio", 18);
        A06 = enumC46663MKpA0019;
        EnumC46663MKp enumC46663MKpA0020 = A00("FBPAY_VERIFY_CVV", "fbpay_verify_cvv", 19);
        A07 = enumC46663MKpA0020;
        EnumC46663MKp enumC46663MKpA0021 = A00("FBPAY_VERIFY_PAYPAL", "fbpay_verify_paypal", 20);
        A08 = enumC46663MKpA0021;
        EnumC46663MKp enumC46663MKpA0022 = A00("FBPAY_VERIFY_PIN", "fbpay_verify_pin", 21);
        A09 = enumC46663MKpA0022;
        EnumC46663MKp enumC46663MKpA0023 = A00("FETCH_ENCRYPTION_KEY", "fetch_encryption_key", 22);
        A0A = enumC46663MKpA0023;
        EnumC46663MKp enumC46663MKpA0024 = A00("LEAVE_WITHOUT_RESET", "leave_without_reset", 23);
        EnumC46663MKp enumC46663MKpA0025 = A00("OC_OTP", "oc_otp", 24);
        EnumC46663MKp enumC46663MKpA0026 = A00("OC_PIN", "oc_pin", 25);
        EnumC46663MKp enumC46663MKpA0027 = A00("OTP_CONFIRM_PHONE_OR_EMAIL", "otp_confirm_phone_or_email", 26);
        EnumC46663MKp enumC46663MKpA0028 = A00("OTP_ENTER_CODE", "otp_enter_code", 27);
        EnumC46663MKp enumC46663MKpA0029 = A00("PASSKEY_VERIFICATION", "passkey_verification", 28);
        EnumC46663MKp enumC46663MKpA0030 = A00("PASSWORD_VERIFICATION", "password_verification", 29);
        EnumC46663MKp enumC46663MKpA0031 = A00("RESET_PIN_CONFIRM", "reset_pin_confirm", 30);
        A0B = enumC46663MKpA0031;
        EnumC46663MKp[] enumC46663MKpArr = new EnumC46663MKp[44];
        System.arraycopy(new EnumC46663MKp[]{enumC46663MKpA0028, enumC46663MKpA0029, enumC46663MKpA0030, enumC46663MKpA0031, A00("RESET_PIN_CVV", "reset_pin_cvv", 31), A00("RESET_PIN_PAYPAL", "reset_pin_paypal", 32), A00("RESET_WITH_ANOTHER_FACTOR", "reset_with_another_factor", 33), A00("SDC_ACCOUNT_VERIFIED", "sdc_account_verified", 34), A00("SDC_AUTHORIZATION_SENT", "sdc_authorization_sent", 35), A00("SDC_COULD_NOT_VERIFY", "sdc_could_not_verify", 36), A00("SDC_ENTER_CODE", "sdc_enter_code", 37), A00("SDC_PAYMENTS_DISABLED", "sdc_payments_disabled", 38), A00("SDC_VERIFICATION_NEEDED", "sdc_verification_needed", 39), A00("SSO_ACCESS_TOKEN_GENERATION", "sso_access_token_generation", 40), A00("UNDEFINED", "undefined", 41), A00("UNIVERSAL_LINK_REDIRECT", "universal_link_redirect", 42), A00("VERIFICATION_NEEDED", "verification_needed", 43)}, C18O.A1X(new EnumC46663MKp[]{enumC46663MKpA00, enumC46663MKpA002, enumC46663MKpA003, enumC46663MKpA004, enumC46663MKpA005, enumC46663MKpA006, enumC46663MKpA007, enumC46663MKpA008, enumC46663MKpA009, enumC46663MKpA0010, enumC46663MKpA0011, enumC46663MKpA0012, enumC46663MKpA0013, enumC46663MKpA0014, enumC46663MKpA0015, enumC46663MKpA0016, enumC46663MKpA0017, enumC46663MKpA0018, enumC46663MKpA0019, enumC46663MKpA0020, enumC46663MKpA0021, enumC46663MKpA0022, enumC46663MKpA0023, enumC46663MKpA0024, enumC46663MKpA0025, enumC46663MKpA0026, enumC46663MKpA0027}, enumC46663MKpArr) ? 1 : 0, enumC46663MKpArr, 27, 17);
        A00 = enumC46663MKpArr;
    }

    public EnumC46663MKp(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static EnumC46663MKp A00(String str, String str2, int i) {
        return new EnumC46663MKp(str, i, str2);
    }

    public static EnumC46663MKp valueOf(String str) {
        return (EnumC46663MKp) Enum.valueOf(EnumC46663MKp.class, str);
    }

    public static EnumC46663MKp[] values() {
        return (EnumC46663MKp[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
