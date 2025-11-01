package p000X;

import android.view.ViewGroup;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import com.facebook.common.locale.Country;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.shipping.model.AddressFormConfig;
import com.facebook.payments.shipping.model.AddressFormField;
import com.facebook.payments.shipping.model.AddressFormFieldList;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.collect.ImmutableMap;
import java.util.Locale;

/* renamed from: X.Nub, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49692Nub implements OUA {
    public final /* synthetic */ LTG A00;

    public C49692Nub(LTG ltg) {
        this.A00 = ltg;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x015a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c0 A[SYNTHETIC] */
    @Override // p000X.OUA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ByU(Country country) {
        AddressTypeAheadTextView addressTypeAheadTextView;
        int i;
        PaymentFormEditTextView paymentFormEditTextView;
        int i2;
        ImmutableMap immutableMap;
        String str;
        TextInputLayout textInputLayout;
        PaymentFormEditTextView paymentFormEditTextView2;
        LTG ltg = this.A00;
        ltg.A04 = country;
        Country country2 = Country.A01;
        boolean zEquals = country2.equals(country);
        PaymentFormEditTextView paymentFormEditTextView3 = ltg.A0E;
        if (zEquals) {
            paymentFormEditTextView3.setVisibility(8);
            addressTypeAheadTextView = ltg.A02;
            i = 0;
        } else {
            paymentFormEditTextView3.setVisibility(0);
            addressTypeAheadTextView = ltg.A02;
            i = 8;
        }
        addressTypeAheadTextView.setVisibility(i);
        ltg.A0M.A00 = country;
        ltg.A0K.A0k(country2.equals(country) ? 2 : Integer.MAX_VALUE);
        ltg.A0G.A0k(ltg.A0N.Ay2(country));
        Locale locale = country.A00;
        String country3 = locale.getCountry();
        AddressFormConfig addressFormConfig = ltg.A0C;
        if (addressFormConfig == null || (immutableMap = addressFormConfig.A00) == null || !immutableMap.containsKey(country3) || !C0DB.A00(((AddressFormFieldList) ltg.A0C.A00.get(country3)).A00)) {
            boolean zEquals2 = country2.equals(country);
            PaymentFormEditTextView paymentFormEditTextView4 = ltg.A0F;
            if (zEquals2) {
                paymentFormEditTextView4.A0Z(ltg.getString(2132033098));
                ltg.A0H.A0Z(ltg.getString(2132033099));
                ltg.A0K.A0Z(ltg.getString(2132033118));
                paymentFormEditTextView = ltg.A0G;
                i2 = 2132033122;
            } else {
                paymentFormEditTextView4.A0Z(ltg.getString(2132029173));
                ltg.A0H.A0Z(ltg.getString(2132029174));
                ltg.A0K.A0Z(ltg.getString(2132029175));
                paymentFormEditTextView = ltg.A0G;
                i2 = 2132029176;
            }
            paymentFormEditTextView.A0Z(ltg.getString(i2));
        } else {
            ltg.A0J.setVisibility(8);
            ltg.A02.setVisibility(8);
            ltg.A0E.setVisibility(8);
            ltg.A0F.setVisibility(8);
            ltg.A0H.setVisibility(8);
            ltg.A0K.setVisibility(8);
            ltg.A0G.setVisibility(8);
            ltg.A08.setVisibility(8);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(ltg.A0K);
            marginLayoutParamsA0i.setMargins(0, 0, 0, 0);
            marginLayoutParamsA0i.setMarginStart(0);
            marginLayoutParamsA0i.setMarginEnd(0);
            ltg.A0K.setLayoutParams(marginLayoutParamsA0i);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(ltg.A0G);
            marginLayoutParamsA0i2.setMargins(0, 0, 0, 0);
            marginLayoutParamsA0i2.setMarginStart(0);
            marginLayoutParamsA0i2.setMarginEnd(0);
            ltg.A0G.setLayoutParams(marginLayoutParamsA0i2);
            C4GG it = ((AddressFormFieldList) ltg.A0C.A00.get(country3)).A00.iterator();
            while (it.hasNext()) {
                AddressFormField addressFormField = (AddressFormField) it.next();
                if (ltg.A0C != null && (str = addressFormField.A04) != null) {
                    switch (str.hashCode()) {
                        case -1881886578:
                            if (!str.equals("street1")) {
                                throw AnonymousClass001.A0q("Shipping form field not available");
                            }
                            if (country2.equals(ltg.A04)) {
                                ltg.A02.setVisibility(0);
                                textInputLayout = ltg.A02;
                            } else {
                                ltg.A0E.setVisibility(0);
                                textInputLayout = ltg.A0E;
                            }
                            textInputLayout.A0Z(addressFormField.A05);
                            break;
                        case -1881886577:
                            if (!str.equals("street2")) {
                                throw AnonymousClass001.A0q("Shipping form field not available");
                            }
                            ltg.A0F.setVisibility(0);
                            textInputLayout = ltg.A0F;
                            textInputLayout.A0Z(addressFormField.A05);
                            break;
                        case 120609:
                            if (!str.equals(ServerW3CShippingAddressConstants.POSTAL_CODE)) {
                                throw AnonymousClass001.A0q("Shipping form field not available");
                            }
                            ltg.A0G.setVisibility(0);
                            ltg.A0G.A0Z(addressFormField.A05);
                            paymentFormEditTextView2 = ltg.A0K;
                            if (paymentFormEditTextView2.getVisibility() != 8) {
                                break;
                            } else {
                                ViewGroup.MarginLayoutParams marginLayoutParamsA0i3 = AbstractC36435HSq.A0i(ltg.A0K);
                                marginLayoutParamsA0i3.setMargins(0, 0, AbstractC93744aC.A05(ltg).getDimensionPixelOffset(2132344837), 0);
                                marginLayoutParamsA0i3.setMarginEnd(AbstractC93744aC.A05(ltg).getDimensionPixelOffset(2132344837));
                                ltg.A0K.setLayoutParams(marginLayoutParamsA0i3);
                                ViewGroup.MarginLayoutParams marginLayoutParamsA0i4 = AbstractC36435HSq.A0i(ltg.A0G);
                                marginLayoutParamsA0i4.setMargins(AbstractC93744aC.A05(ltg).getDimensionPixelOffset(2132344837), 0, 0, 0);
                                marginLayoutParamsA0i4.setMarginStart(AbstractC93744aC.A05(ltg).getDimensionPixelOffset(2132344837));
                                ltg.A0G.setLayoutParams(marginLayoutParamsA0i4);
                                break;
                            }
                        case 3053931:
                            if (!str.equals(ServerW3CShippingAddressConstants.CITY)) {
                                throw AnonymousClass001.A0q("Shipping form field not available");
                            }
                            ltg.A0H.setVisibility(0);
                            textInputLayout = ltg.A0H;
                            textInputLayout.A0Z(addressFormField.A05);
                            break;
                        case 109757585:
                            if (!str.equals("state")) {
                                throw AnonymousClass001.A0q("Shipping form field not available");
                            }
                            ltg.A0K.setVisibility(0);
                            ltg.A0K.A0Z(addressFormField.A05);
                            paymentFormEditTextView2 = ltg.A0G;
                            if (paymentFormEditTextView2.getVisibility() != 8) {
                            }
                            break;
                        case 553963973:
                            if (!str.equals("care_of")) {
                                throw AnonymousClass001.A0q("Shipping form field not available");
                            }
                            ltg.A0J.setVisibility(0);
                            textInputLayout = ltg.A0J;
                            textInputLayout.A0Z(addressFormField.A05);
                            break;
                        case 957831062:
                            if (!str.equals("country")) {
                                throw AnonymousClass001.A0q("Shipping form field not available");
                            }
                            ltg.A08.setVisibility(0);
                            textInputLayout = ltg.A08;
                            textInputLayout.A0Z(addressFormField.A05);
                            break;
                        default:
                            throw AnonymousClass001.A0q("Shipping form field not available");
                    }
                }
            }
        }
        LT1 lt1 = ltg.A0A;
        lt1.A02 = country;
        lt1.A04 = country2.equals(country) ? FormFieldProperty.REQUIRED : FormFieldProperty.OPTIONAL;
        AbstractC44813L6s.A16(lt1.A0G, T9P.A03.contains(locale.getCountry()) ? 524433 : 3);
        ltg.A0A.A1X();
    }
}
