package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.shipping.model.ShippingAddressFormInput;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.NDj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48633NDj {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public N2J A03;
    public NMB A04;
    public AbstractC48678NGv A05;

    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(FbUserSession fbUserSession, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, C48633NDj c48633NDj, ShippingAddressFormInput shippingAddressFormInput, String str, boolean z) {
        boolean z2;
        Preconditions.checkNotNull(c48633NDj.A05);
        c48633NDj.A04.A04(PaymentsFlowStep.A0p, paymentsLoggingSessionData, "payflows_api_init");
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, paymentItemType.toString(), "payment_type");
        C06T.A00(c06tA0Q, shippingAddressFormInput.A06, "care_of");
        C06T.A00(c06tA0Q, shippingAddressFormInput.A01, "street1");
        String str2 = shippingAddressFormInput.A02;
        if (str2 != null) {
            C06T.A00(c06tA0Q, str2, "street2");
        }
        C06T.A00(c06tA0Q, shippingAddressFormInput.A08, "state");
        LocaleMember.A03(c06tA0Q, paymentsLoggingSessionData, shippingAddressFormInput);
        C06T.A00(c06tA0Q, str, "mailing_address_id");
        if (!shippingAddressFormInput.A0A) {
            z2 = z;
        }
        C06T.A00(c06tA0Q, Boolean.valueOf(z2), "is_default");
        C45423Ldg c45423Ldg = new C45423Ldg();
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c45423Ldg).A00, "input");
        C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC44813L6s.A0T(fbUserSession, new C99824lL(c45423Ldg)));
        c48633NDj.A05.A07(c2ahA00);
        C1E6.A0C(c48633NDj.A01, new C45186LWg(paymentsLoggingSessionData, paymentItemType, c48633NDj, shippingAddressFormInput, str, z), c2ahA00);
    }

    public static void A01(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, C48633NDj c48633NDj, ShippingAddressFormInput shippingAddressFormInput, String str, boolean z, boolean z2) {
        AbstractC48678NGv abstractC48678NGv;
        C47959MrA c47959MrA;
        c48633NDj.A04.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_success");
        if (z2) {
            abstractC48678NGv = c48633NDj.A05;
            c47959MrA = new C47959MrA(null, C0RG.A00);
        } else {
            Preconditions.checkNotNull(shippingAddressFormInput);
            String str2 = shippingAddressFormInput.A06;
            String str3 = shippingAddressFormInput.A01;
            String str4 = shippingAddressFormInput.A02;
            String str5 = shippingAddressFormInput.A04;
            String str6 = shippingAddressFormInput.A08;
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, %s", str5, str6);
            String str7 = shippingAddressFormInput.A03;
            Country countryA00 = shippingAddressFormInput.A00();
            String str8 = shippingAddressFormInput.A05;
            boolean z3 = z;
            Intent intentA03 = AbstractC76803hP.A03();
            SimpleMailingAddress simpleMailingAddress = new SimpleMailingAddress();
            simpleMailingAddress.mId = str;
            simpleMailingAddress.mAddressee = str2;
            simpleMailingAddress.mStreet = str3;
            simpleMailingAddress.mBuilding = str4;
            simpleMailingAddress.mCity = strLocaleSafe;
            simpleMailingAddress.mPostalCode = str7;
            simpleMailingAddress.A00 = countryA00;
            simpleMailingAddress.mLabel = str8;
            simpleMailingAddress.mCityName = str5;
            simpleMailingAddress.mRegionName = str6;
            simpleMailingAddress.mIsDefault = z3;
            simpleMailingAddress.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            intentA03.putExtra("shipping_address", simpleMailingAddress);
            Bundle bundleA0F = AbstractC44812L6r.A0F(intentA03);
            abstractC48678NGv = c48633NDj.A05;
            c47959MrA = new C47959MrA(bundleA0F, C0RG.A00);
        }
        abstractC48678NGv.A05(c47959MrA);
    }
}
