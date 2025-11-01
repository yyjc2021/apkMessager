package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Phs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52242Phs {
    public static final /* synthetic */ EnumC52242Phs[] A00;
    public static final EnumC52242Phs A01;
    public final String serverValue;

    static {
        EnumC52242Phs enumC52242PhsA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = enumC52242PhsA00;
        EnumC52242Phs enumC52242PhsA002 = A00("ADDRESS_LINE_TWO", 1);
        EnumC52242Phs enumC52242PhsA003 = A00("CITY", 2);
        EnumC52242Phs enumC52242PhsA004 = A00("COMPANY_NAME", 3);
        EnumC52242Phs enumC52242PhsA005 = A00("COUNTRY", 4);
        EnumC52242Phs enumC52242PhsA006 = A00("CUSTOM", 5);
        EnumC52242Phs enumC52242PhsA007 = A00("DATE_TIME", 6);
        EnumC52242Phs enumC52242PhsA008 = A00("DOB", 7);
        EnumC52242Phs enumC52242PhsA009 = A00("EDUCATION_LEVEL", 8);
        EnumC52242Phs enumC52242PhsA0010 = A00(PaymentDetailChangeTypes$Companion.EMAIL, 9);
        EnumC52242Phs enumC52242PhsA0011 = A00("EMAIL_ALIAS", 10);
        EnumC52242Phs enumC52242PhsA0012 = A00("FACEBOOK_LEAD_ID", 11);
        EnumC52242Phs enumC52242PhsA0013 = A00("FIRST_NAME", 12);
        EnumC52242Phs enumC52242PhsA0014 = A00("FULL_ADDRESS", 13);
        EnumC52242Phs enumC52242PhsA0015 = A00("FULL_NAME", 14);
        EnumC52242Phs enumC52242PhsA0016 = A00("GENDER", 15);
        EnumC52242Phs enumC52242PhsA0017 = A00("ID_AR_DNI", 16);
        EnumC52242Phs enumC52242PhsA0018 = A00("ID_CL_RUT", 17);
        EnumC52242Phs enumC52242PhsA0019 = A00("ID_CO_CC", 18);
        EnumC52242Phs enumC52242PhsA0020 = A00("ID_CPF", 19);
        EnumC52242Phs enumC52242PhsA0021 = A00("ID_EC_CI", 20);
        EnumC52242Phs enumC52242PhsA0022 = A00("ID_MX_RFC", 21);
        EnumC52242Phs enumC52242PhsA0023 = A00("ID_PE_DNI", 22);
        EnumC52242Phs enumC52242PhsA0024 = A00("JOB_TITLE", 23);
        EnumC52242Phs enumC52242PhsA0025 = A00("JOIN_CODE", 24);
        EnumC52242Phs enumC52242PhsA0026 = A00("LAST_NAME", 25);
        EnumC52242Phs enumC52242PhsA0027 = A00("LICENSE_PLATE", 26);
        EnumC52242Phs[] enumC52242PhsArr = new EnumC52242Phs[48];
        System.arraycopy(new EnumC52242Phs[]{A00("MARITIAL_STATUS", 27), A00("MESSENGER", 28), A00("MILITARY_STATUS", 29), A00("PHONE", 30), A00("PHONE_OTP", 31), A00("POST_CODE", 32), A00("PROVINCE", 33), A00("RELATIONSHIP_STATUS", 34), A00("SLIDER", 35), A00("STATE", 36), A00("STORE_LOOKUP", 37), A00("STORE_LOOKUP_WITH_TYPEAHEAD", 38), A00("STREET_ADDRESS", 39), A00("THREAD_LINK", 40), A00("USER_PROVIDED_PHONE_NUMBER", 41), A00("VIN", 42), A00("WEBSITE", 43), A00("WHATSAPP_NUMBER", 44), A00("WORK_EMAIL", 45), A00("WORK_PHONE_NUMBER", 46), A00("ZIP", 47)}, C18O.A1X(new EnumC52242Phs[]{enumC52242PhsA00, enumC52242PhsA002, enumC52242PhsA003, enumC52242PhsA004, enumC52242PhsA005, enumC52242PhsA006, enumC52242PhsA007, enumC52242PhsA008, enumC52242PhsA009, enumC52242PhsA0010, enumC52242PhsA0011, enumC52242PhsA0012, enumC52242PhsA0013, enumC52242PhsA0014, enumC52242PhsA0015, enumC52242PhsA0016, enumC52242PhsA0017, enumC52242PhsA0018, enumC52242PhsA0019, enumC52242PhsA0020, enumC52242PhsA0021, enumC52242PhsA0022, enumC52242PhsA0023, enumC52242PhsA0024, enumC52242PhsA0025, enumC52242PhsA0026, enumC52242PhsA0027}, enumC52242PhsArr) ? 1 : 0, enumC52242PhsArr, 27, 21);
        A00 = enumC52242PhsArr;
    }

    public EnumC52242Phs(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static EnumC52242Phs A00(String str, int i) {
        return new EnumC52242Phs(str, i, str);
    }

    public static EnumC52242Phs valueOf(String str) {
        return (EnumC52242Phs) Enum.valueOf(EnumC52242Phs.class, str);
    }

    public static EnumC52242Phs[] values() {
        return (EnumC52242Phs[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
