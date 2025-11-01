package com.facebook.common.locale;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.shipping.model.ShippingAddressFormInput;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.util.Locale;
import p000X.AbstractC10760Rg;
import p000X.C06T;

/* loaded from: classes9.dex */
public abstract class LocaleMember implements Parcelable {
    public final Locale A00;

    public LocaleMember(Locale locale) {
        this.A00 = locale;
    }

    public static String A01(LocaleMember localeMember) {
        return localeMember.A00.getCountry();
    }

    public static String A02(SimpleMailingAddress simpleMailingAddress, Object obj, String str, String str2) {
        return StringFormatUtil.formatStrLocaleSafe("%s, %s, %s, %s, %s, %s", obj, AbstractC10760Rg.A0Z(str, str2), simpleMailingAddress.mCityName, simpleMailingAddress.mRegionName, simpleMailingAddress.mPostalCode, simpleMailingAddress.A00.A00.getCountry());
    }

    public static void A03(C06T c06t, PaymentsLoggingSessionData paymentsLoggingSessionData, ShippingAddressFormInput shippingAddressFormInput) {
        C06T.A00(c06t, shippingAddressFormInput.A04, ServerW3CShippingAddressConstants.CITY);
        C06T.A00(c06t, shippingAddressFormInput.A00().A00.getCountry(), "country");
        C06T.A00(c06t, shippingAddressFormInput.A05, "label");
        C06T.A00(c06t, shippingAddressFormInput.A03, "postal_code");
        C06T.A00(c06t, paymentsLoggingSessionData.sessionId, "logging_id");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return A01(this).equals(A01((LocaleMember) obj));
    }

    public int hashCode() {
        return A01(this).hashCode();
    }

    public String toString() {
        Locale locale = Locale.US;
        Locale locale2 = this.A00;
        return StringFormatUtil.formatStrLocaleSafe("%s (%s/%s)", locale2.getDisplayCountry(locale), locale2.getCountry(), locale2.getISO3Country());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(A01(this));
    }
}
