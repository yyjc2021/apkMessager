package com.crossapp.graphql.facebook.enums.stringdefs;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import java.util.Set;
import p000X.AbstractC23750vr;
import p000X.C18O;
import p000X.ECH;

/* loaded from: classes10.dex */
public final class GraphQLMessengerAdsPartialAutomatedPrefillTypeSet {
    public static final Set A00;

    static {
        String[] strArr = new String[32];
        ECH.A1X(new String[]{"STATE", "STREET_ADDRESS", "WORK_EMAIL", "WORK_PHONE", "ZIP_CODE"}, C18O.A1X(new String[]{"CITY", "COMPANY_NAME", "COUNTRY", "DATE_TIME", "DOB", PaymentDetailChangeTypes$Companion.EMAIL, "FIRST_NAME", "FULL_ADDRESS", "FULL_NAME", "GENDER", "JOB_TITLE", "LAST_NAME", "MARITAL_STATUS", "MILITARY_STATUS", "NATIONAL_ID_ARGENTINA", "NATIONAL_ID_BRAZIL", "NATIONAL_ID_CHILE", "NATIONAL_ID_COLOMBIA", "NATIONAL_ID_ECUADOR", "NATIONAL_ID_MEXICO", "NATIONAL_ID_PERU", "NONE", "PHONE", "POST_CODE", "PROVINCE", "RELATIONSHIP_STATUS", "SLIDER"}, strArr) ? 1 : 0, strArr);
        A00 = AbstractC23750vr.A05(strArr);
    }

    public static final Set getSet() {
        return A00;
    }
}
