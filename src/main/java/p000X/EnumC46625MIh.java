package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MIh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46625MIh {
    public static final /* synthetic */ EnumC46625MIh[] A00;
    public static final EnumC46625MIh A01;
    public final String serverValue;

    static {
        EnumC46625MIh enumC46625MIh = new EnumC46625MIh("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A01 = enumC46625MIh;
        EnumC46625MIh enumC46625MIh2 = new EnumC46625MIh("ACCOUNT_NUMBER", 1, "ACCOUNT_NUMBER");
        EnumC46625MIh enumC46625MIh3 = new EnumC46625MIh("BSB", 2, "BSB");
        EnumC46625MIh enumC46625MIh4 = new EnumC46625MIh("CARD_NUMBER", 3, "CARD_NUMBER");
        EnumC46625MIh enumC46625MIh5 = new EnumC46625MIh("CARE_OF", 4, "CARE_OF");
        EnumC46625MIh enumC46625MIh6 = new EnumC46625MIh("CITY", 5, "CITY");
        EnumC46625MIh enumC46625MIh7 = new EnumC46625MIh("CONFIRM_ACCOUNT_NUMBER", 6, "CONFIRM_ACCOUNT_NUMBER");
        EnumC46625MIh enumC46625MIh8 = new EnumC46625MIh("COUNTRY", 7, "COUNTRY");
        EnumC46625MIh enumC46625MIh9 = new EnumC46625MIh("CSC", 8, "CSC");
        EnumC46625MIh enumC46625MIh10 = new EnumC46625MIh("CURRENCY_SELECTOR", 9, "CURRENCY_SELECTOR");
        EnumC46625MIh enumC46625MIh11 = new EnumC46625MIh(PaymentDetailChangeTypes$Companion.EMAIL, 10, PaymentDetailChangeTypes$Companion.EMAIL);
        EnumC46625MIh enumC46625MIh12 = new EnumC46625MIh("EXPIRY_DATE", 11, "EXPIRY_DATE");
        EnumC46625MIh enumC46625MIh13 = new EnumC46625MIh("FULL_NAME", 12, "FULL_NAME");
        EnumC46625MIh enumC46625MIh14 = new EnumC46625MIh("IBAN", 13, "IBAN");
        EnumC46625MIh enumC46625MIh15 = new EnumC46625MIh("INSTITUTION_NUMBER", 14, "INSTITUTION_NUMBER");
        EnumC46625MIh enumC46625MIh16 = new EnumC46625MIh("NATIONAL_ID", 15, "NATIONAL_ID");
        EnumC46625MIh enumC46625MIh17 = new EnumC46625MIh("NATIONAL_ID_TYPE", 16, "NATIONAL_ID_TYPE");
        EnumC46625MIh enumC46625MIh18 = new EnumC46625MIh("NEIGHBORHOOD", 17, "NEIGHBORHOOD");
        EnumC46625MIh enumC46625MIh19 = new EnumC46625MIh(PaymentDetailChangeTypes$Companion.PHONE_NUMBER, 18, PaymentDetailChangeTypes$Companion.PHONE_NUMBER);
        EnumC46625MIh enumC46625MIh20 = new EnumC46625MIh("PROMO_CODE", 19, "PROMO_CODE");
        EnumC46625MIh enumC46625MIh21 = new EnumC46625MIh("ROUNTING_NUMBER", 20, "ROUNTING_NUMBER");
        EnumC46625MIh enumC46625MIh22 = new EnumC46625MIh("SORT_CODE", 21, "SORT_CODE");
        EnumC46625MIh enumC46625MIh23 = new EnumC46625MIh("STATE", 22, "STATE");
        EnumC46625MIh enumC46625MIh24 = new EnumC46625MIh("STREET_1", 23, "STREET_1");
        EnumC46625MIh enumC46625MIh25 = new EnumC46625MIh("STREET_2", 24, "STREET_2");
        EnumC46625MIh enumC46625MIh26 = new EnumC46625MIh("SUBDISTRICT", 25, "SUBDISTRICT");
        EnumC46625MIh enumC46625MIh27 = new EnumC46625MIh("TAX_ID", 26, "TAX_ID");
        EnumC46625MIh enumC46625MIh28 = new EnumC46625MIh("TRANSIT_NUMBER", 27, "TRANSIT_NUMBER");
        EnumC46625MIh enumC46625MIh29 = new EnumC46625MIh("ZIP", 28, "ZIP");
        EnumC46625MIh[] enumC46625MIhArr = new EnumC46625MIh[29];
        System.arraycopy(new EnumC46625MIh[]{enumC46625MIh, enumC46625MIh2, enumC46625MIh3, enumC46625MIh4, enumC46625MIh5, enumC46625MIh6, enumC46625MIh7, enumC46625MIh8, enumC46625MIh9, enumC46625MIh10, enumC46625MIh11, enumC46625MIh12, enumC46625MIh13, enumC46625MIh14, enumC46625MIh15, enumC46625MIh16, enumC46625MIh17, enumC46625MIh18, enumC46625MIh19, enumC46625MIh20, enumC46625MIh21, enumC46625MIh22, enumC46625MIh23, enumC46625MIh24, enumC46625MIh25, enumC46625MIh26, enumC46625MIh27}, 0, enumC46625MIhArr, 0, 27);
        System.arraycopy(new EnumC46625MIh[]{enumC46625MIh28, enumC46625MIh29}, 0, enumC46625MIhArr, 27, 2);
        A00 = enumC46625MIhArr;
    }

    public EnumC46625MIh(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static EnumC46625MIh valueOf(String str) {
        return (EnumC46625MIh) Enum.valueOf(EnumC46625MIh.class, str);
    }

    public static EnumC46625MIh[] values() {
        return (EnumC46625MIh[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
