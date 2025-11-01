package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.21j, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C21j {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C21j[] A02;
    public static final C21j A03;
    public static final C21j A04;
    public static final C21j A05;
    public static final C21j A06;
    public static final C21j A07;
    public static final C21j A08;
    public static final C21j A09;
    public static final C21j A0A;
    public static final C21j A0B;
    public static final C21j A0C;
    public static final C21j A0D;
    public static final C21j A0E;
    public static final C21j A0F;
    public static final C21j A0G;
    public static final C21j A0H;
    public static final C21j A0I;
    public static final C21j A0J;
    public static final C21j A0K;
    public static final C21j A0L;
    public static final C21j A0M;
    public static final C21j A0N;
    public static final C21j A0O;
    public final String type;

    static {
        C21j c21j = new C21j("EDUCATION_NOTICE", 0, "education_notice");
        A03 = c21j;
        C21j c21j2 = new C21j("EDUCATION_NOTICE_CM", 1, "education_notice_cm");
        A04 = c21j2;
        C21j c21j3 = new C21j("EDUCATION_NOTICE_CM_UNBATCHED", 2, "education_notice_cm_unbatched");
        A05 = c21j3;
        C21j c21j4 = new C21j("MARKETPLACE_SCAM_NOTICE_DO_NOT_USE", 3, "marketplace_scam_notice");
        A0K = c21j4;
        C21j c21j5 = new C21j("MARKETPLACE_MSG_SCAM_NOTICE", 4, "marketplace_msg_scam_notice");
        A0E = c21j5;
        C21j c21j6 = new C21j("MSGR_RECIPIENT_SAFETY_NOTICES", 5, "msgr_recipient_safety_notices");
        A0O = c21j6;
        C21j c21j7 = new C21j("MSGR_RECIPIENT_COMMON_COUNTRY_SCAMS_SAFETY_NOTICES", 6, "msgr_recipient_common_country_scams_safety_notices");
        A0N = c21j7;
        C21j c21j8 = new C21j("MARKETPLACE_PAYMENT_APP_SCAM_NOTICE", 7, "marketplace_payment_app_scam_notice");
        A0G = c21j8;
        C21j c21j9 = new C21j("MARKETPLACE_PAYMENT_APP_ZELLE_SCAM_NOTICE", 8, "marketplace_payment_app_zelle_scam_notice");
        A0H = c21j9;
        C21j c21j10 = new C21j("MARKETPLACE_ADV_PAYMENT_APP_SCAM_NOTICE", 9, "marketplace_adv_payment_app_scam_notice");
        A06 = c21j10;
        C21j c21j11 = new C21j("MARKETPLACE_ADV_PAYMENT_APP_WITH_EMAIL_SCAM_NOTICE", 10, "marketplace_adv_payment_app_with_email_scam_notice");
        A07 = c21j11;
        C21j c21j12 = new C21j("MARKETPLACE_PERSONAL_INFO_PHONE_NUMBER_SCAM_NOTICE", 11, "marketplace_personal_info_phone_number_scam_notice");
        A0J = c21j12;
        C21j c21j13 = new C21j("MARKETPLACE_PERSONAL_INFO_EMAIL_SCAM_NOTICE", 12, "marketplace_personal_info_email_scam_notice");
        A0I = c21j13;
        C21j c21j14 = new C21j("MARKETPLACE_OFF_PLATFORM_LINK_SCAM_NOTICE", 13, "marketplace_off_platform_link_scam_notice");
        A0F = c21j14;
        C21j c21j15 = new C21j("MARKETPLACE_VERIFICATION_CODE_SCAM_NOTICE", 14, "marketplace_verification_code_scam_notice");
        A0M = c21j15;
        C21j c21j16 = new C21j("MARKETPLACE_BUYER_LOCATION_SCAM_NOTICE", 15, "marketplace_buyer_location_scam_notice");
        A08 = c21j16;
        C21j c21j17 = new C21j("MARKETPLACE_SELLER_LOCATION_SCAM_NOTICE", 16, "marketplace_seller_location_scam_notice");
        A0L = c21j17;
        C21j c21j18 = new C21j("MARKETPLACE_LLM_ADVANCED_PAYMENT_BUYER_SCAM_NOTICE", 17, "marketplace_llm_advanced_payment_buyer_scam_notice");
        A09 = c21j18;
        C21j c21j19 = new C21j("MARKETPLACE_LLM_ADVANCED_PAYMENT_SELLER_SCAM_NOTICE", 18, "marketplace_llm_advanced_payment_seller_scam_notice");
        A0A = c21j19;
        C21j c21j20 = new C21j("MARKETPLACE_LLM_OFFPLATFORM_URL_SCAM_NOTICE", 19, "marketplace_llm_offplatform_url_scam_notice");
        A0C = c21j20;
        C21j c21j21 = new C21j("MARKETPLACE_LLM_OFFPLATFORM_EMAIL_SCAM_NOTICE", 20, "marketplace_llm_offplatform_email_scam_notice");
        A0B = c21j21;
        C21j c21j22 = new C21j("MARKETPLACE_LLM_OTHER_SCAM_NOTICE", 21, "marketplace_llm_other_scam_notice");
        A0D = c21j22;
        C21j[] c21jArr = {c21j, c21j2, c21j3, c21j4, c21j5, c21j6, c21j7, c21j8, c21j9, c21j10, c21j11, c21j12, c21j13, c21j14, c21j15, c21j16, c21j17, c21j18, c21j19, c21j20, c21j21, c21j22};
        A02 = c21jArr;
        C268916y c268916yA00 = AbstractC269016z.A00(c21jArr);
        A01 = c268916yA00;
        int iA00 = C03S.A00(AnonymousClass177.A1Q(c268916yA00, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (Object obj : c268916yA00) {
            linkedHashMap.put(((C21j) obj).type, obj);
        }
        A00 = linkedHashMap;
    }

    public C21j(String str, int i, String str2) {
        this.type = str2;
    }

    public static C21j valueOf(String str) {
        return (C21j) Enum.valueOf(C21j.class, str);
    }

    public static C21j[] values() {
        return (C21j[]) A02.clone();
    }
}
