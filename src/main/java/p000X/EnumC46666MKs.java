package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.MKs */
/* loaded from: classes9.dex */
public final class EnumC46666MKs extends Enum implements AnonymousClass088 {
    public static final /* synthetic */ EnumC46666MKs[] A00;
    public static final EnumC46666MKs A01;
    public static final EnumC46666MKs A02;
    public static final EnumC46666MKs A03;
    public static final EnumC46666MKs A04;
    public static final EnumC46666MKs A05;
    public static final EnumC46666MKs A06;
    public static final EnumC46666MKs A07;
    public static final EnumC46666MKs A08;
    public static final EnumC46666MKs A09;
    public static final EnumC46666MKs A0A;
    public static final EnumC46666MKs A0B;
    public static final EnumC46666MKs A0C;
    public static final EnumC46666MKs A0D;
    public static final EnumC46666MKs A0E;
    public static final EnumC46666MKs A0F;
    public static final EnumC46666MKs A0G;
    public static final EnumC46666MKs A0H;
    public static final EnumC46666MKs A0I;
    public final String mValue;

    static {
        EnumC46666MKs enumC46666MKsA00 = A00("DISCLOSURE_ACCEPT", "disclosure_accept", 0);
        EnumC46666MKs enumC46666MKsA002 = A00("DISCLOSURE_SHOWN", "disclosure_shown", 1);
        EnumC46666MKs enumC46666MKsA003 = A00("END_APP_2_APP_FLOW", "end_app_2_app_flow", 2);
        A01 = enumC46666MKsA003;
        EnumC46666MKs enumC46666MKsA004 = A00("END_ASWEB_LOGIN_FLOW", "end_asweb_login_flow", 3);
        A02 = enumC46666MKsA004;
        EnumC46666MKs enumC46666MKsA005 = A00("END_AUTH_FLOW", "end_auth_flow", 4);
        A03 = enumC46666MKsA005;
        EnumC46666MKs enumC46666MKsA006 = A00("END_CODE_EXCHANGE", "end_code_exchange", 5);
        A04 = enumC46666MKsA006;
        EnumC46666MKs enumC46666MKsA007 = A00("END_CODE_VERIFICATION", "end_code_verification", 6);
        EnumC46666MKs enumC46666MKsA008 = A00("END_GET_AUTH_URL", "end_get_auth_url", 7);
        A05 = enumC46666MKsA008;
        EnumC46666MKs enumC46666MKsA009 = A00("END_IAB_FLOW", "end_iab_flow", 8);
        A06 = enumC46666MKsA009;
        EnumC46666MKs enumC46666MKsA0010 = A00("END_MAA_LINKING", "end_maa_linking", 9);
        EnumC46666MKs enumC46666MKsA0011 = A00("END_MAA_UNLINK", "end_maa_unlink", 10);
        EnumC46666MKs enumC46666MKsA0012 = A00("END_MEMBERSHIP_LOOKUP", "end_membership_lookup", 11);
        EnumC46666MKs enumC46666MKsA0013 = A00("END_REFRESH_TOKEN", "end_refresh_token", 12);
        A07 = enumC46666MKsA0013;
        EnumC46666MKs enumC46666MKsA0014 = A00("END_SYSTEM_BROWSER_FLOW", "end_system_browser_flow", 13);
        A08 = enumC46666MKsA0014;
        EnumC46666MKs enumC46666MKsA0015 = A00("GET_MAA_BENEFITS_DEBUGGING", "get_maa_benefits_debugging", 14);
        EnumC46666MKs enumC46666MKsA0016 = A00("GET_MAA_LINK", "get_maa_link", 15);
        EnumC46666MKs enumC46666MKsA0017 = A00("MAA_LINK_ACCOUNT_ASYNC_ERROR", "maa_link_account_async_error", 16);
        EnumC46666MKs enumC46666MKsA0018 = A00("REVOKE_API", "revoke_api", 17);
        EnumC46666MKs enumC46666MKsA0019 = A00("SDK_INIT", "sdk_init", 18);
        A09 = enumC46666MKsA0019;
        EnumC46666MKs enumC46666MKsA0020 = A00("SERVER_CREATE_ACCESS_TOKEN", "server_create_access_token", 19);
        EnumC46666MKs enumC46666MKsA0021 = A00("SERVER_DECRYPT_STATE", "server_decrypt_state", 20);
        EnumC46666MKs enumC46666MKsA0022 = A00("SERVER_GET_AUTH_DETAILS_SDK", "server_get_auth_details_sdk", 21);
        EnumC46666MKs enumC46666MKsA0023 = A00("SERVER_GET_AUTH_URL", "server_get_auth_url", 22);
        EnumC46666MKs enumC46666MKsA0024 = A00("SERVER_RENEW_ACCESS_TOKEN", "server_renew_access_token", 23);
        EnumC46666MKs enumC46666MKsA0025 = A00("SERVER_USER_LINKED_STATUS", "server_user_linked_status", 24);
        EnumC46666MKs enumC46666MKsA0026 = A00("START_APP_2_APP_FLOW", "start_app_2_app_flow", 25);
        A0A = enumC46666MKsA0026;
        EnumC46666MKs enumC46666MKsA0027 = A00("START_ASWEB_LOGIN_FLOW", "start_asweb_login_flow", 26);
        A0B = enumC46666MKsA0027;
        EnumC46666MKs enumC46666MKsA0028 = A00("START_AUTH_FLOW", "start_auth_flow", 27);
        A0C = enumC46666MKsA0028;
        EnumC46666MKs enumC46666MKsA0029 = A00("START_CODE_EXCHANGE", "start_code_exchange", 28);
        A0D = enumC46666MKsA0029;
        EnumC46666MKs enumC46666MKsA0030 = A00("START_CODE_VERIFICATION", "start_code_verification", 29);
        EnumC46666MKs enumC46666MKsA0031 = A00("START_GET_AUTH_URL", "start_get_auth_url", 30);
        A0E = enumC46666MKsA0031;
        EnumC46666MKs enumC46666MKsA0032 = A00("START_IAB_FLOW", "start_iab_flow", 31);
        A0F = enumC46666MKsA0032;
        EnumC46666MKs enumC46666MKsA0033 = A00("START_MAA_LINKING", "start_maa_linking", 32);
        EnumC46666MKs enumC46666MKsA0034 = A00("START_MAA_UNLINK", "start_maa_unlink", 33);
        EnumC46666MKs enumC46666MKsA0035 = A00("START_MEMBERSHIP_LOOKUP", "start_membership_lookup", 34);
        EnumC46666MKs enumC46666MKsA0036 = A00("START_REFRESH_TOKEN", "start_refresh_token", 35);
        A0G = enumC46666MKsA0036;
        EnumC46666MKs enumC46666MKsA0037 = A00("START_SYSTEM_BROWSER_FLOW", "start_system_browser_flow", 36);
        A0H = enumC46666MKsA0037;
        EnumC46666MKs enumC46666MKsA0038 = A00("UI_CLICK", "ui_click", 37);
        EnumC46666MKs enumC46666MKsA0039 = A00("UI_ERROR", "ui_error", 38);
        EnumC46666MKs enumC46666MKsA0040 = A00("UI_IMPRESSION", "ui_impression", 39);
        EnumC46666MKs enumC46666MKsA0041 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 40);
        A0I = enumC46666MKsA0041;
        EnumC46666MKs[] enumC46666MKsArr = new EnumC46666MKs[45];
        System.arraycopy(new EnumC46666MKs[]{enumC46666MKsA0028, enumC46666MKsA0029, enumC46666MKsA0030, enumC46666MKsA0031, enumC46666MKsA0032, enumC46666MKsA0033, enumC46666MKsA0034, enumC46666MKsA0035, enumC46666MKsA0036, enumC46666MKsA0037, enumC46666MKsA0038, enumC46666MKsA0039, enumC46666MKsA0040, enumC46666MKsA0041, A00("UNLINKING_ATTEMPT", "unlinking_attempt", 41), A00("UNLINKING_FAILURE", "unlinking_failure", 42), A00("UNLINKING_SHOWN", "unlinking_shown", 43), A00("UNLINKING_SUCCESS", "unlinking_success", 44)}, C18O.A1X(new EnumC46666MKs[]{enumC46666MKsA00, enumC46666MKsA002, enumC46666MKsA003, enumC46666MKsA004, enumC46666MKsA005, enumC46666MKsA006, enumC46666MKsA007, enumC46666MKsA008, enumC46666MKsA009, enumC46666MKsA0010, enumC46666MKsA0011, enumC46666MKsA0012, enumC46666MKsA0013, enumC46666MKsA0014, enumC46666MKsA0015, enumC46666MKsA0016, enumC46666MKsA0017, enumC46666MKsA0018, enumC46666MKsA0019, enumC46666MKsA0020, enumC46666MKsA0021, enumC46666MKsA0022, enumC46666MKsA0023, enumC46666MKsA0024, enumC46666MKsA0025, enumC46666MKsA0026, enumC46666MKsA0027}, enumC46666MKsArr) ? 1 : 0, enumC46666MKsArr, 27, 18);
        A00 = enumC46666MKsArr;
    }

    public EnumC46666MKs(String str, int i, String str2) {
        super(str, i);
        this.mValue = str2;
    }

    public static EnumC46666MKs A00(String str, String str2, int i) {
        return new EnumC46666MKs(str, i, str2);
    }

    public static EnumC46666MKs valueOf(String str) {
        return (EnumC46666MKs) Enum.valueOf(EnumC46666MKs.class, str);
    }

    public static EnumC46666MKs[] values() {
        return (EnumC46666MKs[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
